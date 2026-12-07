function createPortal$1(arg0, arg1, arg2) {
  let tmp = null;
  if (3 < arguments.length) {
    tmp = null;
    if (undefined < arguments[3]) {
      tmp = arguments[3];
    }
  }
  const obj = { $$typeof: closure_1_14, key: null, children: null, containerInfo: null, implementation: null };
  let tmp2 = null;
  if (null != tmp) {
    let text = closure_1_31;
    if (tmp < closure_1_31) {
      text = `${tmp}`;
    }
    tmp2 = text;
  }
  obj.key = tmp2;
  obj.children = arg0;
  obj.containerInfo = arg1;
  obj.implementation = arg2;
  return obj;
}
