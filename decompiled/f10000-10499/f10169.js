function values() {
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
    if (undefined < arg0) {
      if (typeof arg0 !== "object") {
        if (typeof arg0 !== "function") {
          const _TypeError3 = TypeError;
          const _HermesInternal2 = HermesInternal;
          const self8 = this;
          const self9 = this;
          const typeError = new TypeError("" + "First parameter" + " is not an object.");
          throw typeError;
        }
      }
    }
    let preventCancel;
    if (null != arg0) {
      preventCancel = tmp2.preventCancel;
    }
    const _Boolean = Boolean;
    const self4 = this;
    const BooleanResult = Boolean(preventCancel);
    closure_1_29(self);
    const self5 = this;
    if (typeof closure_1_38 !== "function") {
      const merged = Object.assign();
    }
    if (self5 instanceof closure_166_0) {
      self5._ongoingPromise = undefined;
      self5._isFinished = false;
      self5._reader = self4;
      self5._preventCancel = BooleanResult;
      const _Object2 = Object;
      const obj = Object.create(closure_1_39);
      obj._asyncIteratorImpl = self5;
      return obj;
    } else {
      const _TypeError2 = TypeError;
      const self6 = this;
      const self7 = this;
      const typeError1 = new TypeError("Cannot call a class as a function");
      throw typeError1;
    }
  } else {
    const _TypeError = TypeError;
    const _HermesInternal = HermesInternal;
    const self2 = this;
    const self3 = this;
    const typeError2 = new TypeError("ReadableStream.prototype." + "values" + " can only be used on a ReadableStream");
    throw typeError2;
  }
}
