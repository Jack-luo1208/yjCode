# yjCode — WorkBuddy Android 定制与本地网关

> 本仓库只存放我们自己的代码与文档：APK 定制打包链、本地 OpenAI 兼容网关、测试用例。
> 原来的反编译产物（`jadx-sources/`、`apktool/`、`js/` 三件套、`TEST-REPORT.md`、
> `patch/index.android.bundle.orig`）已全部移除，仓库从 6,539 个文件 / 约 83 MB 降到 20 个文件 / 约 1.7 MB。
> 需要反查应用内部结构时，从 Releases 下载 `WorkBuddy-v2.1.1-parsed-source.zip`，或从 git 历史取回。

## 应用画像

| 项 | 值 |
| --- | --- |
| 应用名 | WorkBuddy |
| 包名 | `ai.workbuddy.mobile` |
| 定制版包名 | `ai.yjcode.app`（应用名 yjCode，图标为棱面晶体） |
| 版本 | 2.1.1 |
| 框架 | Expo SDK 58 / React Native（新架构 Fabric 已启用）/ expo-router |
| JS 引擎 | Hermes 字节码（非明文 JS，`__DEV__=false` release 构建） |
| 编译器 | R8 混淆（Java/Kotlin 层类名已缩短为 `defpackage.*`） |
| 业务层 | Metro 打包 1179 个模块，全部在 `assets/index.android.bundle` |
| 权限 | INTERNET、存储读写、生物识别（USE_BIOMETRIC）、VIBRATE、SYSTEM_ALERT_WINDOW |
| AI 提供商 | OpenAI / DeepSeek / Moonshot / OpenRouter / Ollama(本地) |
| 其他 | expo-secure-store 凭据存储、expo-webview、无第三方遥测 SDK |

## 目录结构

```
yjCode/
├── README.md                  # 本文件（画像 + 使用指南）
├── docs/
│   ├── TEST-CASES.html        # 全量用例（87 条，67 自动化 / 20 手工）
│   └── TEST-CASES-SMOKE.html  # 冒烟报告（S1–S9）
├── patch/                     # APK 定制打包链
│   ├── README.md              # Hermes 字节码级补丁说明
│   ├── AttachmentButton.java  # 附件按钮 dex 源类
│   ├── build_attachment_apk.py# dex 补丁 + 重打包 + 签名 + 校验
│   ├── build_yjcode_apk.py    # 重命名 ai.yjcode.app + 换图标 + 签名
│   ├── make_icon.py           # 棱面晶体图标生成（5 密度 × 2 版本）
│   ├── patch_v2.py / patch_final.py / fix_sha1.py
├── proxy/                     # 本地 OpenAI 兼容网关
│   ├── gateway.py             # 服务端 + Responses 翻译 + 重试 + 模型实测
│   ├── selftest.py            # 离线回归（36 项）
│   ├── config.yaml            # 配置样例（无密钥）
│   └── mock_mcp_server.py     # MCP 联调用假服务端
└── tools/                     # hermes 字节码检索/过滤脚本
```

## 已知边界

原 App 是 Expo/Hermes 应用，**机器上没有 React Native 源码**：

- `js/hermes-decompiled.js` 不是 JS 源码，是字节码 dump（`for(;;) switch(ip)` 寄存器风格，`node --check` 直接报错），无法重新编译；Hermes 也没有汇编器。
- 宿主 `getJSBundleFile()` 返回 null，只从 APK assets 加载 bundle，无法 Metro 热加载。
- 因此原生界面功能（新增弹窗、按钮、交互逻辑）**无法通过改包实现**，能做的是字节码等长编辑和字符串表改写。
- RN 界面需求需要拿到 Expo 工程源码后才能开发。

## Releases（成品包下载）

| 资产 | 说明 | SHA256 |
| --- | --- | --- |
| `WorkBuddy-v2.1.1.apk` | 设备原包（89.4MB，未修改，可直接安装） | `8e23cf20f423b8e847332f9051eabb8d62173a73022da7f033d06786ab420793` |
| `WorkBuddy-v2.1.1-parsed-source.zip` | 本目录解析源码打包（12.9MB） | `c1ac91f375ea96af8db6579a8ffe9dcfd12d57be1476bfb2b79428d3a2372435` |
| `workbuddy-v2.1.1-custom.apk` | 定制版：移除预设供应商模板 | `fbc6f494f3e4ae393b3d687aa4ee5e01d276026b8dfc6df0c338db1998a8a256` |

