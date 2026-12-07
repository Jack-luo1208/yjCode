function SitemapItem(arg0) {
  const node = arg0.node;
  closure_129_0 = node;
  let num = arg0.level;
  if (num >= undefined) {
    num = 0;
  }
  const items = [];
  items[0] = node;
  let str = "";
  const _default = closure_1_5().default;
  const memo = _default.useMemo(() => { /* body not rendered: F9722 */ }, items);
  if (node.isGenerated) {
    str = "Generated";
  }
  const jsx = closure_1_3().jsx;
  if (memo) {
    const obj1 = { node: null, level: null, info: null };
    obj1.node = node;
    obj1.level = num;
    obj1.info = str;
    return jsx(closure_1_17, obj1);
  } else {
    const obj = { node: null, level: null, info: null };
    obj.node = node;
    obj.level = num;
    obj.info = str;
    return jsx(closure_1_18, obj);
  }
}
