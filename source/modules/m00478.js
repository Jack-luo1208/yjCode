module.exports = function f480(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    closure_0 = exports;
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    let tmp9;
    defineProperty(exports, "__esModule", { value: true });
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_2;

};
    Object.defineProperty(exports, "default", obj);
    const _module = require(479);
    closure_1 = _module;
    const _Object3 = Object;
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
      obj.get = function get() { /* body not rendered: F8461 */ };
      Object.defineProperty(tmp3, arg0, obj);
    }
  }

});
    if (!_module) {
      const obj1 = { default: null };
      obj1.default = _module;
      tmp9 = obj1;
    } else {
      tmp9 = _module;
    }
    closure_2 = tmp9.default;
  }
}
