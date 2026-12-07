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
    obj.get = function get() { /* body not rendered: F4358 */ };
    Object.defineProperty(exports, "default", obj);
    const _module = require(479);
    closure_1 = _module;
    const _Object3 = Object;
    const keys = Object.keys(_module);
    const item = keys.forEach(() => { /* body not rendered: F4359 */ });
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
