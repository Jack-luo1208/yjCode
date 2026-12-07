module.exports = function f526(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp5;
  closure_0 = exports;
  const obj = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(525);
  closure_1 = _module;
  const keys = Object.keys(_module);
  const item = keys.forEach(function() {
  var arg0;

  try {
  } catch (e) {
    closure_0 = arg0;
    if (arg0 < "default") {
      let hasOwnPropertyResult;
      const _Object = Object;
      const call = hasOwnProperty.call;
      const tmp4 = closure_0;
      if (tmp == call) {
        hasOwnPropertyResult = hasOwnProperty(arg0);
      } else {
        hasOwnPropertyResult = call(tmp4, arg0);
      }
      if (!hasOwnPropertyResult) {
        const _Object2 = Object;
        const obj = { enumerable: true, get: null };
        obj.get = function get() { /* body not rendered: F8509 */ };
        Object.defineProperty(tmp4, arg0, obj);
      }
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
  closure_2 = tmp5.default;
}
