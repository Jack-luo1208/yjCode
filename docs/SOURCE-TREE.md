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
| **Node 下真实加载成功** | **916 / 1,178（77.8%）** |
| 未解析的 dependencyMap 引用 | 3 处 |
| 总体积 | 2.2 MB |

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

## 为什么不是 100%

**95% 的模块（1,121 个）含未内联闭包存根**——`/* body not rendered: F1216 */`，共
6,012 处。这些存根指向已单独反编译的函数，但函数体用的是 `closure_1_N` 这类跨函数闭包槽位，
只有"全局闭包上下文"分析才能知道槽位指向谁。`hermes-decomp` 的 `--resolve-closures` 与
`--deep` 本来干这件事，但它们**只在全包路径上生效，而全包路径在本 bundle 上 panic**
（见 `docs/DECOMPILATION.md`）。

后果按存根出现在哪而分级：

| 现象 | 模块数 | 原因 |
|---|---|---|
| `Cannot read properties of undefined` | 95 | 懒导出的 getter 体是存根，取到 undefined |
| `Class extends value undefined` | 26 | 父类模块导出是 undefined |
| `objN.get is not a function` | 18+15+13 | RN 旧版热重载 `require` 助手在存根里 |
| `HermesBuiltin` 缺失 | 0 | 已提供 6 个方法的垫片 |

已加的垫片只解决真实缺口，不掩盖缺口：`HermesBuiltin` 6 个方法
（`arraySpread` / `apply` / `applyArguments` / `applyWithNewTarget` / `getMethod` /
`spawnAsync`）是 Hermes 字节码里没有 JS 对应写法的内建调用；另有 `window` / `self` /
`global` / `expo` 四个 RN 全局。`VERIFY.json` 逐条记录，没有把失败算成成功。

## 与原版的差距

| 拿到了 | 拿不到 |
|---|---|
| 模块边界与依赖图 | 原始文件路径（生产构建只有数字 ID） |
| 可运行的模块加载器 | 闭包槽位解析（工具对应功能已损坏） |
| Metro 参数名与 `require(<id>)` 调用形态 | JSX、类型、注释、格式化 |
| 916 个模块可真实执行 | 原文件名与目录树 |

## 复现

```bash
python -B patch/build_source_tree.py decompiled --target source
```