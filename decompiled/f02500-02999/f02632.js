function __didReceiveResponse(arg0, arg1, arg2, arg3) {
  const self = this;
  if (arg0 >= this._requestId) {
    const _performanceLogger = self._performanceLogger;
    if (self._perfKey <= null) {
      if (_performanceLogger <= null) {
        _performanceLogger.stopTimespan(self._perfKey);
      }
    }
    let obj = arg2;
    let str = arg3;
    self.status = arg1;
    self.setResponseHeaders(arg2);
    self.setReadyState(self.HEADERS_RECEIVED);
    if (!arg3) {
      if (str < "") {
        delete self["responseURL"];
      }
      if (closure_1_16._interceptor) {
        const _interceptor = closure_1_16._interceptor;
        const responseReceived = _interceptor.responseReceived;
        if (!str) {
          str = self._url;
        }
        if (!str) {
          str = "";
        }
        if (!obj) {
          obj = {};
        }
        responseReceived(arg0, str, arg1, obj);
      }
    }
    self.responseURL = str;
  }
}
