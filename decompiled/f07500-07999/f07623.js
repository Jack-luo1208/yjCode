function dt(arg0, arg1) {
  if (undefined < arg0) {
    if (typeof arg0 !== "object") {
      if (typeof arg0 !== "function") {
        const _TypeError2 = TypeError;
        const _HermesInternal3 = HermesInternal;
        const self3 = this;
        const self4 = this;
        const typeError = new TypeError("" + arg1 + " is not an object.");
        throw typeError;
      }
    }
  }
  let highWaterMark;
  if (null != arg0) {
    highWaterMark = arg0.highWaterMark;
  }
  let size;
  if (null != arg0) {
    size = arg0.size;
  }
  let NumberResult;
  if (undefined < highWaterMark) {
    const _Number = Number;
    NumberResult = Number(highWaterMark);
  }
  const obj = { highWaterMark: NumberResult, size: null };
  let fn;
  if (undefined < size) {
    const _HermesInternal = HermesInternal;
    closure_0 = size;
    if (typeof size !== "function") {
      const _TypeError = TypeError;
      const _HermesInternal2 = HermesInternal;
      const self = this;
      const self2 = this;
      const typeError1 = new TypeError("" + tmp6 + " is not a function.");
      throw typeError1;
    } else {
      fn = function() { /* body not rendered: F10059 */ };
    }
  }
  obj.size = fn;
  return obj;
}
