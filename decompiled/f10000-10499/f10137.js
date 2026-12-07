function getWriter() {
  const self = this;
  let tmp2 = typeof self === "object";
  if (typeof self === "object") {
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
    const self4 = this;
    closure_1_73(self);
    return this;
  } else {
    const _TypeError = TypeError;
    const _HermesInternal = HermesInternal;
    const self2 = this;
    const self3 = this;
    const typeError = new TypeError("WritableStream.prototype." + "getWriter" + " can only be used on a WritableStream");
    throw typeError;
  }
}
