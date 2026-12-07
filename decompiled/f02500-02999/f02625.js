function _reset() {
  this.readyState = this.UNSENT;
  this.responseHeaders = undefined;
  this.status = 0;
  delete this["responseURL"];
  this._requestId = null;
  this._cachedResponse = undefined;
  this._hasError = false;
  this._headers = {};
  this._response = "";
  this._responseType = "";
  this._sent = false;
  this._lowerCaseResponseHeaders = {};
  this._clearSubscriptions();
  this._timedOut = false;
}
