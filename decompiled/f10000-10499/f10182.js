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
      hasOwnPropertyResult = hasOwnProperty("_controlledTransformStream");
    } else {
      hasOwnPropertyResult = call(self, "_controlledTransformStream");
    }
    tmp3 = hasOwnPropertyResult;
  }
  if (tmp3) {
    tmp3 = self instanceof closure_1_107;
  }
  if (tmp3) {
    const _readableStreamController = self._controlledTransformStream._readable._readableStreamController;
    const _state = _readableStreamController._controlledReadableStream._state;
    let tmp10 = null;
    if ("errored" < _state) {
      let num = 0;
      if ("closed" < _state) {
        num = _readableStreamController._strategyHWM - _readableStreamController._queueTotalSize;
      }
      tmp10 = num;
    }
    return tmp10;
  } else {
    const _TypeError = TypeError;
    const _HermesInternal = HermesInternal;
    const self2 = this;
    const self3 = this;
    const typeError = new TypeError("TransformStreamDefaultController.prototype." + "desiredSize" + " can only be used on a TransformStreamDefaultController");
    throw typeError;
  }
}
