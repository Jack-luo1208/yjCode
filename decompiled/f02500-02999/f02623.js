function XMLHttpRequest() {
  try {
  } catch (e) {
    const tmp3 = closure_1_19;
    const self = this;
    const tmp31 = new tmp3(new.target, this, tmp2, tmp3, tmp);
    tmp31.UNSENT = closure_1_8;
    tmp31.OPENED = closure_1_9;
    tmp31.HEADERS_RECEIVED = closure_1_10;
    tmp31.LOADING = closure_1_11;
    tmp31.DONE = closure_1_12;
    tmp31.readyState = closure_1_8;
    tmp31.status = 0;
    tmp31.timeout = 0;
    tmp31.withCredentials = true;
    const self2 = this;
    tmp31.upload = new closure_1_14();
    tmp31._aborted = false;
    tmp31._hasError = false;
    tmp31._method = null;
    tmp31._perfKey = null;
    tmp31._response = "";
    tmp31._url = null;
    tmp31._timedOut = false;
    tmp31._incrementalEvents = false;
    tmp31._performanceLogger = null;
    tmp31._reset();
    return tmp31;
  }
}
