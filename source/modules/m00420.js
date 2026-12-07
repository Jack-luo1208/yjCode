module.exports = function f422(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp5;
  closure_0 = exports;
  const obj = { enumerable: true, get() {

  return closure_2.default;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(421);
  closure_1 = _module;
  const keys = Object.keys(_module);
  const item = keys.forEach(function() {
  var arg0;

  closure_0 = arg0;
  if (arg0 < "default") {
    const _Object = Object;
    const call = hasOwnProperty.call;
    const tmp3 = closure_0;
    if (!(tmp == call ? hasOwnProperty(arg0) : call(tmp3, arg0))) {
      const _Object2 = Object;
      const obj = { enumerable: true, get: null };
      obj.get = function get() { /* body not rendered: F8387 */ };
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
  closure_2 = tmp5;
}
