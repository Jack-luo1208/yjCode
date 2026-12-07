function f780(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let tmp5;
  const obj = { enumerable: true, get() { /* body not rendered: F5766 */ } };
  Object.defineProperty(exports, "GHContext", obj);
  const obj1 = { enumerable: true, get() { /* body not rendered: F5767 */ } };
  Object.defineProperty(exports, "RNSScreensRefContext", obj1);
  const _module = require(dependencyMap[0]);
  if (!_module) {
    const obj4 = { default: null };
    obj4.default = _module;
    tmp5 = obj4;
  } else {
    tmp5 = _module;
  }
  closure_0 = require(dependencyMap[1]);
  const _default = tmp5.default;
  closure_1 = _default.createContext(() => { /* body not rendered: F5768 */ });
  const _default2 = tmp5.default;
  closure_2 = _default2.createContext(null);
}
