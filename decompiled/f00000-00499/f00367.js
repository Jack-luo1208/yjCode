function f367(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let obj3;
  let tmp4;
  const obj = { enumerable: true, get() { /* body not rendered: F3861 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(dependencyMap[0]);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  const _module1 = require(dependencyMap[1]);
  if (!_module1) {
    const obj5 = { default: null };
    obj5.default = _module1;
    obj3 = obj5;
  } else {
    obj3 = _module1;
  }
  const _module2 = require(dependencyMap[2]);
  closure_0 = obj3.default(tmp4.default);
}
