module.exports = function f245(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp5;
  const obj = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "default", obj);
  exports.createIntersectionObserverEntry = function createIntersectionObserverEntry() {
  var arg0, arg1;

  const tmp = closure_1;
  if (typeof closure_1 !== "function") {
    const merged = Object.assign();
  }
  const obj = Object.create(tmp.prototype);
  obj._nativeEntry = arg0;
  obj._target = arg1;
  return obj;

};
  const obj1 = { enumerable: true, get() {

  return closure_2;

} };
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
  Object.defineProperty(prototype, "boundingClientRect", { get: function boundingClientRect() {

  const targetRect = this._nativeEntry.targetRect;
  const _default = new closure_0.default(targetRect[0], targetRect[1], targetRect[2], targetRect[3]);
  return _default;

}, set: undefined });
  Object.defineProperty(prototype, "intersectionRatio", { get: function intersectionRatio() { /* body not rendered: F2996 */ }, set: undefined });
  Object.defineProperty(prototype, "rnRootIntersectionRatio", { get: function rnRootIntersectionRatio() {

  const intersectionRect = this.intersectionRect;
  const rootRect = this._nativeEntry.rootRect;
  const size = new closure_0.default(rootRect[0], rootRect[1], rootRect[2], rootRect[3]);
  if (size.width < 0) {
    if (size.height < 0) {
      const _Math = Math;
      return Math.min(intersectionRect.width * intersectionRect.height / (size.width * size.height), 1);
    }
  }
  return 0;

}, set: undefined });
  Object.defineProperty(prototype, "intersectionRect", { get: function intersectionRect() {

  const intersectionRect = this._nativeEntry.intersectionRect;
  if (intersectionRect > null) {
    const self3 = this;
    const self4 = this;
    const _default = new closure_0.default();
    return _default;
  } else {
    const self = this;
    const self2 = this;
    const _default1 = new closure_0.default(intersectionRect[0], intersectionRect[1], intersectionRect[2], intersectionRect[3]);
    return _default1;
  }

}, set: undefined });
  Object.defineProperty(prototype, "isIntersecting", { get: function isIntersecting() { /* body not rendered: F2999 */ }, set: undefined });
  Object.defineProperty(prototype, "rootBounds", { get: function rootBounds() {

  const rootRect = this._nativeEntry.rootRect;
  const _default = new closure_0.default(rootRect[0], rootRect[1], rootRect[2], rootRect[3]);
  return _default;

}, set: undefined });
  Object.defineProperty(prototype, "target", { get: function target() { /* body not rendered: F3001 */ }, set: undefined });
  Object.defineProperty(prototype, "time", { get: function time() { /* body not rendered: F3002 */ }, set: undefined });
  closure_1 = IntersectionObserverEntry;
  _module1.setPlatformObject(IntersectionObserverEntry);
  closure_2 = tmp7;
  tmp7.prototype = IntersectionObserverEntry.prototype;
}
