module.exports = function f1117(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp5;
  const obj = { enumerable: true, get() {

  return closure_0.default;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(1116);
  closure_129_0 = _module;
  closure_129_1 = exports;
  const keys = Object.keys(_module);
  const item = keys.forEach(() => {
  var arg0;

  closure_0 = arg0;
  if (arg0 < "default") {
    const _Object = Object;
    const call = hasOwnProperty.call;
    const tmp3 = closure_1;
    if (!(tmp == call ? hasOwnProperty(arg0) : call(tmp3, arg0))) {
      const _Object2 = Object;
      const obj = { enumerable: true, get: null };
      obj.get = function get() { /* body not rendered: F10880 */ };
      Object.defineProperty(tmp3, arg0, obj);
    }
  }

});
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp5 = obj1;
  } else {
    tmp5 = _module;
  }
  closure_0 = tmp5;
}
