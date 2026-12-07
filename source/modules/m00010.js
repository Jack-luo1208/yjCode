module.exports = function f12(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  const obj = { enumerable: true, get() {

  return closure_0;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(11);
  const _module1 = require(12);
  if (!_module1) {
    const obj1 = { default: null };
    obj1.default = _module1;
    tmp4 = obj1;
  } else {
    tmp4 = _module1;
  }
  closure_1 = undefined;
  const _default = tmp4.default;
  class DOMRect extends _default {
    constructor() {
      return Object.assign(this, new.target);
    }
    static fromRect(global) {
      tmp = closure_1_1;
      if (global) {
        self2 = this;
        return new tmp(global.x, global.y, global.width, global.height);
      } else {
        self = this;
        return new tmp();
      }
    }
  }
  const prototype = DOMRect.prototype;
  Object.defineProperty(prototype, "x", { get: function x() { /* body not rendered: F1227 */ }, set: undefined });
  Object.defineProperty(prototype, "x", { get: undefined, set: function x() { /* body not rendered: F1228 */ } });
  Object.defineProperty(prototype, "y", { get: function y() { /* body not rendered: F1229 */ }, set: undefined });
  Object.defineProperty(prototype, "y", { get: undefined, set: function y() { /* body not rendered: F1230 */ } });
  Object.defineProperty(prototype, "width", { get: function width() { /* body not rendered: F1231 */ }, set: undefined });
  Object.defineProperty(prototype, "width", { get: undefined, set: function width() { /* body not rendered: F1232 */ } });
  Object.defineProperty(prototype, "height", { get: function height() { /* body not rendered: F1233 */ }, set: undefined });
  Object.defineProperty(prototype, "height", { get: undefined, set: function height() { /* body not rendered: F1234 */ } });
  closure_1 = DOMRect;
  closure_2 = DOMRect;
  closure_0 = DOMRect;
  const obj5 = { clone() {
  var arg0;

  return new closure_0(arg0.x, arg0.y, arg0.width, arg0.height);

} };
  _module.setPlatformObject(DOMRect, obj5);
}
