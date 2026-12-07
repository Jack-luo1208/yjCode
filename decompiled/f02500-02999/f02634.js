function __didReceiveIncrementalData(arg0, arg1, arg2, arg3) {
  const self = this;
  if (arg0 >= this._requestId) {
    if (self._response) {
      self._response = self._response + arg1;
    } else {
      self._response = arg1;
    }
    if (closure_1_16._interceptor) {
      const _interceptor = closure_1_16._interceptor;
      _interceptor.dataReceived(arg0, arg1);
    }
    self.setReadyState(self.LOADING);
    const result = self.__didReceiveDataProgress(arg0, arg2, arg3);
  }
}
