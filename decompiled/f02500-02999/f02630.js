function __didCreateRequest(arg0) {
  const self = this;
  this._requestId = arg0;
  if (closure_1_16._interceptor) {
    const _interceptor = closure_1_16._interceptor;
    let str = self._url;
    const requestSent = _interceptor.requestSent;
    if (!str) {
      str = "";
    }
    const sent = requestSent(arg0, str, tmp, self._headers);
  }
}
