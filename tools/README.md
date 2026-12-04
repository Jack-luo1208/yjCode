# WorkBuddy 模型清单工具链

给定制版 APK 配的批量测速 / 清洗工具。

## 为什么是外部工具而不是 app 内按钮

「添加供应商」页、模型页的 UI 全部编译在 `assets/index.android.bundle`（Hermes v99 字节码）里。
v99 没有可用的重汇编工具（`hbctool` 只支持到 v9x），只能做**等长字节指令编辑**。

等长编辑可以改操作数、改 string_id、改索引，但**无法插入新指令**——
所以"新增一个测速按钮 + 异步循环 + 状态管理 + 列表过滤"这类改动，字节码层面做不到。
那需要从 React 源码重新构建。

本工具链走的是另一条路：**直接操作 app 的数据文件**。
app 每次启动都从 `files/workbuddy-providers.json` 读模型清单，
所以改这个文件 + 重启 = 模型列表立刻生效，效果与 app 内删按钮一致。

## 前置条件

app 必须可 `run-as`，即 `android:debuggable="true"`。
发布版是 `false`，需用仓库 Release 里的 **debuggable 版** APK（同一签名，`install -r` 可保留数据）。

```bash
adb install -r workbuddy-v2.1.1-custom-debuggable.apk
adb shell run-as ai.workbuddy.mobile id     # 能输出 uid 即可
```

## 数据文件

```
/data/data/ai.workbuddy.mobile/files/workbuddy-providers.json
```

结构（数组，每个供应商一项）：

```json
[{
  "id": "p_mx7jt8ab",
  "name": "X666",
  "baseUrl": "https://x666.me/v1",
  "requiresKey": true,
  "maskedKey": "sk-••••I9s4",
  "health": "ok",
  "modelsPath": "/models",
  "chatPath": "/chat/completions",
  "apiStyle": "openai",
  "models": ["grok-4.5", "nemotron-3.5-super-vl", "..."]
}]
```

真实 API Key 不在这个文件里——它在系统安全存储（SecureStore / Keystore）中，
`maskedKey` 只是展示用的掩码。所以跑测速时要把明文 key 传给脚本。

## 三个脚本

### 1. `sync_cfg.py` — 拉取 / 写回配置

```bash
python sync_cfg.py pull     # 设备 -> providers.json
python sync_cfg.py push     # providers.json -> 设备
```

二进制安全（`exec-out` + `tee`），不会像 PowerShell 重定向那样把文件写成 UTF-16。

### 2. `probe_all.py` — 批量测速

对每个模型发**流式** chat 请求（app 对话走的就是流式，非流式可用不代表 app 能用）。

```bash
python probe_all.py --key sk-xxxx --concurrency 2 --retries 3 --delay 1.2
```

| 参数 | 说明 |
| :--- | :--- |
| `--concurrency` | 并发数，默认 4；供应商限流严的话降到 2 |
| `--retries` | 失败重试次数，默认 2 |
| `--delay` | 每请求间隔秒，默认 0.4；触发 429 时加大到 1.2+ |
| `--models` | 只测指定模型，用于**失败重试** |
| `--report` | 报告路径，默认 `report.json` |

状态分类：

| 状态 | 含义 | 是否重试 | 默认是否删除 |
| :--- | :--- | :--- | :--- |
| `chat_ok` | 流式 200，能对话 | — | 保留 |
| `upstream_503` | 上游故障 | ✔ | 重试仍失败才删 |
| `http_429` | 限流 | ✔（长退避） | **保留** |
| `timeout` / `error` | 网络问题 | ✔ | **保留** |
| `not_found` | 模型不存在 | ✘ | 删除 |
| `http_400` | 参数不兼容（embedding/rerank/guard 等非对话模型） | ✘ | 删除 |
| `http_410` | 已下线 | ✘ | 删除 |
| `non_chat` | 返回体无 `choices` | ✘ | 删除 |

**失败重试**直接用 `--models` 点名：

```bash
python probe_all.py --key sk-xxxx --retries 3 --delay 1.2 \
  --models particle-1 north-mini-code --report retry.json
```

### 3. `apply_filter.py` — 按报告清洗模型清单

```bash
python apply_filter.py --dry-run     # 预览删除项
python apply_filter.py --push        # 写回设备并重启 app
```

默认删除 `not_found` / `http_400` / `http_410` / `non_chat`，
保留 `http_429` / `timeout` / `error`（临时故障，不该误杀）。

覆盖默认行为：

```bash
python apply_filter.py --keep http_400 --dry-run    # 连 400 也保留
python apply_filter.py --drop http_429 --push       # 连限流的也删
```

## 实测结果（52 个模型）

```
OK   19/52
FAIL 33/52
  http_400        15   decision-model-preview, elephant-1, heygen-voice-1-turbo ...
  not_found       11   dots-3-note-preview, flint-v1.0, inkling ...
  http_410         6   diffusiongemma-26b-a4b-it, gpt-oss-20b, llama-3.2-90b-vision-instruct ...
  http_429         1   particle-1
```

清洗后 **52 → 20**，app 模型页只剩可用的。

限流恢复后重测 `particle-1` 通过（3/3 OK），确认它是临时 429，被正确保留。

## 完整流程

```bash
# 1. 装 debuggable 版
adb install -r workbuddy-v2.1.1-custom-debuggable.apk

# 2. 拉配置
python sync_cfg.py pull

# 3. 全量测速（限流严就降并发、加延迟）
python probe_all.py --key sk-xxxx --concurrency 2 --retries 3 --delay 1.0

# 4. 预览清洗结果
python apply_filter.py --dry-run

# 5. 写回并重启
python apply_filter.py --push

# 6. 对失败的再来一轮
python probe_all.py --key sk-xxxx --retries 3 --delay 1.2 \
  --models MODEL_A MODEL_B --report retry.json
python apply_filter.py --report retry.json --push
```

## 注意

- 每次跑批量测速都会消耗额度，先小批量试
- `--push` 之后 app 会自动重启，模型页立即反映新清单
- 若当前模型被删掉，app 会显示"尚未选择模型"，需要在模型页重新选一个

## 「添加供应商」页的多选

这个**已经有了**，不需要补丁：

- 「全选」按钮 → 勾选所有返回的模型
- 「清空」按钮 → 清空勾选
- 每个模型行可单独点选/取消
- 保存时只存勾选的

对应代码在 `ProvidersScreen`（模块 1172），勾选集是 `Set` 状态，
i18n 见 `providers.selectAll` / `providers.clearAll` / `providers.modelsHint`。
