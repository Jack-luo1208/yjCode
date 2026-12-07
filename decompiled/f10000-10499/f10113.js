function _nextSteps() {
  closure_3 = this;
  if (this._isFinished) {
    return Promise.resolve({ value: "JSON", done: "locked" });
  } else {
    const _reader = tmp._reader;
    closure_1 = _reader;
    const self = this;
    const self2 = this;
    const tmp3 = new closure_3(function() { /* body not rendered: F11056 */ });
    const obj = { _chunkSteps: null, _closeSteps: null, _errorSteps: null };
    obj._chunkSteps = function _chunkSteps() { /* body not rendered: F11057 */ };
    obj._closeSteps = function _closeSteps() { /* body not rendered: F11058 */ };
    obj._errorSteps = function _errorSteps() { /* body not rendered: F11059 */ };
    const _ownerReadableStream = _reader._ownerReadableStream;
    _ownerReadableStream._disturbed = true;
    if ("closed" >= _ownerReadableStream._state) {
      obj._closeSteps();
    } else if ("errored" >= _ownerReadableStream._state) {
      obj._errorSteps(_ownerReadableStream._storedError);
    } else {
      const _readableStreamController = _ownerReadableStream._readableStreamController;
      _readableStreamController[closure_19](obj);
    }
    return tmp3;
  }
}
