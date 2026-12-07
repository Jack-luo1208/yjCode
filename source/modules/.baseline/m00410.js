module.exports = function f412(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    const _Object = Object;
  } catch (e) {
    let obj2;
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() { /* body not rendered: F4116 */ };
    Object.defineProperty(exports, "default", obj);
    const _module = require(111);
    if (!_module) {
      const obj1 = { default: null };
      obj1.default = _module;
      obj2 = obj1;
    } else {
      obj2 = _module;
    }
    const _module1 = require(50);
    const obj5 = { supportedCommands: null };
    obj5.supportedCommands = ["flashScrollIndicators", "scrollTo", "scrollToEnd", "zoomToRect"];
    closure_0 = obj2.default(obj5);
  }
}