下载入口：仓库右侧 **Releases** 面板，或 `gh release download v2.1.1`。

## 定制补丁

`patch/` 目录包含 Hermes 字节码级补丁与打包脚本，详见 [patch/README.md](patch/README.md)。

已实现（真机验证通过）：

1. **移除「添加供应商」页的 5 个预设模板**（OpenAI / DeepSeek / Moonshot / OpenRouter / Ollama），只保留「自定义」，并清除表单的 DeepSeek 预填默认值。原理：把 5 个预设的 `DefineOwnInDenseArray` 索引字节（`0..4`）全部改为 `5`，使其写入同一槽位并被 custom 覆盖；槽位 `0..4` 保持稀疏空洞，`Array.prototype.map` 按规范跳过。仅改 5 字节，必须同步重算 bundle 尾部 20 字节 SHA1，否则 Hermes 加载断言失败。
2. **附件按钮 + 网关模式**：在对话页加「添加附件」按钮，附件经 `proxy/` 网关上传后按 `真实模型ID@demo` 约定追加到会话，由 dex 侧完成，业务逻辑不动。
3. **yjCode 重塑**：包名改 `ai.yjcode.app`、应用名改 `yjCode`、深链 scheme 改 `yjcode`、图标换成棱面晶体（5 个密度 × 圆形/方形共 10 个文件）。脚本直接改二进制清单的字符串池，不动 `resources.arsc`。

### 打包

```bash
BASE=/path/to/WorkBuddy-v2.1.1-custom.apk      # 见 Releases
SDK=/path/to/android-sdk

# dex 补丁包（附件按钮 + 上下文 1M）
python patch/build_attachment_apk.py --base "$BASE" --sdk "$SDK" \
    --apktool /path/to/apktool.jar --output attachment.apk

# 图标 + 重命名包
python patch/make_icon.py yjcode-icon
python patch/build_yjcode_apk.py --base attachment.apk --icons yjcode-icon \
    --sdk "$SDK" --output yjCode.apk
```

两个脚本都会校验签名（v2/v3）、确认 16 KiB 对齐、并逐字节比对未预期变化的条目，失败即报错不产出。

## 本地代理（不改 APK）

`proxy/` 提供 OpenAI 兼容网关。原 App 不新增附件按钮：先通过网关上传，再用同一会话 ID 对话。

1. Windows 安装依赖：`python -m pip install fastapi aiohttp uvicorn PyYAML python-multipart httpx "mcp>=1.28,<2"`。
2. 设置环境变量 `GATEWAY_API_KEY`（独立随机密钥，至少 16 个 ASCII 字符）、`UPSTREAM_BASE_URL`（上游 API 基础地址）和 `UPSTREAM_API_KEY`（上游需要鉴权时）。按需编辑 [`proxy/config.yaml`](proxy/config.yaml)；不要把密钥写入仓库。
3. 从仓库根执行 `python .\proxy\gateway.py`。本机客户端填 `http://127.0.0.1:8787/v1`，API Key 填网关密钥。手机访问时配置电脑的具体局域网 IP 和手机信任的 TLS 证书，再将 App 的 Base URL 填为对应的 HTTPS 地址，末尾加 `/v1`。
4. 先上传文本或图片（5 MiB/文件，最多 8 个/会话），再在 App 选择或手动添加 `真实模型ID@demo` 并发消息。用不带 `@demo` 的模型 ID 发消息不会附带这些文件。已附加的内容会发送至配置的上游。

```powershell
curl.exe -H "Authorization: Bearer $env:GATEWAY_API_KEY" -F "sid=demo" -F "file=@notes.txt" http://127.0.0.1:8787/upload
```

网关从上游 `/models` 读取视觉和上下文元数据；供应商未声明时在 `config.yaml` 补填。仅向支持视觉的模型发送图片。按模型窗口估算预算，先缩减附件文本，不丢弃对话历史，也不强制设为 1M。

### 模型策展（拉取 / 重新拉取 / 多选 / 本地云端对比）

原 App 的「供应商」页只会把 `GET /v1/models` 的结果铺成复选框。既然列表本来就经网关，拉取与勾选就能在网关侧完成——App 侧无需改动：

