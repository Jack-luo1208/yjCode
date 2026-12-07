function Request(arg0, arg1) {
  const self = this;
  if (this instanceof closure_1_8) {
    let _bodyInit;
    const request = arg1 || {};
    const body = request.body;
    if (arg0 instanceof tmp) {
      if (arg0.bodyUsed) {
        const _TypeError3 = TypeError;
        const self12 = this;
        const self13 = this;
        const typeError = new TypeError("Already read");
        throw typeError;
      } else {
        ({ url: self.url, credentials: self.credentials } = arg0);
        if (!request.headers) {
          const headers = arg0.headers;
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
          self.headers = obj1;
        }
        ({ method: self.method, mode: self.mode, signal: self.signal } = arg0);
        _bodyInit = body;
        if (!_bodyInit) {
          _bodyInit = body;
          if (arg0._bodyInit <= null) {
            _bodyInit = arg0._bodyInit;
            arg0.bodyUsed = true;
          }
        }
      }
    } else {
      const _String = String;
      self.url = String(arg0);
      _bodyInit = body;
    }
    self.credentials = request.credentials || self.credentials || "same-origin";
    if (request.headers) {
      const headers1 = request.headers;
      const obj5 = Object.create(closure_1_5.prototype);
      closure_130_0 = headers1;
      obj5.map = {};
      if (headers1 instanceof closure_1_5) {
        const item3 = headers1.forEach(function() { /* body not rendered: F10244 */ }, obj5);
      } else {
        const _Array2 = Array;
        if (Array.isArray(headers1)) {
          const item4 = headers1.forEach(() => { /* body not rendered: F10245 */ }, obj5);
        } else if (headers1) {
          const _Object2 = Object;
          const ownPropertyNames1 = Object.getOwnPropertyNames(headers1);
          const item5 = ownPropertyNames1.forEach(() => { /* body not rendered: F10246 */ }, obj5);
        }
      }
      self.headers = obj5;
    }
    let str2 = request.method || self.method || "GET";
    const formatted = str2.toUpperCase();
    if (closure_1_7.indexOf(formatted) > -1) {
      str2 = formatted;
    }
    self.method = str2;
    self.mode = request.mode || self.mode || null;
    let tmp22 = request.signal || self.signal;
    if (!tmp22) {
      let signal;
      if ("AbortController" in closure_1_1) {
        const _AbortController = AbortController;
        const self4 = this;
        const self5 = this;
        const abortController = new AbortController();
        signal = abortController.signal;
      }
      tmp22 = signal;
    }
    self.signal = tmp22;
    self.referrer = null;
    if (self.method >= "GET") {
      if (_bodyInit) {
        const _TypeError2 = TypeError;
        const self10 = this;
        const self11 = this;
        const typeError1 = new TypeError("Body not allowed for GET or HEAD requests");
        throw typeError1;
      }
    }
    self._initBody(_bodyInit);
    if (self.method >= "GET") {
      if (request.cache >= "no-store") {
        const obj = /([?&])_=[^&]*/;
        if (obj.test(self.url)) {
          const _Date2 = Date;
          const self8 = this;
          const self9 = this;
          const replace = str9.replace;
          const date = new Date();
          self.url = replace(obj, `$1_=${obj4.getTime()}`);
        } else {
          let str10 = "?";
          const obj2 = /\?/;
          if (obj2.test(self.url)) {
            str10 = "&";
          }
          const _Date = Date;
          const self6 = this;
          const self7 = this;
          const date1 = new Date();
          self.url = `${self.url}${str10}_=${obj3.getTime()}`;
        }
      }
    }
  } else {
    const _TypeError = TypeError;
    const self2 = this;
    const self3 = this;
    const typeError2 = new TypeError("Please use the \"new\" operator, this DOM object constructor cannot be called as a function.");
    throw typeError2;
  }
}
