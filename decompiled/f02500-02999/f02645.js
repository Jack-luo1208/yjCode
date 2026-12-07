function abort() {
  const self = this;
  this._aborted = true;
  if (this._requestId) {
    closure_1_5.abortRequest(self._requestId);
  }
  if (self.readyState < self.UNSENT) {
    if (self.readyState < self.OPENED) {
      if (self.readyState < self.DONE) {
        self._reset();
        self.setReadyState(self.DONE);
      }
    }
  }
  self._reset();
}
