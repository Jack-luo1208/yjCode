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
    const _state = self._controlledReadableByteStream._state;
    let tmp10 = null;
    if ("errored" < _state) {
      let num = 0;
      if ("closed" < _state) {
        num = self._strategyHWM - self._queueTotalSize;
      }
      tmp10 = num;
    }
    return tmp10;
  } else {
    const _TypeError = TypeError;
    const _HermesInternal = HermesInternal;
    const self2 = this;
    const self3 = this;
    const typeError = new TypeError("ReadableByteStreamController.prototype." + "desiredSize" + " can only be used on a ReadableByteStreamController");
    throw typeError;
  }
}
