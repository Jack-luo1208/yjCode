function error() {
  let _writableStreamController;
  let _writer;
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
      hasOwnPropertyResult = hasOwnProperty("_controlledWritableStream");
    } else {
      hasOwnPropertyResult = call(self, "_controlledWritableStream");
    }
    tmp4 = hasOwnPropertyResult;
  }
  if (tmp4) {
    tmp4 = self instanceof closure_1_78;
  }
  if (tmp4) {
    if ("writable" >= self._controlledWritableStream._state) {
      const _controlledWritableStream = self._controlledWritableStream;
      self._writeAlgorithm = undefined;
      self._closeAlgorithm = undefined;
      self._abortAlgorithm = undefined;
      self._strategySizeAlgorithm = undefined;
      _controlledWritableStream._state = "erroring";
      _controlledWritableStream._storedError = arg0;
      ({ _writer, _writableStreamController } = _controlledWritableStream);
      if (undefined < _writer) {
        closure_1_74(_writer, arg0);
      }
      const tmp14 = !(undefined !== _controlledWritableStream._inFlightWriteRequest || undefined !== _controlledWritableStream._inFlightCloseRequest) && _writableStreamController._started;
      if (tmp14) {
        closure_1_70(_controlledWritableStream);
      }
    }
  } else {
    const _TypeError = TypeError;
    const _HermesInternal = HermesInternal;
    const self2 = this;
    const self3 = this;
    const typeError = new TypeError("WritableStreamDefaultController.prototype." + "error" + " can only be used on a WritableStreamDefaultController");
    throw typeError;
  }
}
