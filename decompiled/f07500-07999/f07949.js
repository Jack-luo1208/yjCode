function f7949() {
  const tmp = closure_1_10;
  const response = { status: this.status, statusText: this.statusText, headers: null, url: null };
  const headers = this.headers;
  const _bodyInit = this._bodyInit;
  const obj1 = Object.create(closure_1_5.prototype);
  closure_129_0 = headers;
  obj1.map = {};
  if (headers instanceof closure_1_5) {
    const item = headers.forEach(function() { /* body not rendered: F10244 */ }, obj1);
  } else {
    const _Array = Array;
    if (Array.isArray(headers)) {
      const item1 = headers.forEach(() => { /* body not rendered: F10245 */ }, obj1);
    } else if (headers) {
      const _Object = Object;
      const ownPropertyNames = Object.getOwnPropertyNames(headers);
      const item2 = ownPropertyNames.forEach(() => { /* body not rendered: F10246 */ }, obj1);
    }
  }
  response.headers = obj1;
  response.url = this.url;
  const obj2 = Object.create(tmp.prototype);
  tmp(_bodyInit, response);
  return obj2;
}
