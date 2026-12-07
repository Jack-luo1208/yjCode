function f9613() {
  const tmp = closure_1_0;
  if (closure_1_0.className > null) {
    return tmp.style;
  } else {
    const obj = { $$css: true, __routerLinkClassName: null };
    obj.__routerLinkClassName = tmp.className;
    const _Array = Array;
    const style = tmp.style;
    if (Array.isArray(tmp.style)) {
      const items = [];
      items[HermesBuiltin.applyArguments(style, 0)] = obj;
      return items;
    } else {
      const items1 = [, ];
      items1[0] = style;
      items1[1] = obj;
      return items1;
    }
  }
}
