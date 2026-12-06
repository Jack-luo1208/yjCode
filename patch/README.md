# WorkBuddy v2.1.1 定制补丁

## 目标
移除「添加供应商」页面的预设供应商模板（OpenAI / DeepSeek / Moonshot / OpenRouter / Ollama），只保留「自定义」，并清除表单的 DeepSeek 预填默认值。

## 状态
**已在真机（HONOR PPG-AN00 / Android 17）验证通过。**

- 模板区只显示「自定义」一个按钮，且默认选中
- 表单显示名称为空、Base URL 为空，仅显示占位符
- 无崩溃，可正常点击「自定义」

## 产物
| 文件 | 说明 |
| :--- | :--- |
| `index.android.bundle.orig` | 原始 Hermes 字节码（未改动，2,188,888 字节）。**已从仓库移除**，见下方「补丁原料」 |
| `patch_final.py` | 完整补丁（模板数组 + 表单默认值） |
| `fix_sha1.py` | 重算 Hermes bundle 尾部 SHA1 校验和 |

## 关键约束：Hermes SHA1 校验

`assets/index.android.bundle` 末尾 20 字节是整文件的 SHA1。任何字节修改后**必须重算**，否则 Hermes 加载时断言失败、应用启动即崩：

```python
import hashlib
d = bytearray(open(path,'rb').read())
d[-20:] = hashlib.sha1(bytes(d[:-20])).digest()
open(path,'wb').write(d)
```

## 补丁 1：模板数组只保留 custom

模板表构建在 `Function #1174`（文件偏移 `0x000cc0fa`）：

```
0x138  NewArray R1, 6                       ; 6 槽数组
0x13c  LoadConstUndefined R3
0x13e  NewObjectWithBuffer R3 (openai)
0x142  DefineOwnInDenseArray R1, R3, 0
...    (deepseek 1 / moonshot 2 / openrouter 3 / ollama 4)
0x16e  NewObjectWithBuffer R3 (custom)
0x174  DefineOwnInDenseArray R1, R3, 5
0x178  StoreToEnvironment R2, 15, R1
0x17c  Ret R0
```

改动：

1. `NewArray` 长度 `6 → 1`（`0x13a` 字节）
2. 前 5 条的 `DefineOwnInDenseArray`（opcode **90**）改为 `LoadFromEnvironment`（opcode **59**），目标寄存器改 **R17**（原为 R1），这样既不写数组也不破坏 R1/R3
3. custom 的 dense index `5 → 0`

结果：数组只有索引 0 一个元素，内容为 custom 对象。

### 失败过的方案（勿重试）

| 方案 | 结果 |
| :--- | :--- |
| 保持长度 6，把 5 个索引都改成 5 | 启动正常，但表单显示 DeepSeek（重复写索引 5 时 fast-array 不覆盖语义不稳定） |
| 长度 1，6 次写全部落到索引 0 | **崩溃**：`TypeError: Cannot read property 'id' of undefined` |
| 长度 6，前 5 条写入索引 5（保留空洞） | **崩溃**：同上。Hermes 的 `Array.prototype.map` 对空洞会传入 `undefined`，回调 `r2.id` 直接抛错 |

**核心教训**：Hermes 的 `map` 不跳过稀疏数组空洞；`DefineOwnInDenseArray` 越界写会把数组转密集并填充 `undefined`。必须让数组**恰好只含需要的那一个元素**。

## 补丁 2：清除 DeepSeek 预填默认值

`Function #7551 "ProvidersScreen"`（文件偏移 `0x00169a9b`）的三个 `useState` 初值硬编码了 DeepSeek：

| 偏移 | 指令 | 原 string_id | 原值 | 改为 | 新值 |
| :--- | :--- | ---: | :--- | ---: | :--- |
| `0x7e` | `LoadConstString R6` | 1319 | `'deepseek'` | 318 | `'custom'` |
| `0xd4` | `LoadConstString R6` | 1258 | `'DeepSeek'` | 6449 | `''` |
| `0x12a` | `LoadConstString R6` | 1873 | `'https://api.deepseek.com/v1'` | 6449 | `''` |

`LoadConstString` = opcode **144**，编码 `[Reg8, UInt16]`，string_id 位于 `offset+2`（小端）。

## 补丁 3：上下文上限 128k -> 1M

全 app 只有**一处**上下文上限常量，硬编码在 chat 存储模块：

```
Function #1124 @ 0x000c9515，偏移 +0xc8
0x000c95dd: 8c 00 00 f4 01 00   LoadConstInt R0, Imm32 128000
```

