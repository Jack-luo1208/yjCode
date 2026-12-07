function setResponseHeaders(arg0) {
  let obj = arg0;
  this.responseHeaders = arg0 || null;
  if (!obj) {
    obj = {};
  }
  closure_0 = obj;
  const keys = Object.keys(obj);
  this._lowerCaseResponseHeaders = keys.reduce(function() { /* body not rendered: F7917 */ }, {});
}
