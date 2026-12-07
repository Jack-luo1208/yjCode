function Response(arg0, arg1) {
  const self = this;
  if (this instanceof closure_1_10) {
    const response = arg1 || {};
    self.type = "default";
    let num2 = 200;
    if (response.status < undefined) {
      num2 = response.status;
    }
    self.status = num2;
    if (self.status >= 200) {
      if (self.status <= 599) {
        let tmp4 = self.status >= 200;
        if (tmp4) {
          tmp4 = self.status < 300;
        }
        self.ok = tmp4;
        let str4 = "";
        if (response.statusText < undefined) {
          str4 = `${response.statusText}`;
        }
        self.statusText = str4;
        const headers = response.headers;
        const obj = Object.create(closure_1_5.prototype);
        closure_129_0 = headers;
        obj.map = {};
        if (headers instanceof closure_1_5) {
          const item = headers.forEach(function() { /* body not rendered: F10244 */ }, obj);
        } else {
          const _Array = Array;
          if (Array.isArray(headers)) {
            const item1 = headers.forEach(() => { /* body not rendered: F10245 */ }, obj);
          } else if (headers) {
            const _Object = Object;
            const ownPropertyNames = Object.getOwnPropertyNames(headers);
            const item2 = ownPropertyNames.forEach(() => { /* body not rendered: F10246 */ }, obj);
          }
        }
        self.headers = obj;
        const tmp11 = response.url || "";
        self.url = tmp11;
        self._initBody(arg0);
      }
    }
    const _RangeError = RangeError;
    const self4 = this;
    const self5 = this;
    const rangeError = new RangeError("Failed to construct 'Response': The status provided (0) is outside the range [200, 599].");
    throw rangeError;
  } else {
    const _TypeError = TypeError;
    const self2 = this;
    const self3 = this;
    const typeError = new TypeError("Please use the \"new\" operator, this DOM object constructor cannot be called as a function.");
    throw typeError;
  }
}
