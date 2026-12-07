module.exports = function f49(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    let tmp8;
    defineProperty(exports, "__esModule", { value: true });
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_1;

};
    Object.defineProperty(exports, "default", obj);
    const _module = require(48);
    if (!_module) {
      const obj1 = { default: null };
      obj1.default = _module;
      tmp8 = obj1;
    } else {
      tmp8 = _module;
    }
    closure_0 = tmp8;
    const obj4 = { __constants: null, OS: "android" };
    Object.defineProperty(obj4, "Version", { get: function Version() { /* body not rendered: F1596 */ }, set: undefined });
    Object.defineProperty(obj4, "constants", { get: function constants() {

  const self = this;
  if (this.__constants > null) {
    const _default = closure_0.default;
    self.__constants = _default.getConstants();
  }
  return self.__constants;

}, set: undefined });
    Object.defineProperty(obj4, "isTesting", { get: function isTesting() { /* body not rendered: F1598 */ }, set: undefined });
    Object.defineProperty(obj4, "isDisableAnimations", { get: function isDisableAnimations() { /* body not rendered: F1599 */ }, set: undefined });
    Object.defineProperty(obj4, "isTV", { get: function isTV() { /* body not rendered: F1600 */ }, set: undefined });
    Object.defineProperty(obj4, "isVision", { get: function isVision() { /* body not rendered: F1601 */ }, set: undefined });
    obj4.select = function select() { /* body not rendered: F1602 */ };
    closure_1 = obj4;
  }
}
