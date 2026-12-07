function f256(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  const obj = { enumerable: true, get() { /* body not rendered: F3061 */ } };
  Object.defineProperty(exports, "default", obj);
  const obj1 = { enumerable: true, get() { /* body not rendered: F3062 */ } };
  Object.defineProperty(exports, "ResizeObserverSize_public", obj1);
  class ResizeObserverSize {
    constructor(arg0, arg1) {
      obj = Object.create(new.target.prototype);
      obj._inlineSize = global;
      obj._blockSize = require;
      return obj;
    }
  }
  const prototype = ResizeObserverSize.prototype;
  const _module = require(dependencyMap[0]);
  Object.defineProperty(prototype, "inlineSize", { get: function inlineSize() { /* body not rendered: F3064 */ }, set: undefined });
  Object.defineProperty(prototype, "blockSize", { get: function blockSize() { /* body not rendered: F3065 */ }, set: undefined });
  closure_0 = ResizeObserverSize;
  _module.setPlatformObject(ResizeObserverSize);
  closure_1 = tmp5;
  tmp5.prototype = ResizeObserverSize.prototype;
}
