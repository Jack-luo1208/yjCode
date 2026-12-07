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
    if (undefined >= self._ownerWritableStream) {
      const _TypeError2 = TypeError;
      const self4 = this;
      const self5 = this;
      const typeError = new TypeError("Cannot desiredSize a stream using a released writer");
      throw typeError;
    } else {
      const _ownerWritableStream = self._ownerWritableStream;
      const _state = _ownerWritableStream._state;
      let tmp10 = null;
      if ("errored" < _state) {
        tmp10 = null;
        if ("erroring" < _state) {
          let num = 0;
          if ("closed" < _state) {
            const _writableStreamController = _ownerWritableStream._writableStreamController;
            num = _writableStreamController._strategyHWM - _writableStreamController._queueTotalSize;
          }
          tmp10 = num;
        }
      }
      return tmp10;
    }
  } else {
    const _TypeError = TypeError;
    const _HermesInternal = HermesInternal;
    const self2 = this;
    const self3 = this;
    const typeError1 = new TypeError("WritableStreamDefaultWriter.prototype." + "desiredSize" + " can only be used on a WritableStreamDefaultWriter");
    throw typeError1;
  }
}
