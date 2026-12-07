module.exports = function f445(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    let tmp8;
    let obj7;
    defineProperty(exports, "__esModule", { value: true });
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() { /* body not rendered: F4242 */ };
    Object.defineProperty(exports, "default", obj);
    const _module = require(444);
    if (!_module) {
      const obj1 = { default: null };
      obj1.default = _module;
      tmp8 = obj1;
    } else {
      tmp8 = _module;
    }
    closure_0 = tmp8;
    if (tmp8.default) {
      const _default = tmp8.default;
      const constants = _default.getConstants();
      const obj6 = { isRTL: null, doLeftAndRightSwapInRTL: null, localeIdentifier: null };
      ({ isRTL: obj4.isRTL, doLeftAndRightSwapInRTL: obj4.doLeftAndRightSwapInRTL, localeIdentifier: obj4.localeIdentifier } = constants);
      obj7 = obj6;
    } else {
      obj7 = { isRTL: false, doLeftAndRightSwapInRTL: true };
    }
    closure_1 = obj7;
    const obj8 = { getConstants: null, allowRTL: null, forceRTL: null, swapLeftAndRightInRTL: null, isRTL: null, doLeftAndRightSwapInRTL: null };
    obj8.getConstants = function getConstants() { /* body not rendered: F4243 */ };
    obj8.allowRTL = function allowRTL() { /* body not rendered: F4244 */ };
    obj8.forceRTL = function forceRTL() { /* body not rendered: F4245 */ };
    obj8.swapLeftAndRightInRTL = function swapLeftAndRightInRTL() { /* body not rendered: F4246 */ };
    ({ isRTL: obj5.isRTL, doLeftAndRightSwapInRTL: obj5.doLeftAndRightSwapInRTL } = obj7);
    closure_2 = obj8;
  }
}
