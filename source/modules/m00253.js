module.exports = function f255(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp5;
  let tmp7;
  const obj = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "default", obj);
  exports.createResizeObserverEntry = function createResizeObserverEntry() {
  var arg0, arg1;

  const tmp = closure_2;
  if (typeof closure_2 !== "function") {
    const merged = Object.assign();
  }
  const obj = Object.create(tmp.prototype);
  obj._nativeEntry = arg0;
  obj._target = arg1;
  return obj;

};
  const obj1 = { enumerable: true, get() {

  return closure_3;

} };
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
  Object.defineProperty(prototype, "contentRect", { get: function contentRect() {

  const self = this;
  if (this._contentRect > null) {
    const contentRect = self._nativeEntry.contentRect;
    const self2 = this;
    const self3 = this;
    const _default = new closure_0.default(contentRect[0], contentRect[1], contentRect[2], contentRect[3]);
    self._contentRect = _default;
  }
  return self._contentRect;

}, set: undefined });
  Object.defineProperty(prototype, "borderBoxSize", { get: function borderBoxSize() {

  const self = this;
  if (this._borderBoxSize > null) {
    const borderBoxSize = self._nativeEntry.borderBoxSize;
    const _Object = Object;
    const self2 = this;
    const self3 = this;
    const _default = new closure_1.default(borderBoxSize[0], borderBoxSize[1]);
    const items = [];
    items[0] = _default;
    self._borderBoxSize = freeze(items);
  }
  return self._borderBoxSize;

}, set: undefined });
  Object.defineProperty(prototype, "contentBoxSize", { get: function contentBoxSize() {

  const self = this;
  if (this._contentBoxSize > null) {
    const contentBoxSize = self._nativeEntry.contentBoxSize;
    const _Object = Object;
    const self2 = this;
    const self3 = this;
    const _default = new closure_1.default(contentBoxSize[0], contentBoxSize[1]);
    const items = [];
    items[0] = _default;
    self._contentBoxSize = freeze(items);
  }
  return self._contentBoxSize;

}, set: undefined });
  Object.defineProperty(prototype, "devicePixelContentBoxSize", { get: function devicePixelContentBoxSize() {

  const self = this;
  if (this._devicePixelContentBoxSize > null) {
    const devicePixelContentBoxSize = self._nativeEntry.devicePixelContentBoxSize;
    const _Object = Object;
    const self2 = this;
    const self3 = this;
    const _default = new closure_1.default(devicePixelContentBoxSize[0], devicePixelContentBoxSize[1]);
    const items = [];
    items[0] = _default;
    self._devicePixelContentBoxSize = freeze(items);
  }
  return self._devicePixelContentBoxSize;

}, set: undefined });
  closure_2 = ResizeObserverEntry;
  _module1.setPlatformObject(ResizeObserverEntry);
  closure_3 = tmp9;
  tmp9.prototype = ResizeObserverEntry.prototype;
}
