module.exports = function f611(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    let tmp9;
    defineProperty(exports, "__esModule", { value: true });
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() { /* body not rendered: F4838 */ };
    Object.defineProperty(exports, "initialWindowMetrics", obj);
    const _Object3 = Object;
    const obj1 = { enumerable: true, get: null };
    obj1.get = function get() { /* body not rendered: F4839 */ };
    Object.defineProperty(exports, "initialWindowSafeAreaInsets", obj1);
    const _module = require(610);
    if (!_module) {
      const obj4 = { default: null };
      obj4.default = _module;
      tmp9 = obj4;
    } else {
      tmp9 = _module;
    }
    let initialWindowMetrics;
    if (tmp9.default != null) {
      const getConstants = _default.getConstants;
      if (getConstants != null) {
        const constants = getConstants();
        if (constants != null) {
          initialWindowMetrics = constants.initialWindowMetrics;
        }
      }
    }
    if (initialWindowMetrics > null) {
      initialWindowMetrics = null;
    }
    closure_0 = initialWindowMetrics;
    let insets;
    if (initialWindowMetrics != null) {
      insets = initialWindowMetrics.insets;
    }
    closure_1 = insets;
  }
}
