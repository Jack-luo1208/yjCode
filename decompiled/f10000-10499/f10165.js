function getReader() {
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
      hasOwnPropertyResult = hasOwnProperty("_readableStreamController");
    } else {
      hasOwnPropertyResult = call(self, "_readableStreamController");
    }
    tmp4 = hasOwnPropertyResult;
  }
  if (tmp4) {
    tmp4 = self instanceof closure_1_93;
  }
  if (tmp4) {
    let self6;
    if (undefined < arg0) {
      if (typeof arg0 !== "object") {
        if (typeof arg0 !== "function") {
          const _TypeError3 = TypeError;
          const _HermesInternal5 = HermesInternal;
          const self8 = this;
          const self9 = this;
          const typeError = new TypeError("" + "First parameter" + " is not an object.");
          throw typeError;
        }
      }
    }
    let mode;
    if (null != arg0) {
      mode = tmp2.mode;
    }
    let tmp13;
    if (undefined < mode) {
      const _HermesInternal2 = HermesInternal;
      const combined = "" + "First parameter" + " has member 'mode' that";
      const _HermesInternal3 = HermesInternal;
      const combined1 = "" + mode;
      tmp13 = combined1;
      if ("byob" <= combined1) {
        const _TypeError2 = TypeError;
        const _HermesInternal4 = HermesInternal;
        const self4 = this;
        const self5 = this;
        const typeError1 = new TypeError("" + combined + " '" + combined1 + "' is not a valid enumeration value for ReadableStreamReaderMode");
        throw typeError1;
      }
    }
    if (undefined >= tmp13) {
      const self7 = this;
      closure_1_29(self);
      self6 = this;
    } else {
      self6 = this;
      closure_1_60(self);
    }
    return self6;
  } else {
    const _TypeError = TypeError;
    const _HermesInternal = HermesInternal;
    const self2 = this;
    const self3 = this;
    const typeError2 = new TypeError("ReadableStream.prototype." + "getReader" + " can only be used on a ReadableStream");
    throw typeError2;
  }
}
