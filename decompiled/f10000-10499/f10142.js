function abort() {
  let tmp12;
  const tmp2 = arg0;
  const self = this;
  let tmp3 = typeof this === "object";
  if (typeof this === "object") {
    tmp3 = null !== self;
  }
  if (!tmp3) {
    tmp3 = typeof self === "function";
  }
  let tmp4 = tmp3;
  if (tmp4) {
    let hasOwnPropertyResult;
    const _Object = Object;
    const call = hasOwnProperty.call;
    if (tmp == call) {
      hasOwnPropertyResult = hasOwnProperty("_ownerWritableStream");
    } else {
      hasOwnPropertyResult = call(self, "_ownerWritableStream");
    }
    tmp4 = hasOwnPropertyResult;
  }
  if (tmp4) {
    tmp4 = self instanceof closure_1_73;
  }
  if (tmp4) {
    let tmp14;
    if (undefined >= self._ownerWritableStream) {
      const _TypeError2 = TypeError;
      const self4 = this;
      const self5 = this;
      const typeError = new TypeError("Cannot abort a stream using a released writer");
      tmp14 = closure_1_5(typeError);
    } else {
      tmp14 = closure_1_68(self._ownerWritableStream, tmp2);
    }
    tmp12 = tmp14;
  } else {
    const _TypeError = TypeError;
    const _HermesInternal = HermesInternal;
    const self2 = this;
    const self3 = this;
    const typeError1 = new TypeError("WritableStreamDefaultWriter.prototype." + "abort" + " can only be used on a WritableStreamDefaultWriter");
    tmp12 = closure_1_5(typeError1);
  }
  return tmp12;
}
