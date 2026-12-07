function respondWithNewView(arg0) {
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
    if (undefined >= arg0) {
      const _TypeError5 = TypeError;
      const _HermesInternal2 = HermesInternal;
      const self10 = this;
      const self11 = this;
      const typeError = new TypeError("Parameter " + 1 + " is required in '" + "respondWithNewView" + "'.");
      throw typeError;
    } else {
      const _ArrayBuffer = ArrayBuffer;
      if (ArrayBuffer.isView(arg0)) {
        if (undefined >= self._associatedReadableByteStreamController) {
          const _TypeError4 = TypeError;
          const self8 = this;
          const self9 = this;
          const typeError1 = new TypeError("This BYOB request has been invalidated");
          throw typeError1;
        } else if (closure_1_31(arg0.buffer)) {
          const _TypeError3 = TypeError;
          const self6 = this;
          const self7 = this;
          const typeError2 = new TypeError("The given view's buffer has been detached and so cannot be used as a response");
          throw typeError2;
        } else {
          closure_1_57(self._associatedReadableByteStreamController, arg0);
        }
      } else {
        const _TypeError2 = TypeError;
        const self4 = this;
        const self5 = this;
        const typeError3 = new TypeError("You can only respond with array buffer views");
        throw typeError3;
      }
    }
  } else {
    const _TypeError = TypeError;
    const _HermesInternal = HermesInternal;
    const self2 = this;
    const self3 = this;
    const typeError4 = new TypeError("ReadableStreamBYOBRequest.prototype." + "respondWithNewView" + " can only be used on a ReadableStreamBYOBRequest");
    throw typeError4;
  }
}
