function get() {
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
      hasOwnPropertyResult = hasOwnProperty("_associatedReadableByteStreamController");
    } else {
      hasOwnPropertyResult = call(self, "_associatedReadableByteStreamController");
    }
    tmp3 = hasOwnPropertyResult;
  }
  if (tmp3) {
    tmp3 = self instanceof closure_1_44;
  }
  if (tmp3) {
    return self._view;
  } else {
    const _TypeError = TypeError;
    const _HermesInternal = HermesInternal;
    const self2 = this;
    const self3 = this;
    const typeError = new TypeError("ReadableStreamBYOBRequest.prototype." + "view" + " can only be used on a ReadableStreamBYOBRequest");
    throw typeError;
  }
}
