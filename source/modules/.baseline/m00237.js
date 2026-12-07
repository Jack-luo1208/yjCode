module.exports = function f239(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    defineProperty(exports, "__esModule", { value: true });
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() { /* body not rendered: F2961 */ };
    Object.defineProperty(exports, "HardwareBackPressEvent", obj);
    const _module = require(32);
    if (!_module) {
      const obj1 = { default: null };
      obj1.default = _module;
      let tmp8 = obj1;
    } else {
      tmp8 = _module;
    }
    class HardwareBackPressEvent extends _default {
      constructor(global) {
        tmp1 = new tmp("hardwareBackPress", global, new.target);
        return tmp1;
      }
    }
    closure_1 = HardwareBackPressEvent;
    closure_0 = HardwareBackPressEvent;
  }
}
