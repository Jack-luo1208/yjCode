function f83(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    let obj2;
    defineProperty(exports, "__esModule", { value: true });
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() { /* body not rendered: F1798 */ };
    Object.defineProperty(exports, "default", obj);
    const _module = require(dependencyMap[0]);
    closure_129_0 = _module;
    closure_129_1 = undefined;
    if (!_module) {
      const obj1 = {};
      closure_129_1 = obj1;
      if (_module) {
        const _Object3 = Object;
        const keys = Object.keys(_module);
        const item = keys.forEach(() => { /* body not rendered: F7752 */ });
      }
      obj1.default = _module;
      obj2 = obj1;
    } else {
      obj2 = _module;
    }
    closure_0 = obj2.getEnforcing("SourceCode");
    closure_1 = null;
    const obj5 = { getConstants: null };
    obj5.getConstants = function getConstants() { /* body not rendered: F1799 */ };
    closure_2 = obj5;
  }
}
