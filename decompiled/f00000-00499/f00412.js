function f412(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  try {
    const _Object = Object;
  } catch (e) {
    let obj2;
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() { /* body not rendered: F4116 */ };
    Object.defineProperty(exports, "default", obj);
    const _module = require(dependencyMap[0]);
    if (!_module) {
      const obj1 = { default: null };
      obj1.default = _module;
      obj2 = obj1;
    } else {
      obj2 = _module;
    }
    const _module1 = require(dependencyMap[1]);
    const obj5 = { supportedCommands: null };
    obj5.supportedCommands = ["flashScrollIndicators", "scrollTo", "scrollToEnd", "zoomToRect"];
    closure_0 = obj2.default(obj5);
  }
}