`LoadConstInt` = opcode **140**，编码 `[Reg8, Imm32]`，6 字节。
把 Imm32 改成 `1000000`（`40 24 0f 00`）即等长替换：

| 值 | 字节（小端） | 界面显示 |
| :--- | :--- | :--- |
| 128000（原） | `00 f4 01 00` | `888 / 128k tokens` |
| 1000000（新） | `40 24 0f 00` | `888 / 1M tokens` |

已验证：安装后对话页显示 **`888 / 1M tokens`**。

### 为什么不能"按模型自动拉满"

供应商配置里 `models` 只是字符串数组，**没有任何模型元数据**：

```json
"models": ["grok-4.5", "nemotron-3.5-super-vl", "..."]
```

`models.contextWindow`（'上下文 {count}'）、`models.cap.vision` 等 i18n 键
在字节码里 **0 处引用**，是预留死文案，不存在按模型区分上下文的代码路径。
所以只能设一个全局上限。1M 覆盖现有全部可用模型绰绰有余。

## 补丁 4：附件 / MCP / 视觉（未实施）

这三项在字节码层面做不了，硬证据：

| 能力 | 证据 |
| :--- | :--- |
| 对话附件 | `chat.attachments`、`chat.attach*` 0 处引用；无 `ImagePicker` / `DocumentPicker` / `expo-document-picker` 调用 |
| MCP | `tools.*` 全部 i18n 0 处引用；**不存在 `ToolsScreen` 组件**，`/tools` 路由为空 |
| 视觉 | `models.cap.vision`、`chat.visionWarn*` 0 处引用；全 bundle 无 `image_url` / `base64` 多模态消息构造 |
| 按模型上下文 | `models.contextWindow` 0 处引用；模型无元数据 |

这些不是"开关没打开"，是**代码根本不存在**。
从零加一个页面/一个 picker/一条多模态请求链路，需要插入大量新指令——
Hermes v99 无重汇编器，只能等长编辑，无法新增指令序列。

需要从 React 源码重新构建才能实现。

## 补丁 5：弹窗化（未实施）

`/providers` 由 expo-router 文件路由从 `./providers.tsx` 自动生成，字节码中不存在可补丁的路由 options：

| 候选路径 | 结论 |
| :--- | :--- |
| 路由 options 加 `presentation:'modal'` | `screenOptions` 是序列化缓冲，键固定为 `headerShown` / `contentStyle` / `animation`，无法新增键 |
| 模块 1172 导出 `options` | 只导出 `default`（ProvidersScreen），无 options |
| 应用 `Screen` 组件（模块 1158）换 `SafeAreaView`→`Modal` | 全站共用容器，改了会让首页/对话/设置全部变成模态 |
| 模块 1172 取 RN `Modal` | 依赖表不含 RN 主模块 300 的直接导出；Modal 在模块 1155（ProvidersScreen 未依赖） |
| 首页按钮改内联表单 | 需新增组件树，等长补丁无法插入指令 |

**结论**：Hermes 字节码等长补丁无法实现真正的 Modal 弹窗，需要从源码重新构建。

## 复现步骤

```bash
cp index.android.bundle.orig index.android.bundle   # 原料见下
python patch_final.py          # 补丁 1 + 2
python fix_sha1.py             # 重算 SHA1（必需）
cp index.android.bundle <apktool-out>/assets/index.android.bundle
cd <apktool-out> && apktool b -o patched.apk .
zipalign -p -f 4 patched.apk aligned.apk
apksigner sign --ks workbuddy.keystore --ks-key-alias workbuddy --out final.apk aligned.apk
```

## 字节码工具链

- Hermes bytecode **v99**
- `hermes-dec 0.1.8`（反编译 + 反汇编）
- v99 无可用的重汇编工具（`hbctool` 不支持 v99），所有补丁均为**等长字节编辑**
- 操作码表：`hermes_dec/parsers/hbc_opcodes/hbc99.py`

## 补丁原料（不在仓库内）

`index.android.bundle.orig` 与三段中间产物体积大且可从发布包重建，已不入库。取回方式：

1. Releases 下载 `WorkBuddy-v2.1.1-parsed-source.zip`，解包后取 `patch/index.android.bundle.orig`；
2. 或从 git 历史取回：`git checkout 50ddbc9 -- patch/index.android.bundle.orig`；
3. 或从原包提取：`unzip -p WorkBuddy-v2.1.1.apk assets/index.android.bundle > index.android.bundle.orig`。

补丁脚本本身仍在 `patch/` 内，拿到原料即可复现。
