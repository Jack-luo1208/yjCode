# Hermes 字节码反编译产物

本目录是 `index.android.bundle`（Hermes bytecode v99）的**反编译结果**，不是原始源码。

## 结论：转译能做到什么程度

原工程（Expo / React Native 源码）不在这台机器上，从字节码出发拿到的是**反编译产物**：

| 能做到 | 做不到 |
|---|---|
| 11,320 个函数还原为可读 JavaScript | 还原变量原始命名（部分可从数据流推断） |
| 控制流结构恢复（if/while/try/catch/switch） | 还原 JSX 结构、TS 类型、注释、格式化 |
| 115 个 Metro 模块的依赖关系、导出名 | 重新编译回字节码——Hermes 无汇编器 |
| 完整字符串表 12,647 条（含 481 条中文 UI 文案） | 保证逐字节等价，无法验证回环 |

`patch/change_bundle_text.py` 证明了另一条路的可行性：不重排字符串表，只把表项 offset 指向前一个后缀相同的存储，
即可把一个按钮文案从「测试并获取模型」改成「拉取模型」。但那是**改字节码**，不是改源码。

## 数据规模

| 项 | 数量 |
|---|---|
| 函数总数 | 11,335（字节码声明） |
| 成功反编译 | 11,320 (99.87%) |
| 语法可解析 | 11,315 / 11,320 (**99.96%**) |
| 其中经规范化修复 | 451 个 |
| 无法解析 | 5 个（见下） |
| 总体积 | 7.5 MB |
| 字符串表 | 12,647 条，481 条含中文 |
| UI 文案词典 | zh-CN 551 键 / en-US 551 键 |

## 目录布局

```
decompiled/
├── INDEX.json              # 函数 id → 路径、状态、是否可解析
├── strings.json            # 完整字符串表 dump
├── dictionaries/
│   ├── zh-CN.json          # 551 条中文 UI 文案
│   └── en-US.json          # 551 条英文 UI 文案
└── fNNNNN-MMMMM/           # 每个函数一个文件，500 个一档
```

## 复现方式

```bash
TOOLS=F:/proiect/yjCode/tools/hermes-decomp/bin/hermes-decomp.exe
BUNDLE=js-tmp/bundle.bin     # git cat-file -p 50ddbc9:workbuddy-v2.1.1/js/index.android.bundle

$TOOLS info $BUNDLE                      # 函数数、字符串数、版本
$TOOLS decompile $BUNDLE --function 0    # 单函数预览

python -B patch/decompile_all.py $TOOLS $BUNDLE \
        --out js-tmp/out/functions --count 11335 --jobs 12
python -B patch/normalize_decompiled.py js-tmp/out/functions --target js-tmp/out/functions_fixed
python -B patch/assemble_decompiled.py js-tmp/out/functions js-tmp/out/functions_fixed \
        --target decompiled --strings js-tmp/strings.json
```

## 已知限制

1. **全包 `decompile` / `extract` / `modules` 三个命令均会 panic**（`BTreeMap range start > end`），
   单线程也一样，是 v0.2.4 对这个 bundle 的确定性缺陷。因此本目录由**逐函数**调用拼成，
   无法获得跨函数的闭包变量命名（`--resolve-closures` / `--deep` 只在全包路径上生效）。
2. **15 个函数反编译即 panic**，与全包同一个缺陷，未产出。
3. **5 个函数花括号不平衡**：反编译输出丢了 `}`，导致 `try` 块一直匹配到文件末尾的 `catch`，
   内层 handler 全部被跳过。这不是可安全自动修复的缺陷，保留原样并在此登记：
   `f10477 f10761 f10920 f10933 f10963`。
4. `hermes-decomp` 的写入工具不重编译 JS（其 USAGE.md 原文：*they do not recompile decompiled JavaScript*），
   HBC 97+ 只支持等长字符串修补。

## 规范化修复了什么

`patch/normalize_decompiled.py` 修掉 6 类反编译器输出缺陷，全部是机械性问题：

| 规则 | 命中文件数 | 缺陷 |
|---|---|---|
| accessor-name | 207 | `function get x()` —— `get` 被当作函数名 |
| stripped-builtin | 126 | `x = /* builtin58 */;` 退化成 `x = ;` |
| placeholder | 126 | 未解析的占位名把前导 `?` 漏进输出：`?anon_0_` |
| super | 99 | 模块作用域发出 `super.x()`，而 `super` 只在方法内合法 |
| reserved-name | 10 | `function default()` / `function name()` 保留字作函数名 |
| orphan-try | 18 | `try {}` 丢了 handler |

修复后逐个用 `vm.Script` 重新解析验证，不是改完就假定成功。

## 与原需求的关系

缺陷报告 `docs/DEFECT-REPORT.html` 里「42 条死键」的判断，在反编译产物中得到了更完整的解释：
**`models.pull`（拉取模型列表）、`models.pulling`、`models.selectedCount`、`models.saveBatch`、
`models.cap.*`、`models.testAll`、`models.chainAdd` 等 52 条 `models.*` 文案全部存在于字典中**，
但 `decompile` 全包路径崩溃之前，无法统计它们的代码引用数。字典在 `f01122` 中是完整可读的，
可以作为后续实现的验收清单。