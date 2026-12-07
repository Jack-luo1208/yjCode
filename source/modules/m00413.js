module.exports = function f415(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let obj2;
  const obj = { enumerable: true, get() { /* body not rendered: F4122 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(352);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    obj2 = obj1;
  } else {
    obj2 = _module;
  }
  closure_0 = obj2.default(null);
}
