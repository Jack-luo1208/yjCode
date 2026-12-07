module.exports = function f245(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp5;
  const obj = { enumerable: true, get() { /* body not rendered: F2992 */ } };
  Object.defineProperty(exports, "default", obj);
  exports.createIntersectionObserverEntry = function createIntersectionObserverEntry() { /* body not rendered: F2991 */ };
  const obj1 = { enumerable: true, get() { /* body not rendered: F2993 */ } };
  Object.defineProperty(exports, "IntersectionObserverEntry_public", obj1);
  const _module = require(12);
  if (!_module) {
    const obj5 = { default: null };
    obj5.default = _module;
    tmp5 = obj5;
  } else {
    tmp5 = _module;
  }
  closure_0 = tmp5;
  class IntersectionObserverEntry {
    constructor(global, require) {
      obj = Object.create(new.target.prototype);
      obj._nativeEntry = global;
      obj._target = require;
      return obj;
    }
  }
  const prototype = IntersectionObserverEntry.prototype;
  const _module1 = require(11);
  Object.defineProperty(prototype, "boundingClientRect", { get: function boundingClientRect() { /* body not rendered: F2995 */ }, set: undefined });
  Object.defineProperty(prototype, "intersectionRatio", { get: function intersectionRatio() { /* body not rendered: F2996 */ }, set: undefined });
  Object.defineProperty(prototype, "rnRootIntersectionRatio", { get: function rnRootIntersectionRatio() { /* body not rendered: F2997 */ }, set: undefined });
  Object.defineProperty(prototype, "intersectionRect", { get: function intersectionRect() { /* body not rendered: F2998 */ }, set: undefined });
  Object.defineProperty(prototype, "isIntersecting", { get: function isIntersecting() { /* body not rendered: F2999 */ }, set: undefined });
  Object.defineProperty(prototype, "rootBounds", { get: function rootBounds() { /* body not rendered: F3000 */ }, set: undefined });
  Object.defineProperty(prototype, "target", { get: function target() { /* body not rendered: F3001 */ }, set: undefined });
  Object.defineProperty(prototype, "time", { get: function time() { /* body not rendered: F3002 */ }, set: undefined });
  closure_1 = IntersectionObserverEntry;
  _module1.setPlatformObject(IntersectionObserverEntry);
  closure_2 = tmp7;
  tmp7.prototype = IntersectionObserverEntry.prototype;
}
