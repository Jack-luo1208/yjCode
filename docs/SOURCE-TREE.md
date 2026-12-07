# 转译后的源码树（source/）

`decompiled/` 是函数级碎片：每个文件一个孤立 `function fNNNN(arg0, ...)`，依赖通过
`dependencyMap` 传进来，既读不了也跑不了。本目录把它们装回 Metro 本来的样子。

## 怎么来的

`f00000` 是模块注册表，每行一条 `__d(stub, moduleId, [depIds])`：

```js
__d(() => { /* body not rendered: F3 */ }, 1, [2, 595, 1177]);
```

由此拿到全图：**1,178 个模块**。Metro 的工厂函数参数是位置式的：

```
arg0 global, arg1 require, arg2 importDefault, arg3 importAll,
arg4 module, arg5 exports, arg6 dependencyMap
```

所以每个模块还原成一个文件，参数换成 Metro 原名，`require(dependencyMap[n])`
按本模块自己的依赖数组改写成 `require(<模块号>)`。`require.js` 按 Metro 的方式
按号加载——**它也是唯一能证明这些碎片确实属于同一个程序的测试**。

## 结果

| 项 | 数 |
|---|---|
| 模块注册数 | 1,178 |
| 生成文件 | 1,177（1 个工厂函数反编译失败） |
| **Node 下真实加载成功** | **918 / 1,178（77.9%）** |
| 未解析的 dependencyMap 引用 | 3 处 |
| 总体积 | 4.8 MB |

```
source/
├── require.js       Metro 兼容的数字加载器 + HermesBuiltin 垫片
├── registry.json    模块号 → 工厂函数号 / 依赖数组 / 导出名
├── VERIFY.json      逐个模块的加载判定与失败原因
├── MODULES.md       模块表 + 验证数字
└── modules/mNNNNN.js
```

```bash
node -e "const {load}=require('./source/require.js'); const m=load(594); console.log(Object.keys(m))"
```

## 闭包解析（closure_N_M → closure_M）

存根 `/* body not rendered: F1217 */` 指向一个已单独反编译的函数，其函数体里的
`closure_1_M` 需要知道指向谁。反汇编给出确定答案：

```
GetParentEnvironment r1, 0      -- r1 = 直接父环境
LoadFromEnvironment r0, r1, 2   -- r0 = r1[2]，渲染为 closure_1_2
```

而父模块体里 `closure_0 = require`、`closure_1 = dependencyMap`、`closure_2 = false`
正是这些槽位。所以规则是：**前缀 1 = 直接父环境 = 模块工厂自己的环境，`closure_1_M` → `closure_M`**。
前缀 2 及以上通向 Metro 运行时环境，`closure_129_M` 这类是反编译器伪迹，都不动。

### 资格审查：不是所有存根都能安全内联

同样的拼写 `closure_1_M`，在一个函数里指父槽位，在另一个函数里可能指**它自己**的环境槽
（那种函数有自己的 `NewEnvironment`）。盲目内联会静默抓错变量。

所以每个目标先过反汇编三道检查，只有全部通过才内联：

| 条件 | 拒绝数 |
|---|---|
| 有自己的环境（`NewEnvironment`/`CreateEnvironment`/`GetEnvironment`） | 16 |
| 走到了直接父环境之上（`GetParentEnvironment r, N≥1`） | 90 |
| 完全没有环境操作（833 个，内联也无意义） | 833 |
| **通过** | **4,943 / 5,882（84%）** |

### 无闸门 vs 有闸门

| | 解决的存根 | 加载数变化 | 结论 |
|---|---|---|---|
| 无资格审查 | 8,740 | 916 → **906**（-10） | 净负，规则太宽 |
| 有资格审查 | 6,123 | 916 → **918**（+2），0 回退 | 净正 |

第一版把 29 个模块弄坏了，根因是内联体引用了目标函数的参数却没声明
（`arg0 is not defined`）——按目标参数个数补 `var argN` 后降到 22 个；
上表之后加了资格审查，才回到净正。

### 测量边界：归因不准，不是检测不到

我先前写「加载器看不见惰性路径的破坏」，这个说法说过头了，实测后修正。

`m0008` / `m0009` 那例：m159 调用 `polyfillGlobal`，走进 m0009 的
`defineLazyObjectProperty` 抛错。**它是被检测到的**——m159 被记进回退列表，
true failure 顺着调用链冒了出来。不准的是**归因**：报错栈指向 m159，
而真正的元凶是 m0009，m0009 自己的 `load()` 显示 ok。

我也试过让 oracle 变强：加载后无参调用每个导出函数。那是个坏主意——
无参调用会触发真实副作用（`console.error("Failed to set polyfill")` 刷屏），
`m01177.js:162` 的 `closure_6._internal...` 更是直接让 node 崩掉而非可捕获异常。
调用导出来验证代码需要知道参数契约，那是另一个工程。已撤回。

准确的表述是：**回退判据能抓到「有调用方加载时被触发」的破坏**。
抓不到的是「所有调用方自己都先失败了」或「Node 下永不执行」的路径——
这类既可能是真回归，也可能是原样，无法区分。所以 0 回退只证明
**能观测的那一类没有增加**，不是全部正确的证明。

## 为什么不是 100%
## 为什么不是 100%
## 与原版的差距

| 拿到了 | 拿不到 |
|---|---|
| 模块边界与依赖图 | 原始文件路径（生产构建只有数字 ID） |
| 可运行的模块加载器 | 闭包槽位解析（工具对应功能已损坏） |
| Metro 参数名与 `require(<id>)` 调用形态 | JSX、类型、注释、格式化 |
| 916 个模块可真实执行 | 原文件名与目录树 |

## 复现

```bash
python -B patch/build_source_tree.py decompiled --target source \
    --inline-closures \
    --tool tools/hermes-decomp/bin/hermes-decomp.exe \
    --bundle js-tmp/bundle.bin
```