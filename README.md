# WorkBuddy (Android) — 解析源码仓库

> 本仓库为 `ai.workbuddy.mobile` v2.1.1 的静态解析产物。原始 APK 由授权测试设备（华为 PPG-AN00）拉取。
> 上一版错误源码（Tauri/crosserp 项目）已全部清除，完整备份见 `F:/proiect/yjCode-wrong-source-backup.bundle`（git bundle，含清除前全部分支与标签，`git clone` 该文件即可回滚）。

## 应用画像

| 项 | 值 |
| --- | --- |
| 应用名 | WorkBuddy |
| 包名 | `ai.workbuddy.mobile` |
| 版本 | 2.1.1 (versionCode 见 `apktool/apktool.yml`) |
| 框架 | Expo SDK 58 / React Native（新架构 Fabric 已启用）/ expo-router |
| JS 引擎 | Hermes 字节码（非明文 JS，`__DEV__=false` release 构建） |
| 编译器 | R8 混淆（Java/Kotlin 层类名已缩短为 `defpackage.*`） |
| ABI | arm64-v8a / armeabi-v7a / x86 / x86_64（16 个 `.so`，未入库） |
| 业务层 | Metro 打包 1179 个模块，全部在 `assets/index.android.bundle` |
| 权限 | INTERNET、存储读写、生物识别（USE_BIOMETRIC）、VIBRATE、SYSTEM_ALERT_WINDOW |
| AI 提供商 | OpenAI / DeepSeek / Moonshot / OpenRouter / Ollama(本地) |
| 其他 | expo-secure-store 凭据存储、expo-webview、无第三方遥测 SDK |

## 目录结构

```
workbuddy-v2.1.1/
├── README.md                  # 本文件（分析画像 + 复现指南）
├── analysis/
│   └── hermes-dec.err.log     # 反编译告警日志（登记 10 处 jadx 容错）
├── apktool/                   # Apktool 解包产物（资源层）
│   ├── AndroidManifest.xml    # 明文清单（组件/权限/深链 scheme=workbuddy）
│   ├── apktool.yml            # 解包元数据、doNotCompress 清单
│   ├── res/                   # 全量资源（布局/字符串/图标/xml）
│   ├── assets/                # app.config（Expo 配置）、baseline.prof
│   └── original/ unknown/     # 签名块与未知文件
├── jadx-sources/              # JADX 反编译 Java/Kotlin 源码（146 文件）
│   ├── ai/workbuddy/mobile/   # 应用壳（MainActivity / MainApplication / R）
│   ├── com/facebook/react/    # RN 框架层
│   ├── expo/modules/          # Expo 模块（securestore/webview/filesystem/...）
│   ├── com/swmansion/         # reanimated/screens 库
│   └── defpackage/            # R8 混淆后的宿主/框架类
├── js/                        # Hermes 字节码三件套（业务逻辑核心）
│   ├── index.android.bundle   # 原始 Hermes 字节码（2.1MB，未修改）
│   ├── hermes-decompiled.js   # hermes-dec 伪 JS（74MB，寄存器风格，可全文检索）
│   └── hermes-disasm.hasm     # hermes-dec 汇编（26MB，精确指令级）
└── patch/                     # 定制补丁（见 patch/README.md）
    ├── README.md              # 字节级分析与复现步骤
    ├── patch_a.py             # 移除预设供应商模板
    ├── fix_sha1.py            # 重算 Hermes bundle SHA1 校验和
    └── index.android.bundle.orig
```

## Releases（成品包下载）

| 资产 | 说明 | SHA256 |
| --- | --- | --- |
| `WorkBuddy-v2.1.1.apk` | 设备原包（89.4MB，未修改，可直接安装） | `8e23cf20f423b8e847332f9051eabb8d62173a73022da7f033d06786ab420793` |
| `WorkBuddy-v2.1.1-parsed-source.zip` | 本目录解析源码打包（12.9MB） | `c1ac91f375ea96af8db6579a8ffe9dcfd12d57be1476bfb2b79428d3a2372435` |
| `workbuddy-v2.1.1-custom.apk` | 定制版：移除预设供应商模板 | `fbc6f494f3e4ae393b3d687aa4ee5e01d276026b8dfc6df0c338db1998a8a256` |

下载入口：仓库右侧 **Releases** 面板，或 `gh release download v2.1.1`。

## 定制补丁

`patch/` 目录包含 Hermes 字节码级补丁，详见 [patch/README.md](patch/README.md)。

已实现（真机验证通过）：**移除「添加供应商」页的 5 个预设模板（OpenAI / DeepSeek / Moonshot / OpenRouter / Ollama），只保留「自定义」，并清除表单的 DeepSeek 预填默认值**。

核心原理：把 5 个预设的 `DefineOwnInDenseArray` 索引字节（`0..4`）全部改为 `5`，使其写入同一槽位并被 custom 覆盖；槽位 `0..4` 保持稀疏空洞，`Array.prototype.map` 按规范跳过，模板网格只渲染自定义项。

- 改动字节数：5
- 文件长度不变、指令长度不变、渲染代码未触碰
- 必须同步重算 bundle 尾部 20 字节 SHA1，否则 Hermes 加载断言失败

## 复现指南（可从 APK 一键重建）

```bash
# 解包
apktool d WorkBuddy-v2.1.1.apk -o apktool-out

# 应用补丁
cp patch/index.android.bundle.orig index.android.bundle
python patch/patch_a.py        # 5 字节索引重定向
python patch/fix_sha1.py       # 重算 SHA1（必需）
cp index.android.bundle apktool-out/assets/index.android.bundle

# 重打包 + 对齐 + 签名
cd apktool-out && apktool b -o patched.apk .
zipalign -p -f 4 patched.apk aligned.apk
apksigner sign --ks workbuddy.keystore --ks-key-alias workbuddy --out final.apk aligned.apk
```

## 说明

- 字节码工具链：`hermes-dec 0.1.8`（反编译 + 反汇编），Hermes bytecode v99
- v99 无可用的重汇编工具（`hbctool` 不支持 v99），所有补丁均为**等长字节编辑**
- `index.android.bundle` 三段：magic `c6 1f bc 03 c1 03 19 1f` + 头部 + 字节码 + 末尾 20 字节 SHA1
