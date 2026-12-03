# WorkBuddy v2.1.1 定制补丁

## 目标
1. 移除「添加供应商」页面的预设供应商模板（OpenAI / DeepSeek / Moonshot / OpenRouter / Ollama），只保留「自定义」。
2. 「添加供应商」以弹窗形式打开。

## 产物
| 文件 | 说明 |
| :--- | :--- |
| `index.android.bundle.orig` | 原始 Hermes 字节码（未改动，89.4MB APK 内提取） |
| `patch_a.py` | 补丁 A：模板数组索引重定向，仅保留自定义 |
| `fix_sha1.py` | 重算 Hermes bundle 尾部 SHA1 校验和 |

## 补丁 A 原理（已生效）

应用把供应商模板表构建在 Metro 模块 `1174` 的工厂函数内（`Function #1174`，文件偏移 `0x000cc0fa`，382 字节）。

字节码序列（`NewArray(6)` 后逐项写入）：

```
0x138  NewArray R1, 6                                  ; 建 6 槽数组
0x13c  LoadConstUndefined R3 / NewObjectWithBuffer R3  ; openai
0x142  DefineOwnInDenseArray R1, R3, index 0
0x146  ... deepseek                                    index 1
0x150  ... moonshot                                    index 2
0x15a  ... openrouter                                  index 3
0x164  ... ollama                                      index 4
0x16e  ... custom                                      index 5
0x178  StoreToEnvironment R2, slot 15, R1
0x17c  Ret R0
```

**补丁**：把前 5 项的 dense index 字节 `0,1,2,3,4` 全部改成 `5`。

效果：5 次写入都落在槽位 5，最后被 custom 覆盖；槽位 0–4 保持为稀疏数组空洞（hole）。
`Array.prototype.map` 按 ECMAScript 规范跳过空洞，因此模板网格只渲染「自定义」一键。

- 改动字节数：**5**
- 文件偏移：`0x0cc23f / 0x0cc249 / 0x0cc253 / 0x0cc25d / 0x0cc267`
- 长度不变、指令长度不变、后续 `StoreToEnvironment` 与 `Ret` 均未触碰
- 渲染代码（`_fun10011` 卡片、`_fun11022` onPress）完全未改

## 关键约束：Hermes SHA1 校验

`assets/index.android.bundle` 末尾 20 字节是整文件的 SHA1。

任何字节修改后**必须重算**，否则 Hermes 加载时 `hbc_file_parser` 断言失败、应用启动即崩：

```python
import hashlib
d = bytearray(open(path,'rb').read())
d[-20:] = hashlib.sha1(bytes(d[:-20])).digest()
open(path,'wb').write(d)
```

## 补丁 B：弹窗化（未实施）

`/providers` 由 expo-router 文件路由从 `./providers.tsx` 自动生成，字节码中**不存在可补丁的 options 字面量**：

| 候选路径 | 结论 |
| :--- | :--- |
| 路由 options 加 `presentation:'modal'` | `screenOptions` 是 `NewObjectWithBuffer` 序列化缓冲，键固定为 `headerShown` / `contentStyle` / `animation`，无法新增键 |
| 模块 1172 导出 `options` | 只导出 `default`（ProvidersScreen），无 options |
| 应用 `Screen` 组件（模块 1158）换 `SafeAreaView`→`Modal` | **全站共用**容器，改了会让首页/对话/设置全部变成模态 |
| 模块 1172 取 RN `Modal` | 依赖表 `[50,300,599,1119,1141,1161,1163,1159,1166,1156,1155,1157,1158,1121,227]` 不含 RN 主模块 300 的直接导出 |
| 首页 `home.addProvider` 改内联表单 | 需新增组件树，等长补丁无法插入指令 |

**结论**：Hermes 字节码等长补丁无法实现真正的 Modal 弹窗，需要**从源码重新构建**。

## 复现步骤

```bash
# 1. 还原原始 bundle
cp index.android.bundle.orig index.android.bundle

# 2. 打补丁 A
python patch_a.py

# 3. 重算 SHA1（关键）
python fix_sha1.py

# 4. 写回并重打包
cp index.android.bundle <apktool-out>/assets/index.android.bundle
cd <apktool-out> && apktool b -o patched.apk .

# 5. 对齐 + 签名
zipalign -p -f 4 patched.apk aligned.apk
apksigner sign --ks workbuddy.keystore --ks-key-alias workbuddy --out final.apk aligned.apk
```
