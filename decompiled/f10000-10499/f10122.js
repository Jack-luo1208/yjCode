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
      hasOwnPropertyResult = hasOwnProperty("_controlledReadableByteStream");
    } else {
      hasOwnPropertyResult = call(self, "_controlledReadableByteStream");
    }
    tmp3 = hasOwnPropertyResult;
  }
  if (tmp3) {
    tmp3 = self instanceof closure_1_45;
  }
  if (tmp3) {
    if (self._closeRequested) {
      const _TypeError3 = TypeError;
      const self6 = this;
      const self7 = this;
      const typeError = new TypeError("The stream has already been closed; do not close it again!");
      throw typeError;
    } else {
      const _state = self._controlledReadableByteStream._state;
      if ("readable" < _state) {
        const _TypeError2 = TypeError;
        const _HermesInternal2 = HermesInternal;
        const self4 = this;
        const self5 = this;
        const typeError1 = new TypeError("The stream (in " + _state + " state) is not in the readable state and cannot be closed");
        throw typeError1;
      } else {
        closure_1_53(self);
      }
    }
  } else {
    const _TypeError = TypeError;
    const _HermesInternal = HermesInternal;
    const self2 = this;
    const self3 = this;
    const typeError2 = new TypeError("ReadableByteStreamController.prototype." + "close" + " can only be used on a ReadableByteStreamController");
    throw typeError2;
  }
}
