#!/usr/bin/env python3
"""Local companion gateway for WorkBuddy Android. No APK modifications."""
from __future__ import annotations

import argparse
import asyncio
import base64
import hmac
import json
import os
import re
import sqlite3
import time
import uuid
from contextlib import AsyncExitStack, asynccontextmanager, closing
from dataclasses import dataclass
from datetime import timedelta
from ipaddress import ip_address
from pathlib import Path
from urllib.parse import urlsplit

import aiohttp
import yaml
from fastapi import Depends, FastAPI, HTTPException, Request
from fastapi.responses import JSONResponse, StreamingResponse
from fastapi.security import HTTPAuthorizationCredentials, HTTPBearer
from starlette.background import BackgroundTask
from starlette.datastructures import UploadFile

try:
    import httpx
    from mcp import ClientSession, StdioServerParameters
    from mcp.client.stdio import stdio_client
    from mcp.client.streamable_http import streamable_http_client
except ImportError:
    ClientSession = None

DEFAULT_CONFIG = Path(__file__).resolve().with_name("config.yaml")
MAX_FILE_BYTES = 5 * 1024 * 1024
MAX_SESSION_BYTES = 20 * 1024 * 1024
MAX_STORE_BYTES = 128 * 1024 * 1024
MAX_CHAT_BYTES = 16 * 1024 * 1024
MAX_CATALOG_BYTES = 4 * 1024 * 1024
MAX_FILES = 8
IMAGE_MIME = {"png": "image/png", "jpg": "image/jpeg", "jpeg": "image/jpeg",
              "webp": "image/webp", "gif": "image/gif", "bmp": "image/bmp"}
SID = re.compile(r"[a-z0-9][a-z0-9_-]{0,63}")
bearer = HTTPBearer(auto_error=False)
# Upstream answers worth retrying: the request never produced usable content.
RETRYABLE_STATUS = frozenset({408, 425, 429, 500, 502, 503, 504})


async def pause(seconds: float) -> None:
    """Delay between attempts. Tests replace this to avoid real waits."""
    await asyncio.sleep(seconds)


def resolve_config(path: str | Path | None = None) -> Path:
    return Path(path or os.getenv("GATEWAY_CONFIG") or DEFAULT_CONFIG).resolve()


def load_config(path: Path) -> dict:
    with path.open(encoding="utf-8") as file:
        config = yaml.safe_load(file)
    if not isinstance(config, dict):
        raise ValueError("Gateway configuration must be a YAML mapping")
    return config


def checked_sid(sid: str) -> str:
    if not SID.fullmatch(sid):
        raise HTTPException(400, "Session ID must have 1-64 lowercase letters, digits, hyphens or underscores; start with a letter or digit")
    return sid


def endpoint_url(url: str, *, local_only: bool = False) -> str:
    parsed = urlsplit(url)
    host = parsed.hostname
    try:
        loopback = bool(host and ip_address(host).is_loopback)
    except ValueError:
        loopback = False
    if (parsed.scheme not in {"http", "https"} or not host or parsed.username is not None
            or parsed.query or parsed.fragment or (local_only and not loopback)
            or (parsed.scheme == "http" and not (loopback or host == "localhost"))):
        raise ValueError("MCP URL must use a loopback IP" if local_only else
                         "Upstream must use HTTPS or loopback HTTP, without credentials, query or fragment")
    return url


class MCPManager:
    def __init__(self, config: dict, directory: Path) -> None:
        self.servers = config.get("servers") or []
        self.timeout = float(config.get("timeout_seconds", 10))
        if not 0 < self.timeout <= 60:
            raise ValueError("mcp.timeout_seconds must be between 0 and 60")
        self.directory = directory

    @property
    def available(self) -> bool:
        return ClientSession is not None

    async def _discover(self, spec: dict) -> list[dict]:
        transport = spec.get("transport", "stdio")
        async with asyncio.timeout(self.timeout), AsyncExitStack() as stack:
            if transport == "stdio":
                cwd = self.directory / spec.get("cwd", ".")
                params = StdioServerParameters(command=spec["command"], args=spec.get("args", []),
                                               env=spec.get("env"), cwd=cwd)
                read, write = await stack.enter_async_context(stdio_client(params))
            elif transport == "streamable_http":
                url = endpoint_url(spec["url"], local_only=True)
                headers = {}
                if token_env := spec.get("token_env"):
                    token = os.environ[token_env]
                    if not token:
                        raise ValueError("MCP token is empty")
                    headers["Authorization"] = f"Bearer {token}"
                client = await stack.enter_async_context(httpx.AsyncClient(
                    headers=headers, trust_env=False, follow_redirects=False, timeout=self.timeout))
                read, write, _ = await stack.enter_async_context(streamable_http_client(url, http_client=client))
            else:
                raise ValueError("Unsupported MCP transport")
            session = await stack.enter_async_context(ClientSession(
                read, write, read_timeout_seconds=timedelta(seconds=self.timeout)))
            await session.initialize()
            tools = []
            cursor = None
            for _ in range(10):
                page = await session.list_tools(cursor=cursor)
                tools.extend({"server": spec["name"], "name": tool.name,
                              "description": tool.description or "", "inputSchema": tool.inputSchema}
                             for tool in page.tools)
                cursor = page.nextCursor
                if not cursor:
                    return tools
            raise ValueError("Too many MCP tool-list pages")

    async def list_tools(self) -> dict:
        async def inspect(spec: dict) -> tuple[dict, list[dict]]:
            status = {"name": spec.get("name", "unnamed"), "transport": spec.get("transport", "stdio")}
            if not self.available:
                return {**status, "status": "unavailable", "error": "MCP SDK not installed"}, []
            try:
                tools = await self._discover(spec)
                return {**status, "status": "connected"}, tools
            except Exception as error:
                return {**status, "status": "unavailable", "error": type(error).__name__}, []

        results = await asyncio.gather(*(inspect(spec) for spec in self.servers))
        return {"servers": [status for status, _ in results],
                "tools": [tool for _, tools in results for tool in tools]}


