module.exports = function f330(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let obj2;
  let obj4;
  const obj = { enumerable: true, get() { /* body not rendered: F3549 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(326);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    obj2 = obj1;
  } else {
    obj2 = _module;
  }
  const _module1 = require(21);
  closure_129_0 = _module1;
  closure_129_1 = undefined;
  if (!_module1) {
    const obj6 = {};
    closure_129_1 = obj6;
    if (_module1) {
      const _Object = Object;
      const keys = Object.keys(_module1);
      const item = keys.forEach(function() { /* body not rendered: F8146 */ });
    }
    obj6.default = _module1;
    obj4 = obj6;
  } else {
    obj4 = _module1;
  }
  let value = null;
  if (obj2.default()) {
    value = obj4.get("NativeAnimatedTurboModule");
  }
  closure_0 = value;
}
