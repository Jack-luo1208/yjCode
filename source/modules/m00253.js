module.exports = function f255(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp5;
  let tmp7;
  const obj = { enumerable: true, get() { /* body not rendered: F3052 */ } };
  Object.defineProperty(exports, "default", obj);
  exports.createResizeObserverEntry = function createResizeObserverEntry() { /* body not rendered: F3051 */ };
  const obj1 = { enumerable: true, get() { /* body not rendered: F3053 */ } };
  Object.defineProperty(exports, "ResizeObserverEntry_public", obj1);
  const _module = require(12);
  if (!_module) {
    const obj6 = { default: null };
    obj6.default = _module;
    tmp5 = obj6;
  } else {
    tmp5 = _module;
  }
  closure_0 = tmp5;
  const _module1 = require(11);
  const _module2 = require(254);
  if (!_module2) {
    const obj7 = { default: null };
    obj7.default = _module2;
    tmp7 = obj7;
  } else {
    tmp7 = _module2;
  }
  closure_1 = tmp7;
  class ResizeObserverEntry {
    constructor(global, require) {
      obj = Object.create(new.target.prototype);
      obj._nativeEntry = global;
      obj._target = require;
      return obj;
    }
  }
  const prototype = ResizeObserverEntry.prototype;
  Object.defineProperty(prototype, "target", { get: function target() { /* body not rendered: F3055 */ }, set: undefined });
  Object.defineProperty(prototype, "contentRect", { get: function contentRect() { /* body not rendered: F3056 */ }, set: undefined });
  Object.defineProperty(prototype, "borderBoxSize", { get: function borderBoxSize() { /* body not rendered: F3057 */ }, set: undefined });
  Object.defineProperty(prototype, "contentBoxSize", { get: function contentBoxSize() { /* body not rendered: F3058 */ }, set: undefined });
  Object.defineProperty(prototype, "devicePixelContentBoxSize", { get: function devicePixelContentBoxSize() { /* body not rendered: F3059 */ }, set: undefined });
  closure_2 = ResizeObserverEntry;
  _module1.setPlatformObject(ResizeObserverEntry);
  closure_3 = tmp9;
  tmp9.prototype = ResizeObserverEntry.prototype;
}
