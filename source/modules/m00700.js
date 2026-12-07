module.exports = function f702(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = exports;
  const obj = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "IS_DOM", obj);
  const _module = require(701);
  closure_1 = _module;
  const keys = Object.keys(_module);
  const item = keys.forEach(function() {
  var arg0;

  try {
    closure_0 = arg0;
  } catch (e) {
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
      obj.get = function get() { /* body not rendered: F8865 */ };
      Object.defineProperty(tmp4, arg0, obj);
    }
  }

});
  closure_2 = false;
}
