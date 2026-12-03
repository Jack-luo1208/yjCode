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
| ABI | arm64-v8a / armeabi-v7a / x86 / x86_64（96 个 .so，未入库） |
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
│   ├── original/ unknown/     # 签名块与未知文件
│   └── （smali/ 与 lib/ 未入库：jadx 已覆盖 smali 内容；.so 为第三方编译产物）
├── jadx-sources/              # JADX 反编译 Java/Kotlin 源码（5146 文件）
│   ├── ai/workbuddy/mobile/   # 应用壳（MainActivity / MainApplication / R）
│   ├── com/facebook/react/    # RN 框架层
│   ├── expo/modules/          # Expo 模块（securestore/webview/filesystem/...）
│   ├── com/swmansion/         # reanimated/screens 库
│   └── defpackage/            # R8 混淆后的宿主/框架类
└── js/                        # Hermes 字节码三件套（业务逻辑核心）
    ├── index.android.bundle   # 原始 Hermes 字节码（2.1MB，未修改）
    ├── hermes-decompiled.js   # hermes-dec 伪 JS（14MB，寄存器风格，可全文检索）
    └── hermes-disasm.hasm     # hermes-dec 汇编（26MB，精确指令级）
```

## Releases（成品包下载）

| 资产 | 说明 | SHA256 |
| --- | --- | --- |
| `WorkBuddy-v2.1.1.apk` | 设备原包（89.4MB，未修改，可直接安装） | `8e23cf20f423b8e847332f9051eabb8d62173a73022da7f033d06786ab420793` |
| `WorkBuddy-v2.1.1-parsed-source.zip` | 本目录解析源码打包（12.9MB） | `c1ac91f375ea96af8db6579a8ffe9dcfd12d57be1476bfb2b79428d3a2372435` |

下载入口：仓库右侧 **Releases** 面板，或 `gh release download v2.1.1`。
校验：`sha256sum -c SHA256SUMS.txt`（随 Release 附带）。

## 复现指南（可从 APK 一键重建）

```bash
# 0. 拉取 APK（设备需已安装 WorkBuddy）
adb shell pm path ai.workbuddy.mobile
adb pull <上一步返回的 base.apk 路径> workbuddy-base.apk

# 1. 加固指纹
apkid scan workbuddy-base.apk     # 结论：无壳，R8 + Hermes

# 2. Java 层
jadx -d jadx-sources --deobf-min 3 --no-debug-info -j 8 workbuddy-base.apk

# 3. 资源层
apktool d -f -o apktool-out workbuddy-base.apk

# 4. JS 层
unzip -o workbuddy-base.apk assets/index.android.bundle
pip install hermes-dec
hbc-decompiler assets/index.android.bundle hermes-decompiled.js
hbc-disassembler assets/index.android.bundle hermes-disasm.hasm
```

## 关键检索入口（hermes-decompiled.js）

- AI 提供商配置：`grep "'id': 'deepseek'" js/hermes-decompiled.js`
- 存储键名：`grep -E "secure|store" js/hermes-decompiled.js`
- 路由表（expo-router）：`grep -E "segments|pathname" js/hermes-decompiled.js`
- 汇编级定位：`grep -n "<函数名或字符串>" js/hermes-disasm.hasm`

## 回滚 / 恢复旧仓库

```bash
git clone F:/proiect/yjCode-wrong-source-backup.bundle restored-yjcode
# 或在现有仓库：
git fetch F:/proiect/yjCode-wrong-source-backup.bundle 'refs/heads/*:refs/backup/*'
```

被清除的引用清单：`main`@6d57753、`feature/ad-roas-row`、`feature/ai-egress-closure`、`feature/competitor-entry-import`、`perf/reduce-app-size`、`refactor/full-design-v1`@1b3a023、tags v0.1.0 ~ v1.0.0-ed9caed（9 个）。
