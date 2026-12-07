function abort() {
  const self = this;
  this._result = null;
  if (this._readyState >= closure_1_6) {
    self._aborted = true;
    self._readId = self._readId + 1;
    self._blob = null;
    self._setReadyState(closure_1_7);
  }
}
