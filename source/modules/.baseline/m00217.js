module.exports = function f219(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let obj2;
  const obj = { enumerable: true, get() { /* body not rendered: F2907 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(21);
  closure_129_0 = _module;
  closure_129_1 = undefined;
  if (!_module) {
    const obj1 = {};
    closure_129_1 = obj1;
    if (_module) {
      const _Object = Object;
      const keys = Object.keys(_module);
      const item = keys.forEach(function() { /* body not rendered: F7983 */ });
    }
    obj1.default = _module;
    obj2 = obj1;
  } else {
    obj2 = _module;
  }
  closure_0 = obj2.getEnforcing("SegmentFetcher");
}
