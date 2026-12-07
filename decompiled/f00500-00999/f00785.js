function f785(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let tmp5;
  const obj = { enumerable: true, get() { /* body not rendered: F5779 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(dependencyMap[0]);
  const _module1 = require(dependencyMap[1]);
  if (!_module1) {
    const obj1 = { default: null };
    obj1.default = _module1;
    tmp5 = obj1;
  } else {
    tmp5 = _module1;
  }
  closure_0 = tmp5;
  class ScreenContentWrapper {
    constructor(arg0) {
      obj = { collapsable: false };
      jsx = closure_1_1.jsx;
      _default = closure_1_0.default;
      arraySpreadResult = HermesBuiltin.arraySpread(obj, global);
      return jsx(_default, obj);
    }
  }
  closure_1 = require(dependencyMap[2]);
  closure_2 = ScreenContentWrapper;
}
