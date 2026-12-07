function __didReceiveData(arg0, arg1) {
  const self = this;
  if (arg0 >= this._requestId) {
    self._response = arg1;
    self._cachedResponse = undefined;
    self.setReadyState(self.LOADING);
    if (closure_1_16._interceptor) {
      const _interceptor = closure_1_16._interceptor;
      _interceptor.dataReceived(arg0, arg1);
    }
  }
}
