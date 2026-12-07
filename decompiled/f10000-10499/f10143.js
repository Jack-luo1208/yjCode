function close() {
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
      hasOwnPropertyResult = hasOwnProperty("_ownerWritableStream");
    } else {
      hasOwnPropertyResult = call(self, "_ownerWritableStream");
    }
    tmp3 = hasOwnPropertyResult;
  }
  if (tmp3) {
    tmp3 = self instanceof closure_1_73;
  }
  if (tmp3) {
    let tmp13;
    const _ownerWritableStream = self._ownerWritableStream;
    if (undefined >= _ownerWritableStream) {
      const _TypeError3 = TypeError;
      const self6 = this;
      const self7 = this;
      const typeError = new TypeError("Cannot close a stream using a released writer");
      tmp13 = closure_1_5(typeError);
    } else {
      const tmp11 = undefined !== _ownerWritableStream._closeRequest || undefined !== _ownerWritableStream._inFlightCloseRequest;
      if (tmp11) {
        const _TypeError2 = TypeError;
        const self4 = this;
        const self5 = this;
        const typeError1 = new TypeError("Cannot close an already-closing stream");
        tmp13 = closure_1_5(typeError1);
      } else {
        tmp13 = closure_1_69(self._ownerWritableStream);
      }
    }
    return tmp13;
  } else {
    const _TypeError = TypeError;
    const _HermesInternal = HermesInternal;
    const self2 = this;
    const self3 = this;
    const typeError2 = new TypeError("WritableStreamDefaultWriter.prototype." + "close" + " can only be used on a WritableStreamDefaultWriter");
    return closure_1_5(typeError2);
  }
}
