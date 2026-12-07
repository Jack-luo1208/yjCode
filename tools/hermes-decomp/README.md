# hermes-decomp

Hermes bytecode decompiler/disassembler, used to turn
`assets/index.android.bundle` into the JavaScript under `decompiled/` and
the module tree under `source/`.

- 项目：https://github.com/SymbioticSec/hermes-decomp （MIT）
- 版本：v0.2.4，2026-10-01 发布
- 构建：Rust 1.70+
- 支持：HBC 40 至 99（本 bundle 为 v99）

## 入库内容

| 文件 | 大小 | 用途 |
| --- | --- | --- |
| `bin/hermes-decomp.exe` | 14.5 MB | `patch/decompile_all.py`、`patch/build_source_tree.py`、`patch/assemble_decompiled.py` 都调用它 |
| `SHA256SUMS` | — | 上述二进制的 SHA-256 |

`hd.zip`（9.4 MB，下载的原始压缩包）和 `bin/hermes-mcp.exe`（15.7 MB，给 AI
助手用的 MCP server，本流水线不调用）**未入库**——前者与已入库的 exe 内容重复，
后者没有任何脚本引用。需要时从上游 Releases 重新获取：

```
https://github.com/SymbioticSec/hermes-decomp/releases/download/v0.2.4/hermes-decomp-v0.2.4-windows-x86_64.zip
```

校验：

```
python -B -c "import hashlib,sys;print(hashlib.sha256(open(sys.argv[1],'rb').read()).hexdigest())" bin/hermes-decomp.exe
```

## 在本仓库里的用法

```bash
TOOLS=tools/hermes-decomp/bin/hermes-decomp.exe

$TOOLS info js-tmp/bundle.bin                  # 函数数、字符串数、版本
$TOOLS decompile js-tmp/bundle.bin --function 0
$TOOLS closures js-tmp/bundle.bin --function 1217
$TOOLS disasm   js-tmp/bundle.bin --function 1217

python -B patch/decompile_all.py $TOOLS js-tmp/bundle.bin \
        --out js-tmp/out/functions --count 11335 --jobs 12
python -B patch/build_source_tree.py decompiled --target source \
    --inline-closures --tool $TOOLS --bundle js-tmp/bundle.bin
```

## 已知缺陷

本 bundle（v99 / Modern 头部）上，三个走"全包闭包上下文"的命令会 panic：

```
thread '<unnamed>' panicked at .../collections/btree/search.rs:121:21:
range start is greater than range end in BTreeMap
```

- `decompile`（不带 `--function`）
- `extract`
- `modules`
- `deps`

单线程同样复现，是确定性缺陷而非竞态。这直接影响交付物，
`docs/DECOMPILATION.md` 与 `docs/SOURCE-TREE.md` 记了后果：
逐函数反编译可得，但拿不到跨函数闭包变量命名；`--resolve-closures` 与
`--deep` 只在全包路径上生效，等于不可用。

另：其写入工具（`asm` / `patch-string` / `inject-stub`）不重编译反编译出的
JavaScript，HBC 97 及以上只支持等长字符串修补。

## 许可

MIT，版权归 SymbioticSec。二进制按上游发布原样入库，未修改。