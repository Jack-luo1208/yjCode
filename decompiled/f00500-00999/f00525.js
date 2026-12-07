function f525(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let tmp4;
  const obj = { enumerable: true, get() { /* body not rendered: F4501 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(dependencyMap[0]);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  require(dependencyMap[1]).default;
  closure_1 = 400;
  closure_2 = { vibrate() { /* body not rendered: F4502 */ }, cancel() { /* body not rendered: F4503 */ } };
}
