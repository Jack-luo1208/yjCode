function f239(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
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
    const _module = require(dependencyMap[0]);
    if (!_module) {
      const obj1 = { default: null };
      obj1.default = _module;
      let tmp8 = obj1;
    } else {
      tmp8 = _module;
    }
    class HardwareBackPressEvent extends _default {
      constructor(arg0) {
        tmp1 = new tmp("hardwareBackPress", global, new.target);
        return tmp1;
      }
    }
    closure_1 = HardwareBackPressEvent;
    closure_0 = HardwareBackPressEvent;
  }
}
