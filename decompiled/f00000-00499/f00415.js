function f415(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let obj2;
  const obj = { enumerable: true, get() { /* body not rendered: F4122 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(dependencyMap[0]);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    obj2 = obj1;
  } else {
    obj2 = _module;
  }
  closure_0 = obj2.default(null);
}
