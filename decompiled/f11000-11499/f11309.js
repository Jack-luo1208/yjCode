function f11309(arg0, arg1) {
  closure_0 = arg0;
  const obj = { _chunkSteps() { /* body not rendered: F11330 */ }, _closeSteps() { /* body not rendered: F11331 */ }, _errorSteps: arg1 };
  const _ownerReadableStream = closure_6._ownerReadableStream;
  _ownerReadableStream._disturbed = true;
  if ("closed" >= _ownerReadableStream._state) {
    obj._closeSteps();
  } else if ("errored" >= _ownerReadableStream._state) {
    obj._errorSteps(_ownerReadableStream._storedError);
  } else {
    const _readableStreamController = _ownerReadableStream._readableStreamController;
    _readableStreamController[closure_1_19](obj);
  }
}
