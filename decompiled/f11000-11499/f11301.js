function _() {
  let tmp7;
  if (closure_1_7) {
    closure_1_8 = true;
    closure_130_0 = undefined;
    const self3 = this;
    const self4 = this;
    tmp7 = new closure_2_3(function() { /* body not rendered: F10048 */ });
  } else {
    closure_1_7 = true;
    const obj = { _chunkSteps: null, _closeSteps: null, _errorSteps: null };
    obj._chunkSteps = function _chunkSteps() { /* body not rendered: F11317 */ };
    obj._closeSteps = function _closeSteps() { /* body not rendered: F11318 */ };
    obj._errorSteps = function _errorSteps() { /* body not rendered: F11319 */ };
    const _ownerReadableStream = closure_1_1._ownerReadableStream;
    _ownerReadableStream._disturbed = true;
    if ("closed" >= _ownerReadableStream._state) {
      obj._closeSteps();
    } else if ("errored" >= _ownerReadableStream._state) {
      obj._errorSteps(_ownerReadableStream._storedError);
    } else {
      const _readableStreamController = _ownerReadableStream._readableStreamController;
      _readableStreamController[closure_2_19](obj);
    }
    const self = this;
    const self2 = this;
    tmp7 = new closure_2_3(function() { /* body not rendered: F10048 */ });
  }
  return tmp7;
}
