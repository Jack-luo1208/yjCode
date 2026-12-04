# 真机联调报告 — WorkBuddy v2.1.1 定制版

## 环境

| 项 | 值 |
| :--- | :--- |
| 设备 | HONOR PPG-AN00（`AVAY025429000719`） |
| 系统 | Android 17 |
| 屏幕 | 1264×2800，560 dpi |
| 安装包 | `workbuddy-v2.1.1-custom.apk`（89.8 MB，本地自签 `CN=WorkBuddy Patch`） |
| 供应商 | `https://x666.me/v1`，OpenAI 兼容协议 |
| 分组 | `level3 (distributor)` |

## 步骤与结果

| # | 步骤 | 结果 |
| :--- | :--- | :--- |
| 1 | 卸载官方版、安装定制版 | 成功 |
| 2 | 冷启动应用 | 正常，无崩溃 |
| 3 | 首页 → 「添加供应商」 | 进入供应商页 |
| 4 | 检查模板区 | **只有「自定义」一个按钮，默认选中**；5 个预设全部消失 |
| 5 | 检查表单初值 | 显示名称、Base URL 均为空，仅占位符 |
| 6 | 填写 `X666` / `https://x666.me/v1` / API Key | 三项正常写入 |
| 7 | 点「测试并获取模型」 | **连接成功，发现 52 个模型（HTTP 200）** |
| 8 | 点「保存供应商」 | 「供应商已保存（密钥已加密存放）」 |
| 9 | 返回首页 | 显示 **1 个供应商 / 52 个模型**，当前模型自动选中 |
| 10 | 进入对话、发消息 | 见下方模型差异 |

## 模型可用性实测（关键发现）

该密钥所属分组对**流式与非流式**的支持并不一致。应用对话走的是 SSE 流式请求，因此非流式可用**不代表**应用里能跑通。

| 模型 | 非流式 | 流式（应用实际使用） | 结论 |
| :--- | :--- | :--- | :--- |
| `s2.1-pro-free` | HTTP 400 | HTTP 400 | 不可用 |
| `grok-4.5` | **HTTP 200** | **HTTP 503** | 应用内表现为「正在生成…」长时间卡住 |
| `grok-4.7-build-fast` | HTTP 503 | **HTTP 200** | 仅流式可用 |
| `nemotron-3.5-super-vl` | **HTTP 200** | **HTTP 200** | **两种方式均可用，推荐** |
| `nemotron-3.5-lightning-30b-a3b` | 响应体无 `choices` | — | 不可用 |
| `step-5-preview` | 响应体无 `choices` | — | 不可用 |
| `inkling-2-small` | HTTP 404 | — | 不存在 |
| `decision-model-preview` | `invalid_request` | — | 参数不兼容 |
| `gpt-4o` / `gpt-4o-mini` / `gpt-3.5-turbo` / `claude-3-5-sonnet-20241022` | `model_not_found`（`No available channel … under group level3`） | — | 该分组无渠道 |

### 最终验收

选中 `nemotron-3.5-super-vl` 后：

- 发送 `Reply with exactly: STREAM_OK`
- 助手流式返回 **`STREAM_OK`**
- 思考过程可折叠展开（reasoning 字段正常解析）
- Token 统计：单条回复约 41 tokens，上下文累计 888 / 128k
- 无崩溃、无 `JavascriptException`

**端到端链路全部打通。**

## 排障要点

### 1. 应用报 `供应商返回 HTTP 400`

先脱离应用直接打端点确认：

```bash
curl -s -X POST https://x666.me/v1/chat/completions \
  -H "Authorization: Bearer $KEY" -H 'Content-Type: application/json' \
  -d '{"model":"MODEL","messages":[{"role":"user","content":"hi"}],"max_tokens":16}'
```

拿到真实错误体，再判断是模型不存在、分组无渠道，还是参数不兼容。

### 2. 界面卡在「正在生成…」不结束

这是**流式端点 503** 的典型表现：应用已建立请求、UI 进入生成态，但上游拒绝流式，回调永远等不到结束帧。

逐个模型分别测流式与非流式即可定位：

```python
for stream in (False, True):
    body = json.dumps({"model": M, "messages": [...], "max_tokens": 16, "stream": stream}).encode()
```

### 3. adb 点击无效 / 点完跳回桌面

荣耀机型上 `input tap` 偶发被安全策略拦截。改用 uiautomator 取真实 bounds 后再点，坐标必须来自 `uiautomator dump`，不能按截图目视估算（截图会被缩放）。

```bash
adb shell uiautomator dump /sdcard/ui.xml
adb pull /sdcard/ui.xml
# 读 <node clickable="true" bounds="[x1,y1][x2,y2]">，取中心点
adb shell input tap $(( (x1+x2)/2 )) $(( (y1+y2)/2 ))
```

## 结论

定制补丁在真实网络、真实供应商、真实流式对话下工作正常：

- 预设模板移除生效，只剩「自定义」
- DeepSeek 预填默认值已清空
- 供应商保存、密钥加密存储、模型清单拉取、流式对话全部通过