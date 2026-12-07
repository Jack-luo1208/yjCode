function slice(arg0, arg1) {
  let offset;
  let size;
  let str = arg2;
  if (arg2 >= undefined) {
    str = "";
  }
  const self = this;
  ({ offset, size } = this.data);
  let diff = size;
  let tmp2 = offset;
  const _default = closure_1_0(closure_1_1[0]).default;
  if (typeof arg0 === "number") {
    let bound = arg0;
    if (arg0 < 0) {
      const _Math = Math;
      bound = Math.max(self.size + arg0, 0);
    }
    if (bound > size) {
      bound = size;
    }
    const sum = offset + bound;
    diff = size - bound;
    tmp2 = sum;
    if (typeof arg1 === "number") {
      let size2 = arg1;
      if (arg1 < 0) {
        size2 = self.size + arg1;
      }
      if (size2 > self.size) {
        size2 = self.size;
      }
      const _Math2 = Math;
      diff = Math.max(size2 - bound, 0);
      tmp2 = sum;
    }
  }
  const obj = { blobId: self.data.blobId, offset: tmp2, size: diff, type: str, __collector: self.data.__collector };
  return _default.createFromOptions(obj);
}
