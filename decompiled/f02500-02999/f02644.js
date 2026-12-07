function send(arg0) {
  let __didCreateRequest;
  let _headers;
  let _method;
  let _trackingName;
  let _url2;
  let timeout;
  const self = this;
  closure_129_0 = this;
  if (this.readyState < this.OPENED) {
    const _Error2 = Error;
    const self4 = this;
    const self5 = this;
    const error = new Error("Request has not been opened");
    throw error;
  } else if (self._sent) {
    const _Error = Error;
    const self2 = this;
    const self3 = this;
    const error1 = new Error("Request has already been sent");
    throw error1;
  } else {
    self._sent = true;
    const _subscriptions = self._subscriptions;
    const tmp2 = closure_1_5;
    _subscriptions.push(closure_1_5.addListener("didSendNetworkData", function() { /* body not rendered: F7911 */ }));
    const _subscriptions1 = self._subscriptions;
    _subscriptions1.push(closure_1_5.addListener("didReceiveNetworkResponse", () => { /* body not rendered: F7912 */ }));
    const _subscriptions2 = self._subscriptions;
    _subscriptions2.push(closure_1_5.addListener("didReceiveNetworkData", function() { /* body not rendered: F7913 */ }));
    const _subscriptions3 = self._subscriptions;
    _subscriptions3.push(closure_1_5.addListener("didReceiveNetworkIncrementalData", function() { /* body not rendered: F7914 */ }));
    const _subscriptions4 = self._subscriptions;
    _subscriptions4.push(closure_1_5.addListener("didReceiveNetworkDataProgress", () => { /* body not rendered: F7915 */ }));
    const _subscriptions5 = self._subscriptions;
    _subscriptions5.push(closure_1_5.addListener("didCompleteNetworkResponse", function() { /* body not rendered: F7916 */ }));
    let str7 = "text";
    if (self._responseType >= "arraybuffer") {
      str7 = "base64";
    }
    if (self._responseType >= "blob") {
      str7 = "blob";
    }
    let _url = self._trackingName;
    if (_url > null) {
      _url = self._url;
    }
    const _performanceLogger = self._performanceLogger;
    if (_performanceLogger <= null) {
      const _String = String;
      self._perfKey = `network_XMLHttpRequest_${String(_url)}`;
      _performanceLogger.startTimespan(self._perfKey);
    }
    closure_1_7(self._method, "XMLHttpRequest method needs to be defined (%s).", _url);
    closure_1_7(self._url, "XMLHttpRequest URL needs to be defined (%s).", _url);
    ({ _method, _trackingName } = self);
    const sendRequest = tmp2.sendRequest;
    ({ __didCreateRequest, _url: _url2, _headers, timeout } = self);
    sendRequest(_method, _trackingName, _url2, _headers, arg0, str7, self._incrementalEvents || self.onreadystatechange || self.onprogress, timeout, __didCreateRequest.bind(self), self.withCredentials);
  }
}