```
GET  /admin               # 管理页（只含外壳，密钥在页面里输入，不落盘）
GET  /admin/models        # cloud / curated / selected / stale / unselected
POST /admin/models/pull   # 重新拉取：强制刷新上游目录，不改动选择
POST /admin/models/apply  # {"selected":[...]} 存储选择；{"all":true} 恢复全部
```

`GET /v1/models` 只返回所选模型，对话请求所选之外的模型一律 404。三处 diff 的语义：

| 字段 | 含义 |
| --- | --- |
| `cloud` | 上游当前全部模型 |
| `selected` | 网关实际提供的集合（未策展时等于 `cloud`） |
| `stale` | 已勾选但上游已下线——可勾掉，`apply` 允许写入这类 ID |
| `unselected` | 上游新增、你还没勾的模型 |

选择存在 `proxy/models-curated.json`（已加入 `.gitignore`），重启后仍生效。密钥一律走 `Authorization: Bearer`，`/admin` 之外的接口未带密钥均 401。

```powershell
curl.exe -H "Authorization: Bearer $env:GATEWAY_API_KEY" http://127.0.0.1:8787/admin/models
```

### Responses 接口适配

有些站点已停用 `/v1/chat/completions`，只保留 `/v1/responses`。原 App 只会打 chat 接口，直连必然失败。把 `upstream.api_style` 设为 `responses` 后，网关负责双向翻译：请求转成 `input`，非流式响应与流式事件再转回 chat 格式，App 无感知。

部分站点还按客户端标识放行。这类站点把 `upstream.user_agent` 设成它名单内的客户端标识（例如 `WorkBuddy/2.1.1`）。只对自己有权使用的账号这样配置。该标识只用于对话接口，不发往 `/models`：有的站点在目录请求上遇到它会直接挂起。

### 模型实测与对话重试

`proxy/config.yaml` 的 `probe` 段控制模型实测：`GET /v1/models` 只返回实测可用的模型，失败的在 `ttl_seconds` 内自动从列表移除。`POST /v1/models/probe` 立即重测全部模型，返回 `removed` 列表。实测会给每个模型发一条 `max_tokens=1` 的最小请求，会消耗少量额度；不想承担就设 `probe.enabled: false`。

`retry` 段控制对话重试：默认含首次共 3 次，间隔 10 秒。只重试连接失败、超时和 HTTP 408/425/429/5xx，且只在上游还没吐出任何内容时重试，不会把半截回答再追加一遍。400/401/403/404 属于配置问题，不重试。

手机接入可免局域网暴露：

```powershell
adb reverse tcp:8787 tcp:8787
```

之后手机的供应商 Base URL 填 `http://127.0.0.1:8787/v1`，网关保持 `host: 127.0.0.1`。该地址已在 APK 的明文 HTTP 例外名单里。

重试按钮属于对话页 UI，原 App 的界面逻辑在 Hermes 字节码里，没有可重汇编的构建链，无法添加。三次都失败后由 App 显示自己的错误提示，再点一次发送即可。重试在网关侧消化掉大部分瞬时故障，所以这个按钮通常不必用到。

MCP 支持 stdio 和回环地址的 Streamable HTTP。配置服务后，带网关密钥请求 `GET /mcp/tools` 可检查连接、列出工具。网关不执行模型返回的工具调用。

离线回归：`python -B .\proxy\selftest.py`（41 项）。附件默认保存在 `proxy/uploads/attachments.sqlite3`，模型策展状态在 `proxy/models-curated.json`，都不要提交到仓库。

## 说明

- 字节码工具链：`hermes-dec 0.1.8`（反编译 + 反汇编），Hermes bytecode v99
- v99 无可用的重汇编工具（`hbctool` 不支持 v99），所有补丁均为**等长字节编辑**
- `index.android.bundle` 三段：magic `c6 1f bc 03 c1 03 19 1f` + 头部 + 字节码 + 末尾 20 字节 SHA1
- `patch/index.android.bundle.orig`（2,188,888 字节）已从仓库移除；需要时从 Releases 的 parsed-source 包或 git 历史取回
- 密钥一律走环境变量，仓库内无 `sk-` 字样；`proxy/uploads/`、`proxy/live-uploads/`、`.workbuddy/` 在 `.gitignore` 内
