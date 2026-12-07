function close() {
  let tmp11;
  const self = this;
  let tmp2 = typeof this === "object";
  if (typeof this === "object") {
    tmp2 = null !== self;
  }
  if (!tmp2) {
    tmp2 = typeof self === "function";
  }
  let tmp3 = tmp2;
  if (tmp3) {
    let hasOwnPropertyResult;
    const _Object = Object;
    const call = hasOwnProperty.call;
    if (tmp == call) {
      hasOwnPropertyResult = hasOwnProperty("_writableStreamController");
    } else {
      hasOwnPropertyResult = call(self, "_writableStreamController");
    }
    tmp3 = hasOwnPropertyResult;
  }
  if (tmp3) {
    tmp3 = self instanceof closure_1_65;
  }
  if (tmp3) {
    let tmp14;
    if (undefined < self._writer) {
      const _TypeError3 = TypeError;
      const self6 = this;
      const self7 = this;
      const typeError = new TypeError("Cannot close a stream that already has a writer");
      tmp14 = closure_1_5(typeError);
    } else {
      const tmp12 = undefined !== self._closeRequest || undefined !== self._inFlightCloseRequest;
      if (tmp12) {
        const _TypeError2 = TypeError;
        const self4 = this;
        const self5 = this;
        const typeError1 = new TypeError("Cannot close an already-closing stream");
        tmp14 = closure_1_5(typeError1);
      } else {
        tmp14 = closure_1_69(self);
      }
    }
    tmp11 = tmp14;
  } else {
    const _TypeError = TypeError;
    const _HermesInternal = HermesInternal;
    const self2 = this;
    const self3 = this;
    const typeError2 = new TypeError("WritableStream.prototype." + "close" + " can only be used on a WritableStream");
    tmp11 = closure_1_5(typeError2);
  }
  return tmp11;
}