def image_type(data: bytes) -> str | None:
    if data.startswith(b"\x89PNG\r\n\x1a\n"):
        return "image/png"
    if data.startswith(b"\xff\xd8\xff"):
        return "image/jpeg"
    if data.startswith(b"RIFF") and data[8:12] == b"WEBP":
        return "image/webp"
    if data.startswith((b"GIF87a", b"GIF89a")):
        return "image/gif"
    if data.startswith(b"BM"):
        return "image/bmp"
    return None


class SessionStore:
    """Single-user attachment storage. Client labels never become disk paths."""

    def __init__(self, directory: Path, config: dict) -> None:
        directory.mkdir(parents=True, exist_ok=True)
        self.path = directory / "attachments.sqlite3"
        self.text_exts = set(config.get("text_exts", ["txt", "md", "csv", "json"]))
        self.image_exts = set(config.get("image_exts", IMAGE_MIME)) & IMAGE_MIME.keys()
        with closing(sqlite3.connect(self.path)) as db, db:
            db.execute("""CREATE TABLE IF NOT EXISTS attachments (
                sid TEXT NOT NULL, id TEXT NOT NULL, name TEXT NOT NULL, mime TEXT NOT NULL,
                size INTEGER NOT NULL, saved_at INTEGER NOT NULL, data BLOB NOT NULL
            )""")

    def add(self, sid: str, filename: str, data: bytes) -> dict:
        checked_sid(sid)
        if (not filename or len(filename) > 160 or not filename.isprintable()
                or "/" in filename or "\\" in filename):
            raise HTTPException(400, "Invalid attachment name")
        if not data:
            raise HTTPException(400, "Attachment is empty")
        if len(data) > MAX_FILE_BYTES:
            raise HTTPException(413, "Attachment exceeds 5 MiB")
        ext = Path(filename).suffix.lower().lstrip(".")
        if ext in self.image_exts:
            mime = IMAGE_MIME[ext]
            if image_type(data) != mime:
                raise HTTPException(415, "Image data does not match the file extension")
        elif ext in self.text_exts:
            try:
                if "\x00" in data.decode("utf-8-sig"):
                    raise ValueError("NUL in text")
            except ValueError as error:
                raise HTTPException(415, "Text attachments must be UTF-8 text") from error
            mime = "text/plain"
        else:
            raise HTTPException(415, "Unsupported attachment type")
        entry = {"id": uuid.uuid4().hex, "name": filename, "size": len(data), "saved_at": int(time.time())}
        with closing(sqlite3.connect(self.path)) as db, db:
            db.execute("BEGIN IMMEDIATE")
            count, size = db.execute("SELECT COUNT(*), COALESCE(SUM(size), 0) FROM attachments WHERE sid = ?",
                                     (sid,)).fetchone()
            if count >= MAX_FILES or size + len(data) > MAX_SESSION_BYTES:
                raise HTTPException(413, "Session attachment quota exceeded")
            total, = db.execute("SELECT COALESCE(SUM(size), 0) FROM attachments").fetchone()
            if total + len(data) > MAX_STORE_BYTES:
                raise HTTPException(413, "Gateway attachment quota exceeded")
            db.execute("INSERT INTO attachments VALUES (?, ?, ?, ?, ?, ?, ?)",
                       (sid, entry["id"], filename, mime, len(data), entry["saved_at"], data))
        return entry

    def list(self, sid: str, *, include_data: bool = False) -> list[dict]:
        checked_sid(sid)
        query = ("SELECT id, name, size, saved_at, mime, data FROM attachments WHERE sid = ? ORDER BY rowid"
                 if include_data else "SELECT id, name, size, saved_at FROM attachments WHERE sid = ? ORDER BY rowid")
        with closing(sqlite3.connect(self.path)) as db:
            db.row_factory = sqlite3.Row
            return [dict(row) for row in db.execute(query, (sid,))]

    def clear(self, sid: str) -> None:
        checked_sid(sid)
        with closing(sqlite3.connect(self.path)) as db, db:
            db.execute("PRAGMA secure_delete = ON")
            db.execute("DELETE FROM attachments WHERE sid = ?", (sid,))


