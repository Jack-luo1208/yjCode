function f10605(arg0) {
  let tmp = arg0;
  if (typeof arg0 === "function") {
    const obj = { route: null, navigation: null };
    obj.route = closure_1;
    obj.navigation = closure_2;
    tmp = arg0(obj);
  }
  closure_0 = tmp;
  let mapped;
  if (tmp) {
    const _Object = Object;
    const keys = Object.keys(tmp);
    const found = keys.filter(() => { /* body not rendered: F11131 */ });
    mapped = found.map(() => { /* body not rendered: F11132 */ });
  }
  return mapped;
}
