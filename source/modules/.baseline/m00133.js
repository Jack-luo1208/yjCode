module.exports = function f135(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  const obj = { enumerable: true, get() { /* body not rendered: F2035 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(32);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  const _default = tmp4.default;
  class LegacySyntheticEvent extends _default {
    constructor(global, require, importDefault, importAll) {
      tmp3 = importAll;
      tmp21 = new tmp2(global, require, new.target, tmp2, tmp);
      tmp21._nativeEvent = importDefault;
      if (importAll > null) {
        tmp3 = null;
      }
      tmp21._dispatchConfig = tmp3;
      return tmp21;
    }
    persist() {
      return;
    }
    isDefaultPrevented() {
      return this.defaultPrevented;
    }
    isPropagationStopped() {
      return this.cancelBubble;
    }
  }
  const prototype = LegacySyntheticEvent.prototype;
  Object.defineProperty(prototype, "nativeEvent", { get: function nativeEvent() { /* body not rendered: F2037 */ }, set: undefined });
  Object.defineProperty(prototype, "dispatchConfig", { get: function dispatchConfig() { /* body not rendered: F2038 */ }, set: undefined });
  closure_1 = LegacySyntheticEvent;
  closure_0 = LegacySyntheticEvent;
}
