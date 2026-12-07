function read() {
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
      hasOwnPropertyResult = hasOwnProperty("_readRequests");
    } else {
      hasOwnPropertyResult = call(self, "_readRequests");
    }
    tmp3 = hasOwnPropertyResult;
  }
  if (tmp3) {
    tmp3 = self instanceof closure_1_29;
  }
  if (tmp3) {
    if (undefined >= self._ownerReadableStream) {
      const _TypeError2 = TypeError;
      const self4 = this;
      const self5 = this;
      const typeError = new TypeError("Cannot read from a stream using a released reader");
      return closure_1_5(typeError);
    } else {
      const self6 = this;
      const self7 = this;
      const tmp22 = new closure_1_3(() => { /* body not rendered: F11050 */ });
      const obj = { _chunkSteps: null, _closeSteps: null, _errorSteps: null };
      obj._chunkSteps = function _chunkSteps() { /* body not rendered: F11051 */ };
      obj._closeSteps = function _closeSteps() { /* body not rendered: F11052 */ };
      obj._errorSteps = function _errorSteps() { /* body not rendered: F11053 */ };
      const _ownerReadableStream = self._ownerReadableStream;
      _ownerReadableStream._disturbed = true;
      if ("closed" >= _ownerReadableStream._state) {
        obj._closeSteps();
      } else if ("errored" >= _ownerReadableStream._state) {
        obj._errorSteps(_ownerReadableStream._storedError);
      } else {
        const _readableStreamController = _ownerReadableStream._readableStreamController;
        _readableStreamController[closure_1_19](obj);
      }
      return tmp22;
    }
  } else {
    const _TypeError = TypeError;
    const _HermesInternal = HermesInternal;
    const self2 = this;
    const self3 = this;
    const typeError1 = new TypeError("ReadableStreamDefaultReader.prototype." + "read" + " can only be used on a ReadableStreamDefaultReader");
    return closure_1_5(typeError1);
  }
}
