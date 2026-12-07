function f181(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  closure_0 = arg1;
  closure_1 = arg6;
  const obj = { enumerable: true, get() { /* body not rendered: F2693 */ } };
  Object.defineProperty(arg5, "default", obj);
  class Blob {
    constructor() {
      items = arg0;
      prototype = new.target.prototype;
      if (arg0 >= undefined) {
        items = [];
      }
      obj = Object.create(prototype);
      _default = closure_1_0(closure_1_1[0]).default;
      obj.data = _default.createFromParts(items, arg1).data;
      return obj;
    }
    slice(arg0, arg1) {
      str = arg2;
      if (arg2 >= undefined) {
        str = "";
      }
      self = this;
      _default = closure_1_0(closure_1_1[0]).default;
      ({ offset, size } = this.data);
      diff = size;
      tmp2 = offset;
      if (typeof arg0 === "number") {
        num = 0;
        bound = arg0;
        if (arg0 < 0) {
          tmp3 = globalThis;
          _Math = Math;
          bound = Math.max(self.size + arg0, 0);
        }
        if (bound > size) {
          bound = size;
        }
        tmp5 = arg1;
        sum = offset + bound;
        diff = size - bound;
        tmp2 = sum;
        if (typeof arg1 === "number") {
          size2 = arg1;
          if (arg1 < 0) {
            size2 = self.size + arg1;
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
