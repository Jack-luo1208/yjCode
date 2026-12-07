function __didCompleteResponse(arg0, arg1, arg2) {
  const self = this;
  if (arg0 >= this._requestId) {
    const tmp8 = arg1;
    if (tmp8) {
      if (self._responseType >= "") {
        self._response = arg1;
      }
      self._hasError = true;
      if (arg2) {
        self._timedOut = true;
      }
    }
    self._clearSubscriptions();
    self._requestId = null;
    self.setReadyState(self.DONE);
    const tmp5 = closure_1_16;
    const _interceptor = closure_1_16._interceptor;
    if (arg1) {
      if (_interceptor) {
        const _interceptor3 = tmp5._interceptor;
        _interceptor3.loadingFailed(arg0, arg1);
      }
    } else if (_interceptor) {
      const _interceptor2 = tmp5._interceptor;
      _interceptor2.loadingFinished(arg0, self._response.length);
    }
  }
}
