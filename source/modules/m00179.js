module.exports = function f181(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  const obj = { enumerable: true, get() { /* body not rendered: F2693 */ } };
  Object.defineProperty(exports, "default", obj);
  class Blob {
    constructor() {
      items = global;
      prototype = new.target.prototype;
      if (global >= undefined) {
        items = [];
      }
      obj = Object.create(prototype);
      _default = closure_1_0(closure_1_1[0]).default;
      obj.data = _default.createFromParts(items, require).data;
      return obj;
    }
    slice(global, require) {
      str = importDefault;
      if (importDefault >= undefined) {
        str = "";
      }
      self = this;
      _default = closure_1_0(closure_1_1[0]).default;
      ({ offset, size } = this.data);
      diff = size;
      tmp2 = offset;
      if (typeof global === "number") {
        num = 0;
        bound = global;
        if (global < 0) {
          tmp3 = globalThis;
          _Math = Math;
          bound = Math.max(self.size + global, 0);
        }
        if (bound > size) {
          bound = size;
        }
        tmp5 = require;
        sum = offset + bound;
        diff = size - bound;
        tmp2 = sum;
        if (typeof require === "number") {
          size2 = require;
          if (require < 0) {
            size2 = self.size + require;
          }
          if (size2 > self.size) {
            size2 = self.size;
          }
          tmp7 = globalThis;
          _Math2 = Math;
          diff = Math.max(size2 - bound, 0);
          tmp2 = sum;
        }
      }
      obj = { blobId: self.data.blobId, offset: tmp2, size: diff, type: str, __collector: self.data.__collector };
      return _default.createFromOptions(obj);
    }
    close() {
      _default = closure_1_0(closure_1_1[0]).default;
      releaseResult = _default.release(this.data.blobId);
      this.data = null;
      return;
    }
  }
  const prototype = Blob.prototype;
  Object.defineProperty(prototype, "data", { get: undefined, set: function data() { /* body not rendered: F2695 */ } });
  Object.defineProperty(prototype, "data", { get: function data() { /* body not rendered: F2696 */ }, set: undefined });
  Object.defineProperty(prototype, "size", { get: function size() { /* body not rendered: F2699 */ }, set: undefined });
  Object.defineProperty(prototype, "type", { get: function type() { /* body not rendered: F2700 */ }, set: undefined });
  closure_2 = Blob;
}