@dataclass(frozen=True)
class Model:
    vision: bool
    window: int | None
    output_reserve: int
    image_cost: int

    @classmethod
    def from_catalog(cls, entry: dict) -> Model:
        window = next((value for key in ("context_window", "context_length", "max_model_len")
                       if type(value := entry.get(key)) is int and value >= 2), None)
        architecture = entry.get("architecture")
        modalities = entry.get("input_modalities")
        if not isinstance(modalities, list) and isinstance(architecture, dict):
            modalities = architecture.get("input_modalities")
        declared = entry.get("vision")
        vision = declared if type(declared) is bool else isinstance(modalities, list) and "image" in modalities
        reserve = min(4096, max(1, window // 4)) if window else 4096
        return cls(vision, window, reserve, 2048)

    @classmethod
    def from_config(cls, config: dict) -> Model:
        window = config["context_window"]
        if type(window) is not int or window < 2:
            raise ValueError("Model context_window must be an integer >= 2")
        reserve = config.get("output_reserve", min(4096, window // 4 or 1))
        image_cost = config.get("image_token_estimate", 2048)
        vision = config.get("vision", False)
        if (type(reserve) is not int or not 0 < reserve < window
                or type(image_cost) is not int or image_cost < 1 or type(vision) is not bool):
            raise ValueError("Invalid model output_reserve, image_token_estimate or vision setting")
        return cls(vision, window, reserve, image_cost)


def bytes_used(text: str) -> int:
    return len(text.encode("utf-8", errors="replace"))


def json_cost(data: object) -> int:
    return bytes_used(json.dumps(data, ensure_ascii=False, separators=(",", ":")))


def input_cost(body: dict, image_cost: int) -> int:
    # UTF-8 bytes are a conservative text estimate, not the provider's tokenizer.
    size = 8
    for message in body["messages"]:
        size += 8 + json_cost({key: value for key, value in message.items() if key != "content"})
        content = message.get("content")
        if isinstance(content, str):
            size += bytes_used(content)
        elif isinstance(content, list):
            for part in content:
                size += 8 + (image_cost if part.get("type") == "image_url" else bytes_used(part["text"]))
    for key in ("tools", "functions", "tool_choice", "function_call", "response_format"):
        if key in body:
            size += json_cost(body[key])
    return size


def to_responses_body(payload: dict) -> dict:
    """Translate a Chat Completions request into a Responses API request."""
    instructions, items = [], []
    for message in payload["messages"]:
        content = message.get("content")
        if message.get("role") == "system" and isinstance(content, str):
            instructions.append(content)
            continue
        parts = []
        if isinstance(content, str):
            parts.append({"type": "input_text", "text": content})
        elif isinstance(content, list):
            for part in content:
                if part.get("type") == "text":
                    parts.append({"type": "input_text", "text": part["text"]})
                else:
                    parts.append({"type": "input_image", "image_url": part["image_url"]["url"]})
        items.append({"role": message["role"], "content": parts or ""})
    body = {"model": payload["model"], "input": items}
    if instructions:
        body["instructions"] = "\n\n".join(instructions)
    if payload.get("stream"):
        body["stream"] = True
    for key in ("max_tokens", "max_completion_tokens"):
        if isinstance(payload.get(key), int):
            body["max_output_tokens"] = payload[key]
    for key in ("temperature", "top_p"):
        if payload.get(key) is not None:
            body[key] = payload[key]
    return body


def from_responses_json(data: dict) -> dict:
    """Translate a completed Responses payload into a Chat Completions payload."""
    text = [part.get("text") or ""
            for item in data.get("output") or [] if item.get("type") == "message"
            for part in item.get("content") or [] if part.get("type") == "output_text"]
    usage = data.get("usage") or {}
    return {
        "id": data.get("id", ""),
        "object": "chat.completion",
        "created": data.get("created_at") or int(time.time()),
        "model": data.get("model", ""),
        "choices": [{"index": 0, "message": {"role": "assistant", "content": "".join(text) or None},
                     "finish_reason": "stop" if data.get("status") == "completed" else "length"}],
        "usage": {"prompt_tokens": usage.get("input_tokens", 0),
                  "completion_tokens": usage.get("output_tokens", 0),
                  "total_tokens": usage.get("total_tokens", 0)},
    }


def sse_frame(payload: dict) -> bytes:
    return b"data: " + json.dumps(payload, ensure_ascii=False).encode() + b"\n\n"


async def responses_stream(upstream, model: str):
    """Translate Responses SSE events into Chat Completions chunks."""
    buffer = b""
    finished = False
    started = False
    envelope = {"id": f"chatcmpl-{uuid.uuid4().hex[:24]}", "object": "chat.completion.chunk",
                "created": int(time.time()), "model": model}

    def frame(delta: dict, finish=None) -> bytes:
        return sse_frame({**envelope, "choices": [{"index": 0, "delta": delta, "finish_reason": finish}]})

    async for chunk in upstream.content.iter_any():
        buffer += chunk
        while b"\n" in buffer:
            line, buffer = buffer.split(b"\n", 1)
            line = line.strip()
            if not line.startswith(b"data:"):
                continue
            raw = line[5:].strip()
            if not raw or raw == b"[DONE]":
                continue
            try:
                event = json.loads(raw)
            except ValueError:
                continue
            if not isinstance(event, dict):
                continue
            kind = event.get("type")
            if kind == "response.output_text.delta":
                text = event.get("delta") or ""
                if not text:
                    continue
                if not started:
                    # A leading role chunk matches what OpenAI-compatible clients expect.
                    yield frame({"role": "assistant", "content": ""})
                    started = True
                yield frame({"content": text})
            elif kind in ("response.reasoning_summary_text.delta", "response.reasoning_text.delta"):
                text = event.get("delta") or ""
                if text:
                    if not started:
                        yield frame({"role": "assistant", "content": ""})
                        started = True
                    yield frame({"reasoning_content": text})
            elif kind == "response.completed":
                usage = (event.get("response") or {}).get("usage") or {}
                if not started:
                    yield frame({"role": "assistant", "content": ""})
                yield sse_frame({**envelope,
                                 "choices": [{"index": 0, "delta": {}, "finish_reason": "stop"}],
                                 "usage": {"prompt_tokens": usage.get("input_tokens", 0),
                                           "completion_tokens": usage.get("output_tokens", 0),
                                           "total_tokens": usage.get("total_tokens", 0)}})
                finished = True
                break
            elif kind in ("response.failed", "error"):
                finished = True
                break
        if finished:
            break
    yield b"data: [DONE]\n\n"


class Gateway:
    def __init__(self, config: dict, directory: Path) -> None:
        self.key = os.getenv("GATEWAY_API_KEY", "")
        if len(self.key) < 16 or not all(33 <= ord(char) <= 126 for char in self.key):
            raise ValueError("Set GATEWAY_API_KEY to a separate ASCII token with at least 16 characters")
        self.upstream = config.get("upstream", {})
        self.output_limit_field = self.upstream.get("output_limit_field", "max_tokens")
        if self.output_limit_field not in ("max_tokens", "max_completion_tokens"):
            raise ValueError("upstream.output_limit_field must be max_tokens or max_completion_tokens")
        self.api_style = self.upstream.get("api_style", "chat")
        if self.api_style not in ("chat", "responses"):
            raise ValueError("upstream.api_style must be chat or responses")
        self.user_agent = str(self.upstream.get("user_agent") or "").strip()
        url = os.getenv("UPSTREAM_BASE_URL") or self.upstream.get("base_url")
        self.upstream_url = endpoint_url(url).rstrip("/") if url else None
        self.model_overrides = {name: Model.from_config(spec) for name, spec in (config.get("models") or {}).items()}
        self.catalog: dict[str, Model] = {}
        self.catalog_expires = 0.0
        self.catalog_lock = asyncio.Lock()
        self.max_attachment_chars = int(config.get("context", {}).get("max_attachment_chars", 12000))
        if self.max_attachment_chars < 1:
            raise ValueError("context.max_attachment_chars must be positive")
        retry = config.get("retry") or {}
        self.retry_attempts = int(retry.get("attempts", 3))
        self.retry_delay = float(retry.get("delay_seconds", 10))
        if not 1 <= self.retry_attempts <= 5:
            raise ValueError("retry.attempts must be between 1 and 5")
        if not 0 <= self.retry_delay <= 60:
            raise ValueError("retry.delay_seconds must be between 0 and 60")
        probe = config.get("probe") or {}
        self.probe_enabled = bool(probe.get("enabled", True))
        self.probe_timeout = float(probe.get("timeout_seconds", 10))
        self.probe_ttl = float(probe.get("ttl_seconds", 600))
        self.probe_concurrency = int(probe.get("max_concurrency", 4))
        self.probe_prompt = str(probe.get("prompt", "1+1"))
        self.probe_budget = int(probe.get("max_output_tokens", 64))
        if self.probe_timeout <= 0 or self.probe_ttl < 0 or not 1 <= self.probe_concurrency <= 16:
            raise ValueError("probe.timeout_seconds, ttl_seconds and max_concurrency are out of range")
        if not self.probe_prompt or not 1 <= self.probe_budget <= 4096:
            raise ValueError("probe.prompt and probe.max_output_tokens are out of range")
        self.health: dict[str, tuple[bool, float]] = {}
        self.health_lock = asyncio.Lock()
        attachments = config.get("attachments", {})
        self.store = SessionStore(directory / attachments.get("upload_dir", "uploads"), attachments)
        self.mcp = MCPManager(config.get("mcp", {}), directory)
        self.session: aiohttp.ClientSession

    @property
    def models(self) -> dict[str, Model]:
        return self.catalog | self.model_overrides

    def upstream_headers(self, *, with_user_agent: bool = True) -> dict[str, str]:
        key = os.getenv("UPSTREAM_API_KEY") or self.upstream.get("api_key")
        headers = {"Authorization": f"Bearer {key}"} if key else {}
        # Some providers allowlist the client on the chat endpoint only, and stall or
        # reject the same identifier on /models. Keep the UA off catalog requests.
        if with_user_agent and self.user_agent:
            headers["User-Agent"] = self.user_agent
        return headers

    async def refresh_catalog(self) -> None:
        if not self.upstream_url or time.monotonic() < self.catalog_expires:
            return
        async with self.catalog_lock:
            if time.monotonic() < self.catalog_expires:
                return
            ttl = 30
            try:
                async with self.session.get(f"{self.upstream_url}/models",
                                            headers=self.upstream_headers(with_user_agent=False),
                                            allow_redirects=False, timeout=aiohttp.ClientTimeout(total=15)) as response:
                    if response.status != 200:
                        return
                    raw = bytearray()
                    async for chunk in response.content.iter_chunked(65536):
                        if len(raw) + len(chunk) > MAX_CATALOG_BYTES:
                            return
                        raw.extend(chunk)
                data = json.loads(raw)
                entries = data.get("data") if isinstance(data, dict) else None
                if not isinstance(entries, list):
                    return
                self.catalog = {entry["id"]: Model.from_catalog(entry) for entry in entries
                                if isinstance(entry, dict) and isinstance(entry.get("id"), str) and entry["id"]}
                ttl = 300
            except (TimeoutError, aiohttp.ClientError, ValueError, RecursionError):
                pass  # Some compatible providers do not implement /models.
            finally:
                self.catalog_expires = time.monotonic() + ttl

    def model_healthy(self, name: str) -> bool | None:
        """Last probe result for a model, or None when unknown or expired."""
        entry = self.health.get(name)
        if entry is None or time.monotonic() >= entry[1]:
            return None
        return entry[0]

    async def probe_model(self, name: str) -> bool:
        """One minimal completion. Only a usable answer counts as healthy."""
        if self.api_style == "responses":
            path = "/responses"
            body = {"model": name, "input": self.probe_prompt, "max_output_tokens": self.probe_budget, "stream": False}
        else:
            path = "/chat/completions"
            body = {"model": name, "messages": [{"role": "user", "content": self.probe_prompt}],
                    "max_tokens": self.probe_budget, "stream": False}
        try:
            response = await self.session.post(f"{self.upstream_url}{path}", json=body,
                                               headers=self.upstream_headers(), allow_redirects=False,
                                               timeout=aiohttp.ClientTimeout(total=self.probe_timeout))
            async with response:
                if response.status != 200:
                    return False
                raw = bytearray()
                async for chunk in response.content.iter_chunked(65536):
                    if len(raw) + len(chunk) > MAX_CATALOG_BYTES:
                        return False
                    raw.extend(chunk)
            data = json.loads(raw)
        except (TimeoutError, asyncio.TimeoutError, aiohttp.ClientError, ValueError, RecursionError):
            return False
        if not isinstance(data, dict):
            return False
        if self.api_style == "responses":
            return isinstance(data.get("output"), list) and bool(data["output"])
        choices = data.get("choices")
        return isinstance(choices, list) and bool(choices)

    async def probe_models(self, names: list[str], *, force: bool = False) -> dict[str, bool]:
        """Probe unknown or expired models and cache the verdict."""
        if not self.upstream_url or not self.probe_enabled:
            return {}
        todo = [name for name in names if force or self.model_healthy(name) is None]
        if not todo:
            return {}
        expires = time.monotonic() + self.probe_ttl
        gate = asyncio.Semaphore(self.probe_concurrency)

        async def one(name: str) -> None:
            async with gate:
                ok = await self.probe_model(name)
            async with self.health_lock:
                self.health[name] = (ok, expires)

        await asyncio.gather(*(one(name) for name in todo))
        return {name: self.health[name][0] for name in todo}

    async def available_models(self, *, force: bool = False) -> dict[str, Model]:
        """Models /v1/models advertises: probed-usable only, unknown kept."""
        await self.refresh_catalog()
        models = self.models
        if self.probe_enabled and models:
            await self.probe_models(list(models), force=force)
        return {name: model for name, model in models.items() if self.model_healthy(name) is not False}

    def prepare_chat(self, request: dict) -> tuple[dict, str | None, list[dict], bool]:
        body = dict(request)
        model = body.get("model")
        if not isinstance(model, str) or not model.strip():
            raise HTTPException(400, "model must be a non-empty string")
        sid = None
        models = self.models
        if model not in models and "@" in model:
            model, suffix = model.rsplit("@", 1)
            sid = checked_sid(suffix)
            if not model.strip():
                raise HTTPException(400, "model is missing before the attachment session")
        capability = models.get(model)
        body["model"] = model
        if body.get("stream") is not None and type(body["stream"]) is not bool:
            raise HTTPException(400, "stream must be a boolean")
        messages = body.get("messages")
        if not isinstance(messages, list) or not messages:
            raise HTTPException(400, "messages must be a non-empty array")
        body["messages"] = messages = [self._message(message) for message in messages]
        entries = self.store.list(sid, include_data=True) if sid is not None else []
        user = next((message for message in reversed(messages) if message["role"] == "user"), None)
        if entries and user is None:
            raise HTTPException(400, "Attachments require a user message")
        images = [entry for entry in entries if entry["mime"] in IMAGE_MIME.values()]
        inline_images = any(isinstance(message.get("content"), list)
                            and any(part["type"] == "image_url" for part in message["content"])
                            for message in messages)
        if (images or inline_images) and not (capability and capability.vision):
            raise HTTPException(400, "The selected model is not configured for image input")
        if images:
            content = user.get("content")
            parts = list(content) if isinstance(content, list) else ([{"type": "text", "text": content}] if content else [])
            for entry in images:
                encoded = base64.b64encode(entry["data"]).decode("ascii")
                parts.append({"type": "image_url", "image_url": {"url": f"data:{entry['mime']};base64,{encoded}"}})
            user["content"] = parts

        text_budget = None
        limits = []
        for key in ("max_tokens", "max_completion_tokens"):
            value = body.get(key)
            if value is None:
                body.pop(key, None)
            elif type(value) is not int or value < 1:
                raise HTTPException(400, f"{key} must be a positive integer")
            else:
                limits.append(value)
        if len(limits) > 1:
            raise HTTPException(400, "Use only one of max_tokens and max_completion_tokens")
        if capability and capability.window is not None:
            reserve = limits[0] if limits else capability.output_reserve
            text_budget = capability.window - reserve - input_cost(body, capability.image_cost)
            if text_budget < 0:
                raise HTTPException(413, f"Conversation exceeds the estimated input budget for model {model}")
            if not limits:
                body[self.output_limit_field] = reserve
        limited = self._insert_text(user, entries, text_budget) if entries else False
        metadata = [{key: value for key, value in entry.items() if key not in {"mime", "data"}} for entry in entries]
        return body, sid, metadata, limited

    @staticmethod
    def _message(message: dict) -> dict:
        if not isinstance(message, dict) or not isinstance(message.get("role"), str):
            raise HTTPException(400, "Each message must have a role")
        content = message.get("content")
        if isinstance(content, list):
            for part in content:
                if not isinstance(part, dict):
                    raise HTTPException(400, "Invalid message content part")
                if part.get("type") == "text" and isinstance(part.get("text"), str):
                    continue
                if (part.get("type") == "image_url" and isinstance(part.get("image_url"), dict)
                        and isinstance(part["image_url"].get("url"), str) and part["image_url"]["url"]):
                    continue
                raise HTTPException(400, "Only text and image_url content parts are supported")
        elif content is not None and not isinstance(content, str):
            raise HTTPException(400, "Invalid message content")
        return dict(message)

    def _insert_text(self, user: dict, entries: list[dict], budget: int | None) -> bool:
        content = user.get("content")
        as_parts = isinstance(content, list)
        if as_parts and budget is not None:
            budget -= 8  # One appended text part in input_cost().
        excerpts = []
        limited = False
        for entry in entries:
            if entry["mime"] != "text/plain":
                continue
            full = entry["data"].decode("utf-8-sig")
            excerpt = full[:self.max_attachment_chars]
            label = f"\n\n[Attachment: {entry['name']}]\n"
            if budget is not None:
                remaining = budget - bytes_used(label)
                if remaining <= 0:
                    limited = True
                    continue
                excerpt = excerpt.encode("utf-8")[:remaining].decode("utf-8", errors="ignore")
                if not excerpt and full:
                    limited = True
                    continue
                budget -= bytes_used(label) + bytes_used(excerpt)
            limited |= len(excerpt) < len(full)
            excerpts.append(label + excerpt)
        if excerpts:
            text = "".join(excerpts)
            user["content"] = [*content, {"type": "text", "text": text}] if as_parts else (content or "") + text
        return limited

    async def open_upstream(self, payload: dict) -> aiohttp.ClientResponse:
        if not self.upstream_url:
            raise HTTPException(503, "Set UPSTREAM_BASE_URL or upstream.base_url")
        path = "/responses" if self.api_style == "responses" else "/chat/completions"
        body = to_responses_body(payload) if self.api_style == "responses" else payload
        for attempt in range(1, self.retry_attempts + 1):
            if attempt > 1:
                await pause(self.retry_delay)
            last = attempt == self.retry_attempts
            try:
                response = await self.session.post(f"{self.upstream_url}{path}", json=body,
                                                   headers=self.upstream_headers(), allow_redirects=False)
            except asyncio.TimeoutError as error:
                if last:
                    raise HTTPException(504, "Upstream request timed out") from error
                continue
            except aiohttp.ClientError as error:
                if last:
                    raise HTTPException(502, "Could not reach upstream") from error
                continue
            if 200 <= response.status < 300:
                return response
            status = response.status
            response.release()
            if status in RETRYABLE_STATUS and not last:
                continue
            raise HTTPException(status if 400 <= status < 500 else 502, f"Upstream returned HTTP {status}")
        raise HTTPException(502, "Could not reach upstream")


async def limited_body(request: Request, limit: int) -> bytes:
    size = request.headers.get("content-length")
    if size is not None and (not size.isascii() or not size.isdecimal() or len(size) > 15):
        raise HTTPException(400, "Invalid Content-Length")
    if size is not None and int(size) > limit:
        raise HTTPException(413, "Request body too large")
    data = bytearray()
    async for chunk in request.stream():
        if len(data) + len(chunk) > limit:
            raise HTTPException(413, "Request body too large")
        data.extend(chunk)
    return bytes(data)


def create_app(config_path: str | Path | None = None) -> FastAPI:
    @asynccontextmanager
    async def lifespan(app: FastAPI):
        path = resolve_config(config_path)
        gateway = Gateway(load_config(path), path.parent)
        timeout = aiohttp.ClientTimeout(total=float(gateway.upstream.get("timeout_seconds", 120)))
        async with aiohttp.ClientSession(timeout=timeout) as gateway.session:
            app.state.gateway = gateway
            yield

    def authorised(request: Request, credentials: HTTPAuthorizationCredentials | None = Depends(bearer)) -> Gateway:
        gateway = request.app.state.gateway
        given = credentials.credentials if credentials else ""
        if not hmac.compare_digest(given.encode("utf-8"), gateway.key.encode("ascii")):
            raise HTTPException(401, "Invalid gateway API key", headers={"WWW-Authenticate": "Bearer"})
        return gateway

    app = FastAPI(title="WorkBuddy Local Gateway", lifespan=lifespan, docs_url=None,
                  redoc_url=None, openapi_url=None)

    @app.get("/health")
    async def health(gateway: Gateway = Depends(authorised)):
        return {"ok": True, "upstream_configured": gateway.upstream_url is not None,
                "mcp_sdk": gateway.mcp.available}

    @app.get("/v1/models")
    async def models(gateway: Gateway = Depends(authorised)):
        available = await gateway.available_models()
        return {"object": "list", "data": [{"id": name, "object": "model", "owned_by": "configured-upstream",
                                          "vision": model.vision, "context_window": model.window}
                                         for name, model in available.items()]}

    @app.post("/v1/models/probe")
    async def probe_models(gateway: Gateway = Depends(authorised)):
        """Re-probe every model and report what was dropped."""
        if not gateway.probe_enabled:
            raise HTTPException(409, "Model probing is disabled in the configuration")
        available = await gateway.available_models(force=True)
        return {"object": "list", "removed": sorted(set(gateway.models) - set(available)),
                "data": [{"id": name, "object": "model", "owned_by": "configured-upstream"}
                         for name in available]}

    @app.get("/mcp/tools")
    async def mcp_tools(gateway: Gateway = Depends(authorised)):
        return await gateway.mcp.list_tools()

    @app.post("/upload", status_code=201)
    async def upload(request: Request, gateway: Gateway = Depends(authorised)):
        if request.headers.get("content-type", "").split(";", 1)[0].strip().lower() != "multipart/form-data":
            raise HTTPException(415, "Use multipart/form-data with file and sid fields")
        data = await limited_body(request, MAX_FILE_BYTES + 64 * 1024)

        async def receive():
            return {"type": "http.request", "body": data, "more_body": False}

        multipart = Request(request.scope, receive=receive)
        async with multipart.form(max_files=1, max_fields=1, max_part_size=256) as form:
            sid, file = form.get("sid"), form.get("file")
            if not isinstance(sid, str) or not isinstance(file, UploadFile):
                raise HTTPException(400, "Specify a session ID and one attachment")
            entry = gateway.store.add(sid, file.filename or "", await file.read(MAX_FILE_BYTES + 1))
        return {"ok": True, "sid": sid, "file": entry}

    @app.get("/files")
    async def files(sid: str, gateway: Gateway = Depends(authorised)):
        return {"sid": sid, "files": gateway.store.list(sid)}

    @app.delete("/files")
    async def clear_files(sid: str, gateway: Gateway = Depends(authorised)):
        gateway.store.clear(sid)
        return {"ok": True, "sid": sid}

    @app.post("/v1/chat/completions")
    async def chat_completions(request: Request, gateway: Gateway = Depends(authorised)):
        raw = await limited_body(request, MAX_CHAT_BYTES)
        try:
            body = json.loads(raw)
        except (ValueError, RecursionError) as error:
            raise HTTPException(400, "Invalid JSON request") from error
        if not isinstance(body, dict):
            raise HTTPException(400, "Expected a JSON object")
        await gateway.refresh_catalog()
        payload, sid, entries, limited = gateway.prepare_chat(body)
        upstream = await gateway.open_upstream(payload)
        if payload.get("stream"):
            if upstream.content_type != "text/event-stream":
                upstream.release()
                raise HTTPException(502, "Upstream did not return an SSE stream")

            async def raw_chunks():
                async for chunk in upstream.content.iter_any():
                    yield chunk

            async def chunks():
                try:
                    stream = (responses_stream(upstream, payload["model"])
                              if gateway.api_style == "responses" else raw_chunks())
                    async for frame in stream:
                        yield frame
                except (asyncio.TimeoutError, aiohttp.ClientError):
                    # The stream died mid-answer. Retrying here would duplicate the visible
                    # text, so end the stream instead of leaving the client generating.
                    yield b"data: [DONE]\n\n"
                finally:
                    upstream.release()

            return StreamingResponse(chunks(), media_type="text/event-stream",
                                     headers={"Cache-Control": "no-cache", "X-Attachment-Context-Limited": str(limited).lower()},
                                     background=BackgroundTask(upstream.release))
        try:
            async with upstream:
                response = await upstream.json(content_type=None)
        except asyncio.TimeoutError as error:
            raise HTTPException(504, "Upstream response timed out") from error
        except (ValueError, aiohttp.ClientError) as error:
            raise HTTPException(502, "Invalid upstream response") from error
        if not isinstance(response, dict):
            raise HTTPException(502, "Invalid upstream response")
        if gateway.api_style == "responses":
            response = from_responses_json(response)
        if sid is not None:
            response = {**response, "sid": sid, "attachments": entries, "attachment_context_limited": limited}
        return JSONResponse(response)

    return app


def server_options(config: dict, directory: Path, host: str | None = None, port: int | None = None) -> dict:
    settings = config.get("server", {})
    address = ip_address(host or settings.get("host", "127.0.0.1"))
    cert = settings.get("ssl_certfile")
    key = settings.get("ssl_keyfile")
    if (address.is_unspecified or address.is_multicast or
            not (address.is_loopback or (address.is_private and not address.is_reserved))):
        raise ValueError("Bind to a loopback or specific private network IP, not a wildcard")
    if bool(cert) != bool(key) or (not address.is_loopback and not cert):
        raise ValueError("TLS certificate and key are required together, and mandatory for LAN access")
    options = {"host": str(address), "port": port if port is not None else settings.get("port", 8787),
               "proxy_headers": False}
    if cert and key:
        options.update(ssl_certfile=str(directory / cert), ssl_keyfile=str(directory / key))
    return options


app = create_app()


def main() -> None:
    parser = argparse.ArgumentParser()
    parser.add_argument("--config")
    parser.add_argument("--host")
    parser.add_argument("--port", type=int)
    args = parser.parse_args()

    import uvicorn

    path = resolve_config(args.config)
    options = server_options(load_config(path), path.parent, args.host, args.port)
    uvicorn.run(create_app(path), **options)


if __name__ == "__main__":
    main()
