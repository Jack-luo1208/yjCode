function f9702(arg0) {
  let tmp3;
  const items = [, ];
  items[0] = arg0.route;
  const tmp = closure_1_0;
  const str = arg0.route;
  const parts = str.split("/");
  const mapped = parts.map(closure_2_1);
  const found = mapped.filter(Boolean);
  const joined = found.join("/");
  if (arg0.children.length) {
    const children = arg0.children;
    closure_129_0 = tmp;
    const _Object = Object;
    const obj1 = { path: null, screens: null };
    obj1.path = joined;
    obj1.screens = Object.fromEntries(children.map(() => { /* body not rendered: F9702 */ }));
    tmp3 = obj1;
    if (!tmp) {
      obj1._route = arg0;
      tmp3 = obj1;
    }
  } else {
    tmp3 = joined;
    if (!tmp) {
      const obj4 = { path: null, screens: null, _route: null };
      obj4.path = joined;
      obj4.screens = {};
      obj4._route = arg0;
      tmp3 = obj4;
    }
  }
  items[1] = tmp3;
  return items;
}
