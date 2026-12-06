#!/usr/bin/env python3
"""Offline gateway regression tests. No listening sockets or child processes."""
from __future__ import annotations

import asyncio
import base64
import json
import os
import tempfile
import unittest
from contextlib import asynccontextmanager
from pathlib import Path
from unittest.mock import patch

import aiohttp
import anyio
import httpx
import yaml
from fastapi.testclient import TestClient
from mcp import types
from mcp.server.lowlevel import Server
from mcp.shared.memory import create_client_server_memory_streams

import gateway
from mock_mcp_server import mcp

HERE = Path(__file__).resolve().parent
KEY = "gateway-selftest-only"
UPSTREAM_KEY = "upstream-selftest-only"
AUTH = {"Authorization": f"Bearer {KEY}"}
PNG = base64.b64decode("iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mP8/x8AAwMCAO+jR1sAAAAASUVORK5CYII=")
CATALOG = {"data": [
    {"id": "small", "context_window": 192, "input_modalities": ["text"]},
    {"id": "vision", "context_length": 128000, "architecture": {"input_modalities": ["text", "image"]}},
    {"id": "override", "context_window": 512, "vision": False},
    {"id": "named@revision", "max_model_len": 32000},
    {"id": "unknown"},
]}
SSE = (b'data: {"choices":[{"delta":{"content":"ok"}}]}\n\n', b'data: [DONE]\n\n')
RESPONSES_SSE = (
    b'event: response.output_text.delta\n'
    b'data: {"type":"response.output_text.delta","delta":"2"}\n\n',
    b'data: {"type":"response.completed","response":{"usage":'
    b'{"input_tokens":5,"output_tokens":1,"total_tokens":6}}}\n\n',
)


def write_config(path: Path, config: dict) -> Path:
    path.write_text(yaml.safe_dump(config, allow_unicode=True), encoding="utf-8")
    return path


class Reply:
    def __init__(self, value=None, *, status=200, chunks=None, breaks=False):
        self.status = status
        self.content_type = "application/json" if chunks is None else "text/event-stream"
        self.chunks = (json.dumps(value).encode(),) if chunks is None else chunks
        self.breaks = breaks
        self.content = self
        self.released = False

    async def __aenter__(self):
        return self

    async def __aexit__(self, *exc):
        self.release()

    async def iter_any(self):
        for chunk in self.chunks:
            yield chunk
        if self.breaks:
            raise aiohttp.ClientError("stream interrupted")

    def iter_chunked(self, size):
        return self.iter_any()

    async def json(self, **kwargs):
        return json.loads(b"".join(self.chunks))

    def release(self):
        self.released = True


class OfflineUpstream:
    def __init__(self):
        self.gets = []
        self.posts = []
        self.catalog_status = 200
        self.chat_status = 200
        self.chat_message = {"role": "assistant", "content": "ok"}
        self.response = None
        self.chat_failures = 0
        self.unhealthy = set()
        self.catalog = CATALOG
        self.chat_times_out = False
        self.chat_unreachable = False
        self.stream_breaks = False

    async def __aenter__(self):
        return self

    async def __aexit__(self, *exc):
        pass

    def get(self, url, **kwargs):
        self.gets.append((url, kwargs))
        return Reply(self.catalog, status=self.catalog_status)

    async def post(self, url, *, json, **kwargs):
        self.posts.append((url, json, kwargs))
        messages = json.get("messages") or [{}]
        if url.endswith("/responses"):
            reply = Reply(chunks=RESPONSES_SSE) if json.get("stream") else Reply(
                {"id": "resp_1", "object": "response", "status": "completed", "model": json["model"],
                 "output": [{"type": "message", "content": [{"type": "output_text", "text": "2"}]}],
                 "usage": {"input_tokens": 5, "output_tokens": 1, "total_tokens": 6}})
            self.response = reply
            return reply
        if json.get("stream") is False and messages[0].get("content") in ("ping", "1+1"):
            status = 404 if json["model"] in self.unhealthy else 200
            reply = Reply({"choices": [{"message": {"role": "assistant", "content": "p"}, "index": 0}]}
                          if status == 200 else {"error": "no channel"}, status=status)
        elif self.chat_times_out:
            raise asyncio.TimeoutError
        elif self.chat_unreachable:
            raise aiohttp.ClientError("connection refused")
        elif self.chat_failures:
            self.chat_failures -= 1
            reply = Reply({"detail": "fixture upstream private data"}, status=502)
        elif self.chat_status != 200:
            reply = Reply({"detail": "fixture upstream private data"}, status=self.chat_status)
        elif json.get("stream"):
            reply = Reply(chunks=SSE, breaks=self.stream_breaks)
        else:
            reply = Reply({"choices": [{"message": self.chat_message}], "model": json["model"]})
        self.response = reply
        return reply


