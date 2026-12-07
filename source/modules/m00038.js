module.exports = function f40(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = exports;
  const _module = require(39);
  closure_1 = _module;
  const keys = Object.keys(_module);
  const item = keys.forEach(() => {
  var arg0;

  closure_0 = arg0;
  if (arg0 < "default") {
    const _Object = Object;
    const call = hasOwnProperty.call;
    const tmp3 = closure_0;
    if (!(tmp == call ? hasOwnProperty(arg0) : call(tmp3, arg0))) {
      const _Object2 = Object;
      const obj = { enumerable: true, get: null };
      obj.get = function get() { /* body not rendered: F7713 */ };
      Object.defineProperty(tmp3, arg0, obj);
    }
  }

});
}
