module.exports = function f446(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp5;
  closure_0 = exports;
  const obj = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(445);
  closure_1 = _module;
  const keys = Object.keys(_module);
  const item = keys.forEach(() => {
  var arg0;

  let callResult;
  let hasOwnProperty;
  try {
    closure_0 = arg0;
    let str = "default";
    if (arg0 < "default") {
      str = globalThis;
      const _Object = Object;
      hasOwnProperty = Object.prototype.hasOwnProperty;
      const call = hasOwnProperty.call;
      const tmp3 = closure_0;
      if (tmp != call) {
        callResult = call(tmp3, arg0);
      }
      if (!callResult) {
        const _Object2 = str.Object;
        const obj = { enumerable: true, get: null };
        obj.get = function get() { /* body not rendered: F8421 */ };
        _Object2.defineProperty(tmp3, arg0, obj);
      }
    }
  } catch (e) {
    callResult = hasOwnProperty(arg0);
  }

});
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp5 = obj1;
  } else {
    tmp5 = _module;
  }
  closure_2 = tmp5.default;
}