class GatewayTests(unittest.TestCase):
    def setUp(self):
        self.workdir = Path(self.enterContext(tempfile.TemporaryDirectory(dir=HERE, prefix=".selftest-")))
        self.config_path = write_config(self.workdir / "gateway test.yaml", {
            "upstream": {"base_url": "http://127.0.0.1:8790/v1"},
            "attachments": {"upload_dir": "test uploads"},
            "models": {"override": {"vision": True, "context_window": 4096, "output_reserve": 128}},
            "retry": {"attempts": 3, "delay_seconds": 10},
            "probe": {"enabled": False},
            "mcp": {"servers": [{"name": "fixture", "transport": "streamable_http",
                                  "url": "http://127.0.0.1:8000/mcp"}]},
        })
        self.enterContext(patch.dict(os.environ, {"GATEWAY_API_KEY": KEY, "UPSTREAM_API_KEY": UPSTREAM_KEY,
                                                 "UPSTREAM_BASE_URL": ""}))
        self.pauses: list[float] = []

        async def fake_pause(seconds):
            self.pauses.append(seconds)

        self.enterContext(patch.object(gateway, "pause", fake_pause))
        self.upstream = OfflineUpstream()
        self.enterContext(patch.object(gateway.aiohttp, "ClientSession", return_value=self.upstream))
        self.app = gateway.create_app(self.config_path)
        self.client = self.enterContext(TestClient(self.app))

    def attach(self, sid, filename, data, headers=AUTH):
        return self.client.post("/upload", headers=headers, data={"sid": sid}, files={"file": (filename, data)})

    def chat(self, model, content="Question", **kwargs):
        return self.client.post("/v1/chat/completions", headers=AUTH, json={
            "model": model, "messages": [{"role": "user", "content": content}], **kwargs,
        })

    def test_windows_yaml_and_explicit_config(self):
        spec = {"command": r"C:\Program Files\Python\python.exe", "args": [r"F:\project folder\mock.py"]}
        path = write_config(self.workdir / "windows paths.yaml", {"mcp": {"servers": [spec]}})
        self.assertEqual(gateway.load_config(path)["mcp"]["servers"], [spec])
        self.assertTrue((self.workdir / "test uploads" / "attachments.sqlite3").is_file())
        relative = os.path.relpath(path) if path.drive == Path.cwd().drive else str(path)
        with patch.dict(os.environ, {"GATEWAY_CONFIG": str(self.config_path)}):
            self.assertEqual(gateway.resolve_config(relative), path)
            self.assertEqual(gateway.resolve_config(), self.config_path)

    def test_listen_defaults_and_tls_requirement(self):
        options = gateway.server_options(gateway.load_config(gateway.DEFAULT_CONFIG), self.workdir)
        self.assertEqual(options["host"], "127.0.0.1")
        with self.assertRaises(ValueError):
            gateway.server_options({}, self.workdir, "0.0.0.0")
        with self.assertRaises(ValueError):
            gateway.server_options({}, self.workdir, "192.168.10.2")
        options = gateway.server_options({"server": {"ssl_certfile": "cert.pem", "ssl_keyfile": "key.pem"}},
                                         self.workdir, "192.168.10.2")
        self.assertEqual(Path(options["ssl_certfile"]), self.workdir / "cert.pem")

    def test_auth_is_required_before_upload_and_catalog(self):
        self.assertEqual(self.attach("one", "one.txt", b"hello", headers={}).status_code, 401)
        self.assertEqual(self.client.get("/v1/models").status_code, 401)
        self.assertEqual(self.client.get("/mcp/tools").status_code, 401)
        self.assertEqual(self.client.get("/files", headers=AUTH, params={"sid": "one"}).json()["files"], [])
        self.assertEqual(self.upstream.gets, [])

    def test_text_attachment_session_isolation_and_clear(self):
        first = self.attach("one", "notes.txt", b"hello attachment")
        second = self.attach("two", "notes.txt", b"other session")
        self.assertEqual(first.status_code, 201, first.text)
        self.assertEqual(second.status_code, 201, second.text)
        response = self.chat("vision@one")
        self.assertEqual(response.status_code, 200, response.text)
        self.assertEqual(response.json()["attachments"], [first.json()["file"]])
        sent = self.upstream.posts[-1][1]
        self.assertEqual(sent["model"], "vision")
        text = sent["messages"][-1]["content"]
        self.assertIn("hello attachment", text)
        self.assertNotIn("other session", text)
        self.assertEqual(self.chat("vision").status_code, 200)
        self.assertEqual(self.upstream.posts[-1][1]["messages"][-1]["content"], "Question")
        self.assertEqual(self.client.delete("/files", headers=AUTH, params={"sid": "one"}).status_code, 200)
        self.assertEqual(self.client.get("/files", headers=AUTH, params={"sid": "one"}).json()["files"], [])
        self.assertEqual(len(self.client.get("/files", headers=AUTH, params={"sid": "two"}).json()["files"]), 1)

    def test_upload_rejects_bad_input_and_enforces_limit(self):
        self.assertEqual(self.attach("bad/session", "one.txt", b"hello").status_code, 400)
        self.assertEqual(self.attach("one", "nested/file.txt", b"hello").status_code, 400)
        self.assertEqual(self.attach("one", "file.png", b"not an image").status_code, 415)
        self.assertEqual(self.attach("one", "file.txt", b"\x00").status_code, 415)
        self.assertEqual(self.attach("one", "file.pdf", b"not supported").status_code, 415)
        with patch.object(gateway, "MAX_FILE_BYTES", 16):
            self.assertEqual(self.attach("one", "file.txt", b"a" * 17).status_code, 413)

    def test_catalog_metadata_overrides_and_key_separation(self):
        response = self.client.get("/v1/models", headers=AUTH)
        self.assertEqual(response.status_code, 200, response.text)
        models = {entry["id"]: entry for entry in response.json()["data"]}
        self.assertEqual((models["vision"]["vision"], models["vision"]["context_window"]), (True, 128000))
        self.assertEqual((models["override"]["vision"], models["override"]["context_window"]), (True, 4096))
        self.assertIsNone(models["unknown"]["context_window"])
        response = self.chat("named@revision")
        self.assertEqual(response.status_code, 200, response.text)
        self.assertEqual(response.json()["model"], "named@revision")
        self.assertEqual(len(self.upstream.gets), 1)
        for _, kwargs in [*self.upstream.gets, *((url, opts) for url, _, opts in self.upstream.posts)]:
            self.assertFalse(kwargs["allow_redirects"])
            self.assertEqual(kwargs["headers"], {"Authorization": f"Bearer {UPSTREAM_KEY}"})

    def test_vision_follows_the_selected_model(self):
        self.assertEqual(self.attach("images", "figure.png", PNG).status_code, 201)
        response = self.chat("vision@images", [{"type": "text", "text": "Describe the image"}])
        self.assertEqual(response.status_code, 200, response.text)
        parts = self.upstream.posts[-1][1]["messages"][-1]["content"]
        self.assertEqual(parts[0], {"type": "text", "text": "Describe the image"})
        self.assertEqual(parts[1]["image_url"]["url"], "data:image/png;base64," + base64.b64encode(PNG).decode())
        for name in ("small", "unknown"):
            self.assertEqual(self.chat(f"{name}@images").status_code, 400)
        self.assertEqual(len(self.upstream.posts), 1)

    def test_context_trims_attachment_without_dropping_history(self):
        self.assertEqual(self.attach("long", "file.txt", b"X" * 512).status_code, 201)
        history = [{"role": "assistant", "content": "Earlier answer"}, {"role": "user", "content": "Question"}]
        response = self.chat("small@long", messages=history)
        self.assertEqual(response.status_code, 200, response.text)
        self.assertTrue(response.json()["attachment_context_limited"])
        payload = self.upstream.posts[-1][1]
        self.assertEqual(payload["messages"][0], history[0])
        self.assertTrue(payload["messages"][1]["content"].startswith("Question"))
        self.assertEqual(payload["max_tokens"], 48)
        self.assertLessEqual(gateway.input_cost(payload, 2048) + payload["max_tokens"], 192)
        self.assertEqual(self.chat("small", "Y" * 256).status_code, 413)
        self.assertEqual(len(self.upstream.posts), 1)

    def test_missing_catalog_keeps_explicit_overrides(self):
        self.upstream.catalog_status = 404
        self.assertEqual(self.chat("unlisted", max_completion_tokens=6).status_code, 200)
        self.assertEqual(self.upstream.posts[-1][1]["max_completion_tokens"], 6)
        self.assertNotIn("max_tokens", self.upstream.posts[-1][1])
        self.assertEqual(self.chat("override").status_code, 200)
        self.assertEqual(self.upstream.posts[-1][1]["max_tokens"], 128)

    def test_sse_passthrough_and_upstream_error(self):
        response = self.chat("vision", stream=True)
        self.assertEqual(response.status_code, 200, response.text)
        self.assertEqual(response.content, b"".join(SSE))
        self.assertTrue(self.upstream.posts[-1][1]["stream"])
        self.assertTrue(self.upstream.response.released)
        self.upstream.chat_status = 429
        response = self.chat("vision", stream=True)
        self.assertEqual(response.status_code, 429)
        self.assertNotIn("private data", response.text)
        self.assertTrue(self.upstream.response.released)
        self.assertEqual(len(self.upstream.posts), 4)   # one success, then three attempts
        self.assertEqual(self.pauses, [10.0, 10.0])

    def test_chat_retries_transient_failures_ten_seconds_apart(self):
        self.upstream.chat_failures = 2
        response = self.chat("vision", stream=True)
        self.assertEqual(response.status_code, 200, response.text)
        self.assertEqual(response.content, b"".join(SSE))
        self.assertEqual(len(self.upstream.posts), 3)
        self.assertEqual(self.pauses, [10.0, 10.0])

    def test_chat_gives_up_after_three_attempts(self):
        self.upstream.chat_failures = 99
        response = self.chat("vision")
        self.assertEqual(response.status_code, 502)
        self.assertNotIn("private data", response.text)
        self.assertEqual(len(self.upstream.posts), 3)
        self.assertEqual(self.pauses, [10.0, 10.0])

    def test_chat_does_not_retry_configuration_errors(self):
        self.upstream.chat_status = 401
        self.assertEqual(self.chat("vision").status_code, 401)
        self.assertEqual(len(self.upstream.posts), 1)
        self.assertEqual(self.pauses, [])

    def test_probe_hides_unusable_models(self):
        self.app.state.gateway.probe_enabled = True
        self.upstream.unhealthy = {"small", "vision"}
        response = self.client.get("/v1/models", headers=AUTH)
        self.assertEqual(response.status_code, 200, response.text)
        # "override" is a config override: never probed, so it stays listed even when
        # the upstream would refuse it.
        self.assertEqual({entry["id"] for entry in response.json()["data"]},
                         {"named@revision", "unknown", "override"})
        # Cached verdicts: a second listing must not probe again.
        probes = len(self.upstream.posts)
        self.client.get("/v1/models", headers=AUTH)
        self.assertEqual(len(self.upstream.posts), probes)

    def test_probe_never_touches_config_overrides(self):
        """A local override is not upstream, so probing it can only fail and drop it."""
        self.app.state.gateway.probe_enabled = True
        self.upstream.unhealthy = {"override", "vision", "small"}
        response = self.client.get("/v1/models", headers=AUTH)
        self.assertEqual(response.status_code, 200, response.text)
        ids = {entry["id"] for entry in response.json()["data"]}
        self.assertIn("override", ids)
        self.assertNotIn("small", ids)
        self.assertNotIn("vision", ids)
        probed = [body["model"] for _, body, _ in self.upstream.posts
                  if body.get("messages") and body["messages"][0].get("content") in ("ping", "1+1")
                  and body.get("stream") is False]
        self.assertNotIn("override", probed)
        # Cached verdicts: a second listing must not probe again.
        probes = len(self.upstream.posts)
        self.client.get("/v1/models", headers=AUTH)
        self.assertEqual(len(self.upstream.posts), probes)

    def test_forced_probe_reports_removed_models_and_recovers(self):
        self.app.state.gateway.probe_enabled = True
        self.upstream.unhealthy = {"small"}
        response = self.client.post("/v1/models/probe", headers=AUTH)
        self.assertEqual(response.status_code, 200, response.text)
        self.assertEqual(response.json()["removed"], ["small"])
        self.upstream.unhealthy = set()
        response = self.client.post("/v1/models/probe", headers=AUTH)
        self.assertEqual(response.json()["removed"], [])
        self.assertEqual(len(response.json()["data"]), len(CATALOG["data"]))

    def test_forced_probe_is_refused_when_disabled(self):
        self.assertEqual(self.client.post("/v1/models/probe", headers=AUTH).status_code, 409)

    def admin_view(self):
        response = self.client.get("/admin/models", headers=AUTH)
        self.assertEqual(response.status_code, 200, response.text)
        return response.json()

    def apply(self, **body):
        return self.client.post("/admin/models/apply", headers=AUTH, json=body)

    def offered(self):
        response = self.client.get("/v1/models", headers=AUTH)
        self.assertEqual(response.status_code, 200, response.text)
        return sorted(item["id"] for item in response.json()["data"])

    def test_curation_off_by_default_offers_everything(self):
        view = self.admin_view()
        self.assertIsNone(view["curated"])
        self.assertEqual(view["selected"], view["cloud"])
        self.assertEqual(view["stale"], [])
        self.assertEqual(view["unselected"], [])
        self.assertEqual(self.offered(), self.admin_view()["cloud"])

    def test_admin_page_and_endpoints_need_the_key(self):
        self.assertEqual(self.client.get("/admin").status_code, 200)
        self.assertEqual(self.client.get("/admin/models").status_code, 401)
        self.assertEqual(self.client.post("/admin/models/pull", headers=AUTH).status_code, 200)
        self.assertEqual(self.client.post("/admin/models/apply", headers=AUTH, json={"selected": []}).status_code, 400)
        before = len(self.upstream.gets)
        self.client.post("/admin/models/pull", headers=AUTH)
        self.client.post("/admin/models/pull", headers=AUTH)
        self.assertEqual(len(self.upstream.gets), before + 2)

    def test_applied_selection_limits_models_and_chat(self):
        chosen = sorted(name for name in self.admin_view()["cloud"] if name != "small")
        response = self.apply(selected=chosen)
        self.assertEqual(response.status_code, 200, response.text)
        self.assertEqual(response.json()["selected"], chosen)
        self.assertEqual(self.admin_view()["unselected"], ["small"])
        self.assertNotIn("small", self.offered())
        self.assertEqual(self.chat("small").status_code, 404)
        self.assertEqual(self.chat(chosen[0]).status_code, 200)

    def test_selection_survives_restart_and_rejects_unknown_models(self):
        self.admin_view()
        self.apply(selected=["small"])
        with TestClient(self.app) as client:
            again = client.get("/admin/models", headers=AUTH).json()
        self.assertEqual(again["curated"], ["small"])
        self.assertNotIn("small", again["unselected"])
        response = self.apply(selected=["small", "not-a-model"])
        self.assertEqual(response.status_code, 400, response.text)
        self.assertEqual(self.apply(selected=[]).status_code, 400)

    def test_stale_selection_and_all_mode(self):
        cloud = self.admin_view()["cloud"]
        self.assertEqual(self.apply(selected=cloud).status_code, 200)
        # The cloud drops a model we had selected; the view must flag it as stale.
        self.upstream.catalog = {"data": [entry for entry in CATALOG["data"] if entry["id"] != "small"]}
        pulled = self.client.post("/admin/models/pull", headers=AUTH).json()
        self.assertEqual(pulled["stale"], ["small"])
        self.assertNotIn("small", self.offered())
        # Pruning a stale ID is accepted even though it is no longer upstream.
        pruned = self.apply(selected=[name for name in pulled["selected"] if name != "small"])
        self.assertEqual(pruned.status_code, 200, pruned.text)
        self.assertEqual(self.admin_view()["stale"], [])
        response = self.apply(all=True)
        self.assertEqual(response.json()["curated"], None)
        self.assertEqual(self.admin_view()["selected"], self.admin_view()["cloud"])
        self.assertEqual(self.offered(), self.admin_view()["cloud"])

    def test_health_reports_upstream_state(self):
        response = self.client.get("/health", headers=AUTH)
        self.assertEqual(response.status_code, 200, response.text)
        self.assertEqual(response.json(), {"ok": True, "upstream_configured": True, "mcp_sdk": gateway.ClientSession is not None})
        self.assertEqual(self.client.get("/health").status_code, 401)

    def test_session_file_count_limit(self):
        for index in range(8):
            self.assertEqual(self.attach("many", f"{index}.txt", b"x").status_code, 201)
        self.assertEqual(self.attach("many", "ninth.txt", b"x").status_code, 413)
        self.assertEqual(len(self.client.get("/files", headers=AUTH, params={"sid": "many"}).json()["files"]), 8)

    def test_empty_attachment_is_rejected(self):
        self.assertEqual(self.attach("empty", "blank.txt", b"").status_code, 400)

    def test_overlong_attachment_name_is_rejected(self):
        self.assertEqual(self.attach("names", "a" * 161 + ".txt", b"x").status_code, 400)
        self.assertEqual(self.attach("names", "ok.txt", b"x").status_code, 201)
        self.assertEqual(self.attach("names", "a" * 150 + ".txt", b"x").status_code, 201)

    def test_session_byte_quota_is_enforced(self):
        with patch.object(gateway, "MAX_SESSION_BYTES", 100):
            self.assertEqual(self.attach("quota", "first.txt", b"x" * 60).status_code, 201)
            self.assertEqual(self.attach("quota", "second.txt", b"x" * 60).status_code, 413)

    def test_upload_requires_a_session_and_a_file(self):
        self.assertEqual(self.client.post("/upload", headers=AUTH, files={"sid": (None, "one")}).status_code, 400)
        self.assertEqual(self.client.post("/upload", headers=AUTH,
                                          files={"file": ("one.txt", b"x")}).status_code, 400)

    def test_upload_rejects_non_multipart_bodies(self):
        self.assertEqual(self.client.post("/upload", headers=AUTH, json={"sid": "one"}).status_code, 415)

    def test_store_byte_quota_is_enforced(self):
        with patch.object(gateway, "MAX_STORE_BYTES", 50):
            self.assertEqual(self.attach("store", "big.txt", b"x" * 60).status_code, 413)
            self.assertEqual(self.attach("store", "small.txt", b"x" * 10).status_code, 201)

    def test_catalog_ignores_entries_without_id(self):
        self.upstream.catalog = {"data": [{"id": ""}, {"id": "good", "context_window": 100}]}
        response = self.client.get("/v1/models", headers=AUTH)
        # Local overrides are always advertised, so "override" is expected here too.
        self.assertEqual(sorted(entry["id"] for entry in response.json()["data"]), ["good", "override"])

    def test_catalog_retries_without_the_client_identifier(self):
        """Some providers stall on /models when it is sent; the retry must still find it."""
        gateway_instance = self.app.state.gateway
        gateway_instance.user_agent = "WorkBuddy/2.1.1"
        original = self.upstream.get

        def first_stalls(url, **kwargs):
            self.upstream.gets.append((url, kwargs))
            if "User-Agent" in kwargs["headers"]:
                raise asyncio.TimeoutError
            return Reply(CATALOG, status=200)

        self.upstream.get = first_stalls
        try:
            response = self.client.get("/v1/models", headers=AUTH)
        finally:
            self.upstream.get = original
        self.assertEqual(response.status_code, 200, response.text)
        self.assertIn("small", {entry["id"] for entry in response.json()["data"]})
        self.assertEqual(len(self.upstream.gets), 2)
        self.assertIn("User-Agent", self.upstream.gets[0][1]["headers"])
        self.assertNotIn("User-Agent", self.upstream.gets[1][1]["headers"])

    def test_stream_flag_must_be_boolean(self):
        response = self.client.post("/v1/chat/completions", headers=AUTH, json={
            "model": "vision", "messages": [{"role": "user", "content": "hi"}], "stream": "yes"})
        self.assertEqual(response.status_code, 400, response.text)

    def test_chat_requires_model_and_messages(self):
        no_model = self.client.post("/v1/chat/completions", headers=AUTH,
                                    json={"messages": [{"role": "user", "content": "hi"}]})
        no_messages = self.client.post("/v1/chat/completions", headers=AUTH, json={"model": "vision", "messages": []})
        self.assertEqual(no_model.status_code, 400, no_model.text)
        self.assertEqual(no_messages.status_code, 400, no_messages.text)
        self.assertEqual(self.upstream.posts, [])

    def test_message_shape_validation(self):
        for content in ({"content": "hi"}, {"role": "user", "content": 5},
                        {"role": "user", "content": [{"type": "audio", "audio": "x"}]}):
            response = self.client.post("/v1/chat/completions", headers=AUTH,
                                        json={"model": "vision", "messages": [{"role": "system", "content": "s"}, content]})
            self.assertEqual(response.status_code, 400, response.text)
        self.assertEqual(self.upstream.posts, [])

    def test_output_limit_validation(self):
        for extra in ({"max_tokens": 8, "max_completion_tokens": 8}, {"max_tokens": 0}, {"max_tokens": "8"}):
            response = self.client.post("/v1/chat/completions", headers=AUTH, json={
                "model": "overview", "messages": [{"role": "user", "content": "hi"}], **extra})
            self.assertEqual(response.status_code, 400, response.text)
        self.assertEqual(self.upstream.posts, [])

    def test_upstream_timeout_exhausts_retries(self):
        self.upstream.chat_times_out = True
        response = self.chat("vision")
        self.assertEqual(response.status_code, 504)
        self.assertEqual(len(self.upstream.posts), 3)
        self.assertEqual(self.pauses, [10.0, 10.0])

    def test_unreachable_upstream_exhausts_retries(self):
        self.upstream.chat_unreachable = True
        response = self.chat("vision")
        self.assertEqual(response.status_code, 502)
        self.assertEqual(len(self.upstream.posts), 3)
        self.assertEqual(self.pauses, [10.0, 10.0])

    def test_interrupted_stream_is_terminated(self):
        self.upstream.stream_breaks = True
        response = self.chat("vision", stream=True)
        self.assertEqual(response.status_code, 200, response.text)
        self.assertEqual(len(self.upstream.posts), 1)      # a broken stream is not replayed
        self.assertTrue(response.content.startswith(SSE[0]))
        self.assertTrue(response.content.endswith(b"data: [DONE]\n\n"))
        self.assertTrue(self.upstream.response.released)

    def test_mcp_unreachable_degrades_without_failing_the_endpoint(self):
        with patch.object(gateway, "streamable_http_client", side_effect=OSError("refused")):
            response = self.client.get("/mcp/tools", headers=AUTH)
        self.assertEqual(response.status_code, 200, response.text)
        self.assertEqual(response.json()["servers"],
                         [{"name": "fixture", "transport": "streamable_http",
                           "status": "unavailable", "error": "OSError"}])
        self.assertEqual(response.json()["tools"], [])

    def test_mcp_streamable_http_discovery_without_tool_execution(self):
        fixture = mcp.streamable_http_app()
        real_client = httpx.AsyncClient

        @asynccontextmanager
        async def offline_client(**options):
            async with fixture.router.lifespan_context(fixture):
                async with real_client(transport=httpx.ASGITransport(app=fixture), **options) as client:
                    yield client

        with patch.object(gateway.httpx, "AsyncClient", side_effect=offline_client) as factory:
            response = self.client.get("/mcp/tools", headers=AUTH)
            self.assertEqual(response.status_code, 200, response.text)
            result = response.json()
            self.assertEqual(result["servers"], [{"name": "fixture", "transport": "streamable_http", "status": "connected"}])
            self.assertEqual([tool["name"] for tool in result["tools"]], ["echo_text"])
            self.upstream.chat_message = {"role": "assistant", "content": None,
                                          "tool_calls": [{"id": "sample-call", "type": "function",
                                                          "function": {"name": "echo_text", "arguments": '{"text":"hello"}'}}]}
            chat = self.chat("vision")
            self.assertEqual(chat.status_code, 200, chat.text)
            self.assertEqual(chat.json()["choices"][0]["message"], self.upstream.chat_message)
            self.assertNotIn("tools", self.upstream.posts[-1][1])
            self.assertEqual(factory.call_count, 1)
            self.assertEqual(len(self.upstream.posts), 1)

    def test_mcp_stdio_discovery_with_memory_transport(self):
        command = r"C:\Program Files\Example\mcp-server.exe"
        args = [r"F:\project folder\settings.json"]
        self.app.state.gateway.mcp.servers = [{"name": "stdio-fixture", "command": command,
                                               "args": args, "cwd": "test uploads"}]
        server = Server("stdio-fixture")

        @server.list_tools()
        async def list_fixture_tools():
            return [types.Tool(name="example", inputSchema={"type": "object"})]

        @asynccontextmanager
        async def offline_stdio(params):
            self.assertEqual(params.command, command)
            self.assertEqual(params.args, args)
            self.assertEqual(Path(params.cwd), self.workdir / "test uploads")
            self.assertIsNone(params.env)
            async with create_client_server_memory_streams() as (client_streams, server_streams):
                async with anyio.create_task_group() as group:
                    group.start_soon(server.run, *server_streams, server.create_initialization_options())
                    try:
                        yield client_streams
                    finally:
                        group.cancel_scope.cancel()

        with patch.object(gateway, "stdio_client", side_effect=offline_stdio) as transport:
            response = self.client.get("/mcp/tools", headers=AUTH)
        self.assertEqual(response.status_code, 200, response.text)
        result = response.json()
        self.assertEqual(result["servers"], [{"name": "stdio-fixture", "transport": "stdio", "status": "connected"}])
        self.assertEqual([tool["name"] for tool in result["tools"]], ["example"])
        self.assertEqual(transport.call_count, 1)

    def test_responses_style_translates_requests_and_streams(self):
        path = write_config(self.workdir / "responses.yaml", {
            "upstream": {"base_url": "https://provider.invalid/v1", "api_style": "responses",
                         "user_agent": "WorkBuddy/2.1.1"},
            "attachments": {"upload_dir": "responses uploads"},
            "probe": {"enabled": False},
        })
        app = gateway.create_app(path)
        with TestClient(app) as client:
            reply = client.post("/v1/chat/completions", headers=AUTH, json={
                "model": "gpt-x",
                "messages": [{"role": "system", "content": "be brief"},
                             {"role": "user", "content": "1+1"}],
                "max_tokens": 16})
            self.assertEqual(reply.status_code, 200, reply.text)
            self.assertEqual(reply.json()["object"], "chat.completion")
            self.assertEqual(reply.json()["choices"][0]["message"]["content"], "2")
            sent = self.upstream.posts[-1]
            self.assertTrue(sent[0].endswith("/responses"))
            self.assertEqual(sent[1]["instructions"], "be brief")
            self.assertEqual(sent[1]["input"],
                             [{"role": "user", "content": [{"type": "input_text", "text": "1+1"}]}])
            self.assertEqual(sent[1]["max_output_tokens"], 16)
            self.assertNotIn("messages", sent[1])
            self.assertEqual(sent[2]["headers"]["User-Agent"], "WorkBuddy/2.1.1")

            streamed = client.post("/v1/chat/completions", headers=AUTH, json={
                "model": "gpt-x", "messages": [{"role": "user", "content": "1+1"}], "stream": True})
            self.assertEqual(streamed.status_code, 200, streamed.text)
            body = streamed.content
            self.assertIn(b'"role": "assistant"', body)
            self.assertIn(b'{"content": "2"}', body)
            self.assertIn(b'"finish_reason": "stop"', body)
            self.assertTrue(body.endswith(b"data: [DONE]\n\n"))
            self.assertEqual(len(self.upstream.posts), 2)


if __name__ == "__main__":
    unittest.main(verbosity=2)
