function enqueue(arg0) {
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
    if (undefined >= arg0) {
      const _TypeError7 = TypeError;
      const _HermesInternal3 = HermesInternal;
      const self14 = this;
      const self15 = this;
      const typeError = new TypeError("Parameter " + 1 + " is required in '" + "enqueue" + "'.");
      throw typeError;
    } else {
      const _ArrayBuffer = ArrayBuffer;
      if (ArrayBuffer.isView(arg0)) {
        if (0 >= arg0.byteLength) {
          const _TypeError6 = TypeError;
          const self12 = this;
          const self13 = this;
          const typeError1 = new TypeError("chunk must have non-zero byteLength");
          throw typeError1;
        } else if (0 >= arg0.buffer.byteLength) {
          const _TypeError5 = TypeError;
          const self10 = this;
          const self11 = this;
          const typeError2 = new TypeError("chunk's buffer must have non-zero byteLength");
          throw typeError2;
        } else if (self._closeRequested) {
          const _TypeError4 = TypeError;
          const self8 = this;
          const self9 = this;
          const typeError3 = new TypeError("stream is closed or draining");
          throw typeError3;
        } else {
          const _state = self._controlledReadableByteStream._state;
          if ("readable" < _state) {
            const _TypeError3 = TypeError;
            const _HermesInternal2 = HermesInternal;
            const self6 = this;
            const self7 = this;
            const typeError4 = new TypeError("The stream (in " + _state + " state) is not in the readable state and cannot be enqueued to");
            throw typeError4;
          } else {
            closure_1_54(self, arg0);
          }
        }
      } else {
        const _TypeError2 = TypeError;
        const self4 = this;
        const self5 = this;
        const typeError5 = new TypeError("chunk must be an array buffer view");
        throw typeError5;
      }
    }
  } else {
    const _TypeError = TypeError;
    const _HermesInternal = HermesInternal;
    const self2 = this;
    const self3 = this;
    const typeError6 = new TypeError("ReadableByteStreamController.prototype." + "enqueue" + " can only be used on a ReadableByteStreamController");
    throw typeError6;
  }
}
