module.exports = function f1176(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() {

  return closure_0.Head;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(1175);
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
      obj.get = function get() { /* body not rendered: F11028 */ };
      Object.defineProperty(tmp3, arg0, obj);
    }
  }

});
  closure_0 = _module;
}
