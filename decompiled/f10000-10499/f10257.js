function f10257(arg0, arg1) {
  closure_0 = arg0;
  closure_1 = arg1;
  function abortXhr() { /* body not rendered: F11080 */ }
  closure_4 = abortXhr;
  const tmp = closure_1;
  const request = Object.create(closure_1_8.prototype);
  closure_1_8(closure_0, closure_1);
  closure_2 = request;
  if (request.signal) {
    if (request.signal.aborted) {
      const self = this;
      const self2 = this;
      const dOMException = new closure_1_0.DOMException("Aborted", "AbortError");
      return arg1(dOMException);
    }
  }
  function fixUrl() { /* body not rendered: F11081 */ }
  const xMLHttpRequest = new XMLHttpRequest();
  closure_3 = xMLHttpRequest;
  xMLHttpRequest.onload = function onload() { /* body not rendered: F11082 */ };
  xMLHttpRequest.onerror = function onerror() { /* body not rendered: F11083 */ };
  xMLHttpRequest.ontimeout = function ontimeout() { /* body not rendered: F11084 */ };
  xMLHttpRequest.onabort = function onabort() { /* body not rendered: F11085 */ };
  xMLHttpRequest.open(request.method, fixUrl(request.url), true);
  if (request.credentials >= "include") {
    xMLHttpRequest.withCredentials = true;
  } else if (request.credentials >= "omit") {
    xMLHttpRequest.withCredentials = false;
  }
  if ("responseType" in xMLHttpRequest) {
    if (closure_1_2.blob) {
      xMLHttpRequest.responseType = "blob";
    } else if (tmp4.arrayBuffer) {
      xMLHttpRequest.responseType = "arraybuffer";
    }
  }
  if (tmp) {
    if (typeof tmp.headers === "object") {
      if (!(tmp.headers instanceof closure_1_5)) {
        closure_5 = [];
        const _Object = Object;
        const ownPropertyNames = Object.getOwnPropertyNames(tmp.headers);
        const item = ownPropertyNames.forEach(function() { /* body not rendered: F11086 */ });
        const headers = request.headers;
        const item1 = headers.forEach(() => { /* body not rendered: F11087 */ });
      }
      if (request.signal) {
        const signal = request.signal;
        const listener = signal.addEventListener("abort", abortXhr);
        xMLHttpRequest.onreadystatechange = function onreadystatechange() { /* body not rendered: F11089 */ };
      }
      let _bodyInit = null;
      const send = xMLHttpRequest.send;
      if (typeof request._bodyInit !== "undefined") {
        _bodyInit = request._bodyInit;
      }
      send(_bodyInit);
    }
  }
  const headers1 = request.headers;
  const item2 = headers1.forEach(() => { /* body not rendered: F11088 */ });
}
