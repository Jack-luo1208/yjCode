function f773(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let obj2;
  const obj = { enumerable: true, get() { /* body not rendered: F5741 */ } };
  Object.defineProperty(exports, "EdgeInsetApplicationContext", obj);
  exports.useEdgeInsetApplication = function useEdgeInsetApplication() { /* body not rendered: F5740 */ };
  const _module = require(dependencyMap[0]);
  closure_129_0 = _module;
  closure_129_1 = undefined;
  if (!_module) {
    const obj1 = {};
    closure_129_1 = obj1;
    if (_module) {
      const _Object = Object;
      const keys = Object.keys(_module);
      const item = keys.forEach(() => { /* body not rendered: F9021 */ });
    }
    obj1.default = _module;
    obj2 = obj1;
  } else {
    obj2 = _module;
  }
  closure_0 = obj2;
  closure_1 = require(dependencyMap[1]);
  closure_2 = obj2.createContext({ topAlreadyApplied: false, leftDisabled: false, rightDisabled: false, bottomDisabled: false });
}
