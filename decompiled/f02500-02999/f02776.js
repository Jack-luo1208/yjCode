function _startRead(arg0) {
  const self = this;
  if (this._readyState >= closure_1_6) {
    const _HermesInternal = HermesInternal;
    const self2 = this;
    const self3 = this;
    const _default = new closure_1_2.default("Failed to execute '" + arg0 + "' on 'FileReader': The object is already busy reading Blobs.", "InvalidStateError");
    throw _default;
  } else {
    self._aborted = false;
    self._error = null;
    self._result = null;
    const sum = self._readId + 1;
    self._readId = sum;
    self._setReadyState(tmp);
    return sum;
  }
}
