function f2737(arg0) {
  closure_129_0 = arg0;
  class Headers {
    constructor(arg0) {
      self = this;
      closure_129_0 = arg0;
      this.map = {};
      if (arg0 instanceof closure_1_5) {
        item = arg0.forEach(function() { /* body not rendered: F10244 */ }, self);
      } else {
        tmp = globalThis;
        _Array = Array;
        if (Array.isArray(arg0)) {
          item1 = arg0.forEach(() => { /* body not rendered: F10245 */ }, self);
        } else if (arg0) {
          _Object = Object;
          ownPropertyNames = Object.getOwnPropertyNames(arg0);
          item2 = ownPropertyNames.forEach(() => { /* body not rendered: F10246 */ }, self);
        }
      }
      return;
    }
    append(arg0, arg1) {
      str = arg0;
      if (typeof arg0 !== "string") {
        tmp7 = globalThis;
        _String = String;
        str = String(arg0);
      }
      obj = /[^a-z0-9\-#$%&'*+.^_`|~!]/i;
      if (!obj.test(str)) {
        str2 = "";
        if (str < "") {
          tmp = arg1;
          formatted = str.toLowerCase();
          StringResult = arg1;
          if (typeof arg1 !== "string") {
            tmp8 = globalThis;
            _String2 = String;
            StringResult = String(arg1);
          }
          self = this;
          tmp4 = this.map[formatted];
          text = StringResult;
          map = this.map;
          if (tmp4) {
            str3 = ", ";
            text = `${tmp4}, ${tmp3}`;
          }
          map[formatted] = text;
          return;
        }
      }
      typeError = new TypeError("Invalid character in header field name: \"" + str + "\"");
      throw typeError;
    }
    delete(arg0) {
      str = arg0;
      map = this.map;
      if (typeof arg0 !== "string") {
        tmp2 = globalThis;
        _String = String;
        str = String(arg0);
      }
      obj = /[^a-z0-9\-#$%&'*+.^_`|~!]/i;
      if (!obj.test(str)) {
        str2 = "";
        if (str < "") {
          delete map[str.toLowerCase(str)];
          return;
        }
      }
      typeError = new TypeError("Invalid character in header field name: \"" + str + "\"");
      throw typeError;
    }
    get(arg0) {
      str = arg0;
      if (typeof arg0 !== "string") {
        tmp4 = globalThis;
        _String = String;
        str = String(arg0);
      }
      obj = /[^a-z0-9\-#$%&'*+.^_`|~!]/i;
      if (!obj.test(str)) {
        str2 = "";
        if (str < "") {
          self = this;
          formatted = str.toLowerCase();
          tmp2 = null;
          if (this.has(formatted)) {
            tmp2 = self.map[formatted];
          }
          return tmp2;
        }
      }
      typeError = new TypeError("Invalid character in header field name: \"" + str + "\"");
      throw typeError;
    }
    has(arg0) {
      try {
        tmp = arg0;
        self = this;
        hasOwnProperty = this.map.hasOwnProperty;
      } catch (e) {
        str = arg0;
        if (typeof arg0 === "string") {
        } else {
          tmp6 = globalThis;
          _String = String;
          str = String(arg0);
        }
        obj = /[^a-z0-9\-#$%&'*+.^_`|~!]/i;
        if (obj.test(str)) {
        } else {
          str2 = "";
          if (str >= "") {
          } else {
            return hasOwnProperty(str.toLowerCase());
          }
        }
        tmp3 = globalThis;
        _TypeError = TypeError;
        str3 = "Invalid character in header field name: \"";
        self2 = this;
        str4 = "\"";
        self3 = this;
        typeError = new TypeError("Invalid character in header field name: \"" + str + "\"");
        tmp5 = typeError;
        throw typeError;
      }
      return;
    }
    set(arg0, arg1) {
      str = arg0;
      map = this.map;
      if (typeof arg0 !== "string") {
        tmp5 = globalThis;
        _String = String;
        str = String(arg0);
      }
      obj = /[^a-z0-9\-#$%&'*+.^_`|~!]/i;
      if (!obj.test(str)) {
        str2 = "";
        if (str < "") {
          tmp = arg1;
          StringResult = arg1;
          formatted = str.toLowerCase();
          if (typeof arg1 !== "string") {
            tmp6 = globalThis;
            _String2 = String;
            StringResult = String(arg1);
          }
          map[formatted] = StringResult;
          return;
        }
      }
      typeError = new TypeError("Invalid character in header field name: \"" + str + "\"");
      throw typeError;
    }
    forEach(arg0, arg1) {
      self = this;
      for (const key10005 in this.map) {
        map = self.map;
        tmp10 = key10005;
        if (!map.hasOwnProperty(key10005)) {
          continue;
        } else {
          call = arg0.call;
          tmp2 = self.map[key10005];
          if (tmp == call) {
            tmp9 = arg0(tmp2, key10005, self);
            continue;
          } else {
            tmp3 = arg0;
            tmp4 = arg1;
            tmp5 = tmp2;
            tmp6 = key10005;
            tmp7 = self;
            callResult = call(arg1, tmp2, tmp10, self);
            continue;
          }
          continue;
        }
        continue;
      }
      return;
    }
    keys() {
      items = [];
      closure_129_0 = items;
      item = this.forEach(function() { /* body not rendered: F10258 */ });
      closure_130_0 = items;
      obj = { next() { /* body not rendered: F10242 */ } };
      closure_130_1 = obj;
      if (closure_1_2.iterable) {
        tmp2 = globalThis;
        _Symbol = Symbol;
        obj[Symbol.iterator] = function() { /* body not rendered: F10243 */ };
      }
      return obj;
    }
    values() {
      items = [];
      closure_129_0 = items;
      item = this.forEach(() => { /* body not rendered: F10259 */ });
      closure_130_0 = items;
      obj = { next() { /* body not rendered: F10242 */ } };
      closure_130_1 = obj;
      if (closure_1_2.iterable) {
        tmp2 = globalThis;
        _Symbol = Symbol;
        obj[Symbol.iterator] = function() { /* body not rendered: F10243 */ };
      }
      return obj;
    }
    entries() {
      items = [];
      closure_129_0 = items;
      item = this.forEach(function() { /* body not rendered: F10260 */ });
      closure_130_0 = items;
      obj = { next() { /* body not rendered: F10242 */ } };
      closure_130_1 = obj;
      if (closure_1_2.iterable) {
        tmp2 = globalThis;
        _Symbol = Symbol;
        obj[Symbol.iterator] = function() { /* body not rendered: F10243 */ };
      }
      return obj;
    }
  }
  closure_129_5 = Headers;
  closure_129_6 = function readBlobAsArrayBuffer() { /* body not rendered: F7931 */ };
  class Request {
    constructor(arg0, arg1) {
      self = this;
      if (this instanceof closure_1_8) {
        request = arg1 || {};
        tmp5 = arg0;
        body = request.body;
        if (arg0 instanceof tmp) {
          if (arg0.bodyUsed) {
            tmp37 = globalThis;
            _TypeError3 = TypeError;
            self12 = this;
            str14 = "Already read";
            self13 = this;
            typeError = new TypeError("Already read");
            tmp39 = typeError;
            throw typeError;
          } else {
            ({ url: self.url, credentials: self.credentials } = arg0);
            if (!request.headers) {
              tmp7 = closure_1_5;
              headers = arg0.headers;
              obj1 = Object.create(closure_1_5.prototype);
              closure_129_0 = headers;
              obj1.map = {};
              if (headers instanceof closure_1_5) {
                item = headers.forEach(function() { /* body not rendered: F10244 */ }, obj1);
              } else {
                tmp9 = globalThis;
                _Array = Array;
                if (Array.isArray(headers)) {
                  item1 = headers.forEach(() => { /* body not rendered: F10245 */ }, obj1);
                } else if (headers) {
                  _Object = Object;
                  ownPropertyNames = Object.getOwnPropertyNames(headers);
                  item2 = ownPropertyNames.forEach(() => { /* body not rendered: F10246 */ }, obj1);
                }
              }
              self.headers = obj1;
            }
            ({ method: self.method, mode: self.mode, signal: self.signal } = arg0);
            _bodyInit = body;
            if (!_bodyInit) {
              tmp13 = null;
              _bodyInit = body;
              if (arg0._bodyInit <= null) {
                _bodyInit = arg0._bodyInit;
                flag = true;
                arg0.bodyUsed = true;
              }
            }
          }
        } else {
          tmp6 = globalThis;
          _String = String;
          self.url = String(arg0);
          _bodyInit = body;
        }
        self.credentials = request.credentials || self.credentials || "same-origin";
        if (request.headers) {
          tmp14 = closure_1_5;
          headers1 = request.headers;
          obj5 = Object.create(closure_1_5.prototype);
          closure_130_0 = headers1;
          obj5.map = {};
          if (headers1 instanceof closure_1_5) {
            item3 = headers1.forEach(function() { /* body not rendered: F10244 */ }, obj5);
          } else {
            tmp16 = globalThis;
            _Array2 = Array;
            if (Array.isArray(headers1)) {
              item4 = headers1.forEach(() => { /* body not rendered: F10245 */ }, obj5);
            } else if (headers1) {
              _Object2 = Object;
              ownPropertyNames1 = Object.getOwnPropertyNames(headers1);
              item5 = ownPropertyNames1.forEach(() => { /* body not rendered: F10246 */ }, obj5);
            }
          }
          self.headers = obj5;
        }
        str2 = request.method || self.method || "GET";
        formatted = str2.toUpperCase();
        tmp21 = closure_1_7;
        num = -1;
        if (closure_1_7.indexOf(formatted) > -1) {
          str2 = formatted;
        }
        self.method = str2;
        self.mode = request.mode || self.mode || null;
        tmp22 = request.signal || self.signal;
        if (!tmp22) {
          tmp23 = closure_1_1;
          str3 = "AbortController";
          signal = undefined;
          if ("AbortController" in closure_1_1) {
            tmp25 = globalThis;
            _AbortController = AbortController;
            self4 = this;
            self5 = this;
            abortController = new AbortController();
            tmp27 = abortController;
            signal = abortController.signal;
          }
          tmp22 = signal;
        }
        self.signal = tmp22;
        tmp28 = null;
        self.referrer = null;
        str4 = "GET";
        if (self.method >= "GET") {
          if (_bodyInit) {
            tmp34 = globalThis;
            _TypeError2 = TypeError;
            self10 = this;
            str13 = "Body not allowed for GET or HEAD requests";
            self11 = this;
            typeError1 = new TypeError("Body not allowed for GET or HEAD requests");
            tmp36 = typeError1;
            throw typeError1;
          }
        } else {
          str5 = "HEAD";
        }
        _initBodyResult = self._initBody(_bodyInit);
        if (self.method >= "GET") {
          str7 = "no-store";
          if (request.cache >= "no-store") {
            obj = /([?&])_=[^&]*/;
            str9 = self.url;
            if (obj.test(self.url)) {
              tmp32 = globalThis;
              _Date2 = Date;
              self8 = this;
              self9 = this;
              replace = str9.replace;
              date = new Date();
              tmp33 = date;
              str12 = "$1_=";
              self.url = replace(obj, `$1_=${obj4.getTime()}`);
            } else {
              obj2 = /\?/;
              str10 = "?";
              if (obj2.test(self.url)) {
                str10 = "&";
              }
              tmp30 = globalThis;
              _Date = Date;
              self6 = this;
              self7 = this;
              date1 = new Date();
              tmp31 = date1;
              str11 = "_=";
              self.url = `${str9}${str10}_=${obj3.getTime()}`;
            }
          } else {
            str8 = "no-cache";
          }
        } else {
          str6 = "HEAD";
        }
        return;
      } else {
        tmp2 = globalThis;
        _TypeError = TypeError;
        self2 = this;
        str = "Please use the \"new\" operator, this DOM object constructor cannot be called as a function.";
        self3 = this;
        typeError2 = new TypeError("Please use the \"new\" operator, this DOM object constructor cannot be called as a function.");
        tmp4 = typeError2;
        throw typeError2;
      }
    }
    clone() {
      obj = { body: this._bodyInit };
      obj1 = Object.create(closure_1_8.prototype);
      tmp2 = closure_1_8(this, obj);
      return obj1;
    }
  }
  closure_129_8 = Request;
  closure_129_9 = function decode() { /* body not rendered: F7934 */ };
  class Response {
    constructor(arg0, arg1) {
      self = this;
      if (this instanceof closure_1_10) {
        response = arg1 || {};
        str2 = "default";
        self.type = "default";
        num = 200;
        num2 = 200;
        if (response.status < undefined) {
          num2 = response.status;
        }
        self.status = num2;
        if (self.status >= 200) {
          num4 = 599;
          if (self.status <= 599) {
            tmp4 = self.status >= 200;
            if (tmp4) {
              num3 = 300;
              tmp4 = self.status < 300;
            }
            self.ok = tmp4;
            str3 = "";
            str4 = "";
            if (response.statusText < undefined) {
              str4 = `${response.statusText}`;
            }
            self.statusText = str4;
            tmp5 = closure_1_5;
            headers = response.headers;
            obj = Object.create(closure_1_5.prototype);
            closure_129_0 = headers;
            obj.map = {};
            if (headers instanceof closure_1_5) {
              item = headers.forEach(function() { /* body not rendered: F10244 */ }, obj);
            } else {
              tmp7 = globalThis;
              _Array = Array;
              if (Array.isArray(headers)) {
                item1 = headers.forEach(() => { /* body not rendered: F10245 */ }, obj);
              } else if (headers) {
                _Object = Object;
                ownPropertyNames = Object.getOwnPropertyNames(headers);
                item2 = ownPropertyNames.forEach(() => { /* body not rendered: F10246 */ }, obj);
              }
            }
            self.headers = obj;
            tmp11 = response.url || "";
            tmp12 = arg0;
            self.url = tmp11;
            _initBodyResult = self._initBody(arg0);
            return;
          }
        }
        tmp14 = globalThis;
        _RangeError = RangeError;
        self4 = this;
        str5 = "Failed to construct 'Response': The status provided (0) is outside the range [200, 599].";
        self5 = this;
        rangeError = new RangeError("Failed to construct 'Response': The status provided (0) is outside the range [200, 599].");
        tmp16 = rangeError;
        throw rangeError;
      } else {
        tmp = globalThis;
        _TypeError = TypeError;
        self2 = this;
        str = "Please use the \"new\" operator, this DOM object constructor cannot be called as a function.";
        self3 = this;
        typeError = new TypeError("Please use the \"new\" operator, this DOM object constructor cannot be called as a function.");
        tmp3 = typeError;
        throw typeError;
      }
    }
    clone() {
      tmp = closure_1_10;
      response = { status: this.status, statusText: this.statusText, headers: null, url: null };
      headers = this.headers;
      _bodyInit = this._bodyInit;
      obj1 = Object.create(closure_1_5.prototype);
      closure_129_0 = headers;
      obj1.map = {};
      if (headers instanceof closure_1_5) {
        item = headers.forEach(function() { /* body not rendered: F10244 */ }, obj1);
      } else {
        tmp3 = globalThis;
        _Array = Array;
        if (Array.isArray(headers)) {
          item1 = headers.forEach(() => { /* body not rendered: F10245 */ }, obj1);
        } else if (headers) {
          _Object = Object;
          ownPropertyNames = Object.getOwnPropertyNames(headers);
          item2 = ownPropertyNames.forEach(() => { /* body not rendered: F10246 */ }, obj1);
        }
      }
      response.headers = obj1;
      response.url = this.url;
      obj2 = Object.create(tmp.prototype);
      tmpResult = tmp(_bodyInit, response);
      return obj2;
    }
    static error() {
      obj = Object.create(closure_1_10.prototype);
      tmp2 = closure_1_10(null, { status: 200, statusText: "" });
      obj.ok = false;
      obj.status = 0;
      obj.type = "error";
      return obj;
    }
    static redirect(arg0, arg1) {
      if (closure_1_11.indexOf(arg1) >= -1) {
        tmp6 = globalThis;
        _RangeError = RangeError;
        self = this;
        str = "Invalid status code";
        self2 = this;
        rangeError = new RangeError("Invalid status code");
        tmp8 = rangeError;
        throw rangeError;
      } else {
        tmp = arg0;
        tmp2 = closure_1_10;
        response = { status: null, headers: null };
        response.status = arg1;
        obj1 = { location: null };
        obj1.location = arg0;
        response.headers = obj1;
        obj3 = Object.create(closure_1_10.prototype);
        tmp4 = null;
        tmp5 = closure_1_10(null, response);
        return obj3;
      }
    }
  }
  closure_129_10 = Response;
  let _globalThis = typeof globalThis !== "undefined";
  if (typeof globalThis !== "undefined") {
    _globalThis = globalThis;
  }
  if (!_globalThis) {
    const _self = self;
    const tmp2 = typeof self !== "undefined";
    class Headers {
      constructor(arg0) {
        self = this;
        closure_129_0 = arg0;
        this.map = {};
        if (arg0 instanceof closure_1_5) {
          item = arg0.forEach(function() { /* body not rendered: F10244 */ }, self);
        } else {
          tmp = globalThis;
          _Array = Array;
          if (Array.isArray(arg0)) {
            item1 = arg0.forEach(() => { /* body not rendered: F10245 */ }, self);
          } else if (arg0) {
            _Object = Object;
            ownPropertyNames = Object.getOwnPropertyNames(arg0);
            item2 = ownPropertyNames.forEach(() => { /* body not rendered: F10246 */ }, self);
          }
        }
        return;
      }
      append(arg0, arg1) {
        str = arg0;
        if (typeof arg0 !== "string") {
          tmp7 = globalThis;
          _String = String;
          str = String(arg0);
        }
        obj = /[^a-z0-9\-#$%&'*+.^_`|~!]/i;
        if (!obj.test(str)) {
          str2 = "";
          if (str < "") {
            tmp = arg1;
            formatted = str.toLowerCase();
            StringResult = arg1;
            if (typeof arg1 !== "string") {
              tmp8 = globalThis;
              _String2 = String;
              StringResult = String(arg1);
            }
            self = this;
            tmp4 = this.map[formatted];
            text = StringResult;
            map = this.map;
            if (tmp4) {
              str3 = ", ";
              text = `${tmp4}, ${tmp3}`;
            }
            map[formatted] = text;
            return;
          }
        }
        typeError = new TypeError("Invalid character in header field name: \"" + str + "\"");
        throw typeError;
      }
      delete(arg0) {
        str = arg0;
        map = this.map;
        if (typeof arg0 !== "string") {
          tmp2 = globalThis;
          _String = String;
          str = String(arg0);
        }
        obj = /[^a-z0-9\-#$%&'*+.^_`|~!]/i;
        if (!obj.test(str)) {
          str2 = "";
          if (str < "") {
            delete map[str.toLowerCase(str)];
            return;
          }
        }
        typeError = new TypeError("Invalid character in header field name: \"" + str + "\"");
        throw typeError;
      }
      get(arg0) {
        str = arg0;
        if (typeof arg0 !== "string") {
          tmp4 = globalThis;
          _String = String;
          str = String(arg0);
        }
        obj = /[^a-z0-9\-#$%&'*+.^_`|~!]/i;
        if (!obj.test(str)) {
          str2 = "";
          if (str < "") {
            self = this;
            formatted = str.toLowerCase();
            tmp2 = null;
            if (this.has(formatted)) {
              tmp2 = self.map[formatted];
            }
            return tmp2;
          }
        }
        typeError = new TypeError("Invalid character in header field name: \"" + str + "\"");
        throw typeError;
      }
      has(arg0) {
        try {
          tmp = arg0;
          self = this;
          hasOwnProperty = this.map.hasOwnProperty;
        } catch (e) {
          str = arg0;
          if (typeof arg0 === "string") {
          } else {
            tmp6 = globalThis;
            _String = String;
            str = String(arg0);
          }
          obj = /[^a-z0-9\-#$%&'*+.^_`|~!]/i;
          if (obj.test(str)) {
          } else {
            str2 = "";
            if (str >= "") {
            } else {
              return hasOwnProperty(str.toLowerCase());
            }
          }
          tmp3 = globalThis;
          _TypeError = TypeError;
          str3 = "Invalid character in header field name: \"";
          self2 = this;
          str4 = "\"";
          self3 = this;
          typeError = new TypeError("Invalid character in header field name: \"" + str + "\"");
          tmp5 = typeError;
          throw typeError;
        }
        return;
      }
      set(arg0, arg1) {
        str = arg0;
        map = this.map;
        if (typeof arg0 !== "string") {
          tmp5 = globalThis;
          _String = String;
          str = String(arg0);
        }
        obj = /[^a-z0-9\-#$%&'*+.^_`|~!]/i;
        if (!obj.test(str)) {
          str2 = "";
          if (str < "") {
            tmp = arg1;
            StringResult = arg1;
            formatted = str.toLowerCase();
            if (typeof arg1 !== "string") {
              tmp6 = globalThis;
              _String2 = String;
              StringResult = String(arg1);
            }
            map[formatted] = StringResult;
            return;
          }
        }
        typeError = new TypeError("Invalid character in header field name: \"" + str + "\"");
        throw typeError;
      }
      forEach(arg0, arg1) {
        self = this;
        for (const key10005 in this.map) {
          map = self.map;
          tmp10 = key10005;
          if (!map.hasOwnProperty(key10005)) {
            continue;
          } else {
            call = arg0.call;
            tmp2 = self.map[key10005];
            if (tmp == call) {
              tmp9 = arg0(tmp2, key10005, self);
              continue;
            } else {
              tmp3 = arg0;
              tmp4 = arg1;
              tmp5 = tmp2;
              tmp6 = key10005;
              tmp7 = self;
              callResult = call(arg1, tmp2, tmp10, self);
              continue;
            }
            continue;
          }
          continue;
        }
        return;
      }
      keys() {
        items = [];
        closure_129_0 = items;
        item = this.forEach(function() { /* body not rendered: F10258 */ });
        closure_130_0 = items;
        obj = { next() { /* body not rendered: F10242 */ } };
        closure_130_1 = obj;
        if (closure_1_2.iterable) {
          tmp2 = globalThis;
          _Symbol = Symbol;
          obj[Symbol.iterator] = function() { /* body not rendered: F10243 */ };
        }
        return obj;
      }
      values() {
        items = [];
        closure_129_0 = items;
        item = this.forEach(() => { /* body not rendered: F10259 */ });
        closure_130_0 = items;
        obj = { next() { /* body not rendered: F10242 */ } };
        closure_130_1 = obj;
        if (closure_1_2.iterable) {
          tmp2 = globalThis;
          _Symbol = Symbol;
          obj[Symbol.iterator] = function() { /* body not rendered: F10243 */ };
        }
        return obj;
      }
      entries() {
        items = [];
        closure_129_0 = items;
        item = this.forEach(function() { /* body not rendered: F10260 */ });
        closure_130_0 = items;
        obj = { next() { /* body not rendered: F10242 */ } };
        closure_130_1 = obj;
        if (closure_1_2.iterable) {
          tmp2 = globalThis;
          _Symbol = Symbol;
          obj[Symbol.iterator] = function() { /* body not rendered: F10243 */ };
        }
        return obj;
      }
    }
    _globalThis = tmp2;
  }
  if (!_globalThis) {
    class Headers {
      constructor(arg0) {
        self = this;
        closure_129_0 = arg0;
        this.map = {};
        if (arg0 instanceof closure_1_5) {
          item = arg0.forEach(function() { /* body not rendered: F10244 */ }, self);
        } else {
          tmp = globalThis;
          _Array = Array;
          if (Array.isArray(arg0)) {
            item1 = arg0.forEach(() => { /* body not rendered: F10245 */ }, self);
          } else if (arg0) {
            _Object = Object;
            ownPropertyNames = Object.getOwnPropertyNames(arg0);
            item2 = ownPropertyNames.forEach(() => { /* body not rendered: F10246 */ }, self);
          }
        }
        return;
      }
      append(arg0, arg1) {
        str = arg0;
        if (typeof arg0 !== "string") {
          tmp7 = globalThis;
          _String = String;
          str = String(arg0);
        }
        obj = /[^a-z0-9\-#$%&'*+.^_`|~!]/i;
        if (!obj.test(str)) {
          str2 = "";
          if (str < "") {
            tmp = arg1;
            formatted = str.toLowerCase();
            StringResult = arg1;
            if (typeof arg1 !== "string") {
              tmp8 = globalThis;
              _String2 = String;
              StringResult = String(arg1);
            }
            self = this;
            tmp4 = this.map[formatted];
            text = StringResult;
            map = this.map;
            if (tmp4) {
              str3 = ", ";
              text = `${tmp4}, ${tmp3}`;
            }
            map[formatted] = text;
            return;
          }
        }
        typeError = new TypeError("Invalid character in header field name: \"" + str + "\"");
        throw typeError;
      }
      delete(arg0) {
        str = arg0;
        map = this.map;
        if (typeof arg0 !== "string") {
          tmp2 = globalThis;
          _String = String;
          str = String(arg0);
        }
        obj = /[^a-z0-9\-#$%&'*+.^_`|~!]/i;
        if (!obj.test(str)) {
          str2 = "";
          if (str < "") {
            delete map[str.toLowerCase(str)];
            return;
          }
        }
        typeError = new TypeError("Invalid character in header field name: \"" + str + "\"");
        throw typeError;
      }
      get(arg0) {
        str = arg0;
        if (typeof arg0 !== "string") {
          tmp4 = globalThis;
          _String = String;
          str = String(arg0);
        }
        obj = /[^a-z0-9\-#$%&'*+.^_`|~!]/i;
        if (!obj.test(str)) {
          str2 = "";
          if (str < "") {
            self = this;
            formatted = str.toLowerCase();
            tmp2 = null;
            if (this.has(formatted)) {
              tmp2 = self.map[formatted];
            }
            return tmp2;
          }
        }
        typeError = new TypeError("Invalid character in header field name: \"" + str + "\"");
        throw typeError;
      }
      has(arg0) {
        try {
          tmp = arg0;
          self = this;
          hasOwnProperty = this.map.hasOwnProperty;
        } catch (e) {
          str = arg0;
          if (typeof arg0 === "string") {
          } else {
            tmp6 = globalThis;
            _String = String;
            str = String(arg0);
          }
          obj = /[^a-z0-9\-#$%&'*+.^_`|~!]/i;
          if (obj.test(str)) {
          } else {
            str2 = "";
            if (str >= "") {
            } else {
              return hasOwnProperty(str.toLowerCase());
            }
          }
          tmp3 = globalThis;
          _TypeError = TypeError;
          str3 = "Invalid character in header field name: \"";
          self2 = this;
          str4 = "\"";
          self3 = this;
          typeError = new TypeError("Invalid character in header field name: \"" + str + "\"");
          tmp5 = typeError;
          throw typeError;
        }
        return;
      }
      set(arg0, arg1) {
        str = arg0;
        map = this.map;
        if (typeof arg0 !== "string") {
          tmp5 = globalThis;
          _String = String;
          str = String(arg0);
        }
        obj = /[^a-z0-9\-#$%&'*+.^_`|~!]/i;
        if (!obj.test(str)) {
          str2 = "";
          if (str < "") {
            tmp = arg1;
            StringResult = arg1;
            formatted = str.toLowerCase();
            if (typeof arg1 !== "string") {
              tmp6 = globalThis;
              _String2 = String;
              StringResult = String(arg1);
            }
            map[formatted] = StringResult;
            return;
          }
        }
        typeError = new TypeError("Invalid character in header field name: \"" + str + "\"");
        throw typeError;
      }
      forEach(arg0, arg1) {
        self = this;
        for (const key10005 in this.map) {
          map = self.map;
          tmp10 = key10005;
          if (!map.hasOwnProperty(key10005)) {
            continue;
          } else {
            call = arg0.call;
            tmp2 = self.map[key10005];
            if (tmp == call) {
              tmp9 = arg0(tmp2, key10005, self);
              continue;
            } else {
              tmp3 = arg0;
              tmp4 = arg1;
              tmp5 = tmp2;
              tmp6 = key10005;
              tmp7 = self;
              callResult = call(arg1, tmp2, tmp10, self);
              continue;
            }
            continue;
          }
          continue;
        }
        return;
      }
      keys() {
        items = [];
        closure_129_0 = items;
        item = this.forEach(function() { /* body not rendered: F10258 */ });
        closure_130_0 = items;
        obj = { next() { /* body not rendered: F10242 */ } };
        closure_130_1 = obj;
        if (closure_1_2.iterable) {
          tmp2 = globalThis;
          _Symbol = Symbol;
          obj[Symbol.iterator] = function() { /* body not rendered: F10243 */ };
        }
        return obj;
      }
      values() {
        items = [];
        closure_129_0 = items;
        item = this.forEach(() => { /* body not rendered: F10259 */ });
        closure_130_0 = items;
        obj = { next() { /* body not rendered: F10242 */ } };
        closure_130_1 = obj;
        if (closure_1_2.iterable) {
          tmp2 = globalThis;
          _Symbol = Symbol;
          obj[Symbol.iterator] = function() { /* body not rendered: F10243 */ };
        }
        return obj;
      }
      entries() {
        items = [];
        closure_129_0 = items;
        item = this.forEach(function() { /* body not rendered: F10260 */ });
        closure_130_0 = items;
        obj = { next() { /* body not rendered: F10242 */ } };
        closure_130_1 = obj;
        if (closure_1_2.iterable) {
          tmp2 = globalThis;
          _Symbol = Symbol;
          obj[Symbol.iterator] = function() { /* body not rendered: F10243 */ };
        }
        return obj;
      }
    }
  }
  if (!_globalThis) {
    _globalThis = {};
  }
  closure_129_1 = _globalThis;
  const obj1 = { searchParams: "URLSearchParams" in _globalThis, iterable: null, blob: null, formData: null, arrayBuffer: null };
  if ("Symbol" in _globalThis) {
    const _Symbol = Symbol;
    class Headers {
      constructor(arg0) {
        self = this;
        closure_129_0 = arg0;
        this.map = {};
        if (arg0 instanceof closure_1_5) {
          item = arg0.forEach(function() { /* body not rendered: F10244 */ }, self);
        } else {
          tmp = globalThis;
          _Array = Array;
          if (Array.isArray(arg0)) {
            item1 = arg0.forEach(() => { /* body not rendered: F10245 */ }, self);
          } else if (arg0) {
            _Object = Object;
            ownPropertyNames = Object.getOwnPropertyNames(arg0);
            item2 = ownPropertyNames.forEach(() => { /* body not rendered: F10246 */ }, self);
          }
        }
        return;
      }
      append(arg0, arg1) {
        str = arg0;
        if (typeof arg0 !== "string") {
          tmp7 = globalThis;
          _String = String;
          str = String(arg0);
        }
        obj = /[^a-z0-9\-#$%&'*+.^_`|~!]/i;
        if (!obj.test(str)) {
          str2 = "";
          if (str < "") {
            tmp = arg1;
            formatted = str.toLowerCase();
            StringResult = arg1;
            if (typeof arg1 !== "string") {
              tmp8 = globalThis;
              _String2 = String;
              StringResult = String(arg1);
            }
            self = this;
            tmp4 = this.map[formatted];
            text = StringResult;
            map = this.map;
            if (tmp4) {
              str3 = ", ";
              text = `${tmp4}, ${tmp3}`;
            }
            map[formatted] = text;
            return;
          }
        }
        typeError = new TypeError("Invalid character in header field name: \"" + str + "\"");
        throw typeError;
      }
      delete(arg0) {
        str = arg0;
        map = this.map;
        if (typeof arg0 !== "string") {
          tmp2 = globalThis;
          _String = String;
          str = String(arg0);
        }
        obj = /[^a-z0-9\-#$%&'*+.^_`|~!]/i;
        if (!obj.test(str)) {
          str2 = "";
          if (str < "") {
            delete map[str.toLowerCase(str)];
            return;
          }
        }
        typeError = new TypeError("Invalid character in header field name: \"" + str + "\"");
        throw typeError;
      }
      get(arg0) {
        str = arg0;
        if (typeof arg0 !== "string") {
          tmp4 = globalThis;
          _String = String;
          str = String(arg0);
        }
        obj = /[^a-z0-9\-#$%&'*+.^_`|~!]/i;
        if (!obj.test(str)) {
          str2 = "";
          if (str < "") {
            self = this;
            formatted = str.toLowerCase();
            tmp2 = null;
            if (this.has(formatted)) {
              tmp2 = self.map[formatted];
            }
            return tmp2;
          }
        }
        typeError = new TypeError("Invalid character in header field name: \"" + str + "\"");
        throw typeError;
      }
      has(arg0) {
        try {
          tmp = arg0;
          self = this;
          hasOwnProperty = this.map.hasOwnProperty;
        } catch (e) {
          str = arg0;
          if (typeof arg0 === "string") {
          } else {
            tmp6 = globalThis;
            _String = String;
            str = String(arg0);
          }
          obj = /[^a-z0-9\-#$%&'*+.^_`|~!]/i;
          if (obj.test(str)) {
          } else {
            str2 = "";
            if (str >= "") {
            } else {
              return hasOwnProperty(str.toLowerCase());
            }
          }
          tmp3 = globalThis;
          _TypeError = TypeError;
          str3 = "Invalid character in header field name: \"";
          self2 = this;
          str4 = "\"";
          self3 = this;
          typeError = new TypeError("Invalid character in header field name: \"" + str + "\"");
          tmp5 = typeError;
          throw typeError;
        }
        return;
      }
      set(arg0, arg1) {
        str = arg0;
        map = this.map;
        if (typeof arg0 !== "string") {
          tmp5 = globalThis;
          _String = String;
          str = String(arg0);
        }
        obj = /[^a-z0-9\-#$%&'*+.^_`|~!]/i;
        if (!obj.test(str)) {
          str2 = "";
          if (str < "") {
            tmp = arg1;
            StringResult = arg1;
            formatted = str.toLowerCase();
            if (typeof arg1 !== "string") {
              tmp6 = globalThis;
              _String2 = String;
              StringResult = String(arg1);
            }
            map[formatted] = StringResult;
            return;
          }
        }
        typeError = new TypeError("Invalid character in header field name: \"" + str + "\"");
        throw typeError;
      }
      forEach(arg0, arg1) {
        self = this;
        for (const key10005 in this.map) {
          map = self.map;
          tmp10 = key10005;
          if (!map.hasOwnProperty(key10005)) {
            continue;
          } else {
            call = arg0.call;
            tmp2 = self.map[key10005];
            if (tmp == call) {
              tmp9 = arg0(tmp2, key10005, self);
              continue;
            } else {
              tmp3 = arg0;
              tmp4 = arg1;
              tmp5 = tmp2;
              tmp6 = key10005;
              tmp7 = self;
              callResult = call(arg1, tmp2, tmp10, self);
              continue;
            }
            continue;
          }
          continue;
        }
        return;
      }
      keys() {
        items = [];
        closure_129_0 = items;
        item = this.forEach(function() { /* body not rendered: F10258 */ });
        closure_130_0 = items;
        obj = { next() { /* body not rendered: F10242 */ } };
        closure_130_1 = obj;
        if (closure_1_2.iterable) {
          tmp2 = globalThis;
          _Symbol = Symbol;
          obj[Symbol.iterator] = function() { /* body not rendered: F10243 */ };
        }
        return obj;
      }
      values() {
        items = [];
        closure_129_0 = items;
        item = this.forEach(() => { /* body not rendered: F10259 */ });
        closure_130_0 = items;
        obj = { next() { /* body not rendered: F10242 */ } };
        closure_130_1 = obj;
        if (closure_1_2.iterable) {
          tmp2 = globalThis;
          _Symbol = Symbol;
          obj[Symbol.iterator] = function() { /* body not rendered: F10243 */ };
        }
        return obj;
      }
      entries() {
        items = [];
        closure_129_0 = items;
        item = this.forEach(function() { /* body not rendered: F10260 */ });
        closure_130_0 = items;
        obj = { next() { /* body not rendered: F10242 */ } };
        closure_130_1 = obj;
        if (closure_1_2.iterable) {
          tmp2 = globalThis;
          _Symbol = Symbol;
          obj[Symbol.iterator] = function() { /* body not rendered: F10243 */ };
        }
        return obj;
      }
    }
  }
  obj1.iterable = "Symbol" in _globalThis;
  let tmp5 = "FileReader" in _globalThis;
  if (tmp5) {
    tmp5 = "Blob" in _globalThis;
  }
  if (tmp5) {
    tmp5 = (function() { /* body not rendered: F7937 */ })();
  }
  obj1.blob = tmp5;
  obj1.formData = "FormData" in _globalThis;
  obj1.arrayBuffer = "ArrayBuffer" in _globalThis;
  closure_129_2 = obj1;
  if (obj1.arrayBuffer) {
    closure_129_3 = ["[object Int8Array]", "[object Uint8Array]", "[object Uint8ClampedArray]", "[object Int16Array]", "[object Uint16Array]", "[object Int32Array]", "[object Uint32Array]", "[object Float32Array]", "[object Float64Array]"];
    const _ArrayBuffer = ArrayBuffer;
    class Headers {
      constructor(arg0) {
        self = this;
        closure_129_0 = arg0;
        this.map = {};
        if (arg0 instanceof closure_1_5) {
          item = arg0.forEach(function() { /* body not rendered: F10244 */ }, self);
        } else {
          tmp = globalThis;
          _Array = Array;
          if (Array.isArray(arg0)) {
            item1 = arg0.forEach(() => { /* body not rendered: F10245 */ }, self);
          } else if (arg0) {
            _Object = Object;
            ownPropertyNames = Object.getOwnPropertyNames(arg0);
            item2 = ownPropertyNames.forEach(() => { /* body not rendered: F10246 */ }, self);
          }
        }
        return;
      }
      append(arg0, arg1) {
        str = arg0;
        if (typeof arg0 !== "string") {
          tmp7 = globalThis;
          _String = String;
          str = String(arg0);
        }
        obj = /[^a-z0-9\-#$%&'*+.^_`|~!]/i;
        if (!obj.test(str)) {
          str2 = "";
          if (str < "") {
            tmp = arg1;
            formatted = str.toLowerCase();
            StringResult = arg1;
            if (typeof arg1 !== "string") {
              tmp8 = globalThis;
              _String2 = String;
              StringResult = String(arg1);
            }
            self = this;
            tmp4 = this.map[formatted];
            text = StringResult;
            map = this.map;
            if (tmp4) {
              str3 = ", ";
              text = `${tmp4}, ${tmp3}`;
            }
            map[formatted] = text;
            return;
          }
        }
        typeError = new TypeError("Invalid character in header field name: \"" + str + "\"");
        throw typeError;
      }
      delete(arg0) {
        str = arg0;
        map = this.map;
        if (typeof arg0 !== "string") {
          tmp2 = globalThis;
          _String = String;
          str = String(arg0);
        }
        obj = /[^a-z0-9\-#$%&'*+.^_`|~!]/i;
        if (!obj.test(str)) {
          str2 = "";
          if (str < "") {
            delete map[str.toLowerCase(str)];
            return;
          }
        }
        typeError = new TypeError("Invalid character in header field name: \"" + str + "\"");
        throw typeError;
      }
      get(arg0) {
        str = arg0;
        if (typeof arg0 !== "string") {
          tmp4 = globalThis;
          _String = String;
          str = String(arg0);
        }
        obj = /[^a-z0-9\-#$%&'*+.^_`|~!]/i;
        if (!obj.test(str)) {
          str2 = "";
          if (str < "") {
            self = this;
            formatted = str.toLowerCase();
            tmp2 = null;
            if (this.has(formatted)) {
              tmp2 = self.map[formatted];
            }
            return tmp2;
          }
        }
        typeError = new TypeError("Invalid character in header field name: \"" + str + "\"");
        throw typeError;
      }
      has(arg0) {
        try {
          tmp = arg0;
          self = this;
          hasOwnProperty = this.map.hasOwnProperty;
        } catch (e) {
          str = arg0;
          if (typeof arg0 === "string") {
          } else {
            tmp6 = globalThis;
            _String = String;
            str = String(arg0);
          }
          obj = /[^a-z0-9\-#$%&'*+.^_`|~!]/i;
          if (obj.test(str)) {
          } else {
            str2 = "";
            if (str >= "") {
            } else {
              return hasOwnProperty(str.toLowerCase());
            }
          }
          tmp3 = globalThis;
          _TypeError = TypeError;
          str3 = "Invalid character in header field name: \"";
          self2 = this;
          str4 = "\"";
          self3 = this;
          typeError = new TypeError("Invalid character in header field name: \"" + str + "\"");
          tmp5 = typeError;
          throw typeError;
        }
        return;
      }
      set(arg0, arg1) {
        str = arg0;
        map = this.map;
        if (typeof arg0 !== "string") {
          tmp5 = globalThis;
          _String = String;
          str = String(arg0);
        }
        obj = /[^a-z0-9\-#$%&'*+.^_`|~!]/i;
        if (!obj.test(str)) {
          str2 = "";
          if (str < "") {
            tmp = arg1;
            StringResult = arg1;
            formatted = str.toLowerCase();
            if (typeof arg1 !== "string") {
              tmp6 = globalThis;
              _String2 = String;
              StringResult = String(arg1);
            }
            map[formatted] = StringResult;
            return;
          }
        }
        typeError = new TypeError("Invalid character in header field name: \"" + str + "\"");
        throw typeError;
      }
      forEach(arg0, arg1) {
        self = this;
        for (const key10005 in this.map) {
          map = self.map;
          tmp10 = key10005;
          if (!map.hasOwnProperty(key10005)) {
            continue;
          } else {
            call = arg0.call;
            tmp2 = self.map[key10005];
            if (tmp == call) {
              tmp9 = arg0(tmp2, key10005, self);
              continue;
            } else {
              tmp3 = arg0;
              tmp4 = arg1;
              tmp5 = tmp2;
              tmp6 = key10005;
              tmp7 = self;
              callResult = call(arg1, tmp2, tmp10, self);
              continue;
            }
            continue;
          }
          continue;
        }
        return;
      }
      keys() {
        items = [];
        closure_129_0 = items;
        item = this.forEach(function() { /* body not rendered: F10258 */ });
        closure_130_0 = items;
        obj = { next() { /* body not rendered: F10242 */ } };
        closure_130_1 = obj;
        if (closure_1_2.iterable) {
          tmp2 = globalThis;
          _Symbol = Symbol;
          obj[Symbol.iterator] = function() { /* body not rendered: F10243 */ };
        }
        return obj;
      }
      values() {
        items = [];
        closure_129_0 = items;
        item = this.forEach(() => { /* body not rendered: F10259 */ });
        closure_130_0 = items;
        obj = { next() { /* body not rendered: F10242 */ } };
        closure_130_1 = obj;
        if (closure_1_2.iterable) {
          tmp2 = globalThis;
          _Symbol = Symbol;
          obj[Symbol.iterator] = function() { /* body not rendered: F10243 */ };
        }
        return obj;
      }
      entries() {
        items = [];
        closure_129_0 = items;
        item = this.forEach(function() { /* body not rendered: F10260 */ });
        closure_130_0 = items;
        obj = { next() { /* body not rendered: F10242 */ } };
        closure_130_1 = obj;
        if (closure_1_2.iterable) {
          tmp2 = globalThis;
          _Symbol = Symbol;
          obj[Symbol.iterator] = function() { /* body not rendered: F10243 */ };
        }
        return obj;
      }
    }
    closure_129_4 = tmp6;
  }
  if (obj1.iterable) {
    const _Symbol2 = Symbol;
    Headers.prototype[Symbol.iterator] = Headers.prototype.entries;
  }
  class Body {
    constructor() {
      self = this;
      this.bodyUsed = false;
      this._initBody = function _initBody() { /* body not rendered: F10248 */ };
      tmp = closure_1_2;
      if (closure_1_2.blob) {
        self.blob = function blob() { /* body not rendered: F10249 */ };
      }
      self.arrayBuffer = function arrayBuffer() { /* body not rendered: F10250 */ };
      self.text = function text() { /* body not rendered: F10251 */ };
      if (tmp.formData) {
        self.formData = function formData() { /* body not rendered: F10252 */ };
      }
      self.json = function json() { /* body not rendered: F10253 */ };
      return self;
    }
  }
  closure_129_7 = ["CONNECT", "DELETE", "GET", "HEAD", "OPTIONS", "PATCH", "POST", "PUT", "TRACE"];
  const call = Body.call;
  const prototype = Request.prototype;
  if (tmp == call) {
    Body();
  } else {
    call(prototype);
  }
  const call2 = Body.call;
  const prototype2 = Response.prototype;
  if (tmp == call2) {
    Body();
  } else {
    call2(prototype2);
  }
  closure_129_11 = [301, 302, 303, 307, 308];
  arg0.DOMException = _globalThis.DOMException;
  const dOMException = new arg0.DOMException();
  while (true) {
    function fetch() { /* body not rendered: F7936 */ }
    let flag = true;
    class Headers {
      constructor(arg0) {
        self = this;
        closure_129_0 = arg0;
        this.map = {};
        if (arg0 instanceof closure_1_5) {
          item = arg0.forEach(function() { /* body not rendered: F10244 */ }, self);
        } else {
          tmp = globalThis;
          _Array = Array;
          if (Array.isArray(arg0)) {
            item1 = arg0.forEach(() => { /* body not rendered: F10245 */ }, self);
          } else if (arg0) {
            _Object = Object;
            ownPropertyNames = Object.getOwnPropertyNames(arg0);
            item2 = ownPropertyNames.forEach(() => { /* body not rendered: F10246 */ }, self);
          }
        }
        return;
      }
      append(arg0, arg1) {
        str = arg0;
        if (typeof arg0 !== "string") {
          tmp7 = globalThis;
          _String = String;
          str = String(arg0);
        }
        obj = /[^a-z0-9\-#$%&'*+.^_`|~!]/i;
        if (!obj.test(str)) {
          str2 = "";
          if (str < "") {
            tmp = arg1;
            formatted = str.toLowerCase();
            StringResult = arg1;
            if (typeof arg1 !== "string") {
              tmp8 = globalThis;
              _String2 = String;
              StringResult = String(arg1);
            }
            self = this;
            tmp4 = this.map[formatted];
            text = StringResult;
            map = this.map;
            if (tmp4) {
              str3 = ", ";
              text = `${tmp4}, ${tmp3}`;
            }
            map[formatted] = text;
            return;
          }
        }
        typeError = new TypeError("Invalid character in header field name: \"" + str + "\"");
        throw typeError;
      }
      delete(arg0) {
        str = arg0;
        map = this.map;
        if (typeof arg0 !== "string") {
          tmp2 = globalThis;
          _String = String;
          str = String(arg0);
        }
        obj = /[^a-z0-9\-#$%&'*+.^_`|~!]/i;
        if (!obj.test(str)) {
          str2 = "";
          if (str < "") {
            delete map[str.toLowerCase(str)];
            return;
          }
        }
        typeError = new TypeError("Invalid character in header field name: \"" + str + "\"");
        throw typeError;
      }
      get(arg0) {
        str = arg0;
        if (typeof arg0 !== "string") {
          tmp4 = globalThis;
          _String = String;
          str = String(arg0);
        }
        obj = /[^a-z0-9\-#$%&'*+.^_`|~!]/i;
        if (!obj.test(str)) {
          str2 = "";
          if (str < "") {
            self = this;
            formatted = str.toLowerCase();
            tmp2 = null;
            if (this.has(formatted)) {
              tmp2 = self.map[formatted];
            }
            return tmp2;
          }
        }
        typeError = new TypeError("Invalid character in header field name: \"" + str + "\"");
        throw typeError;
      }
      has(arg0) {
        try {
          tmp = arg0;
          self = this;
          hasOwnProperty = this.map.hasOwnProperty;
        } catch (e) {
          str = arg0;
          if (typeof arg0 === "string") {
          } else {
            tmp6 = globalThis;
            _String = String;
            str = String(arg0);
          }
          obj = /[^a-z0-9\-#$%&'*+.^_`|~!]/i;
          if (obj.test(str)) {
          } else {
            str2 = "";
            if (str >= "") {
            } else {
              return hasOwnProperty(str.toLowerCase());
            }
          }
          tmp3 = globalThis;
          _TypeError = TypeError;
          str3 = "Invalid character in header field name: \"";
          self2 = this;
          str4 = "\"";
          self3 = this;
          typeError = new TypeError("Invalid character in header field name: \"" + str + "\"");
          tmp5 = typeError;
          throw typeError;
        }
        return;
      }
      set(arg0, arg1) {
        str = arg0;
        map = this.map;
        if (typeof arg0 !== "string") {
          tmp5 = globalThis;
          _String = String;
          str = String(arg0);
        }
        obj = /[^a-z0-9\-#$%&'*+.^_`|~!]/i;
        if (!obj.test(str)) {
          str2 = "";
          if (str < "") {
            tmp = arg1;
            StringResult = arg1;
            formatted = str.toLowerCase();
            if (typeof arg1 !== "string") {
              tmp6 = globalThis;
              _String2 = String;
              StringResult = String(arg1);
            }
            map[formatted] = StringResult;
            return;
          }
        }
        typeError = new TypeError("Invalid character in header field name: \"" + str + "\"");
        throw typeError;
      }
      forEach(arg0, arg1) {
        self = this;
        for (const key10005 in this.map) {
          map = self.map;
          tmp10 = key10005;
          if (!map.hasOwnProperty(key10005)) {
            continue;
          } else {
            call = arg0.call;
            tmp2 = self.map[key10005];
            if (tmp == call) {
              tmp9 = arg0(tmp2, key10005, self);
              continue;
            } else {
              tmp3 = arg0;
              tmp4 = arg1;
              tmp5 = tmp2;
              tmp6 = key10005;
              tmp7 = self;
              callResult = call(arg1, tmp2, tmp10, self);
              continue;
            }
            continue;
          }
          continue;
        }
        return;
      }
      keys() {
        items = [];
        closure_129_0 = items;
        item = this.forEach(function() { /* body not rendered: F10258 */ });
        closure_130_0 = items;
        obj = { next() { /* body not rendered: F10242 */ } };
        closure_130_1 = obj;
        if (closure_1_2.iterable) {
          tmp2 = globalThis;
          _Symbol = Symbol;
          obj[Symbol.iterator] = function() { /* body not rendered: F10243 */ };
        }
        return obj;
      }
      values() {
        items = [];
        closure_129_0 = items;
        item = this.forEach(() => { /* body not rendered: F10259 */ });
        closure_130_0 = items;
        obj = { next() { /* body not rendered: F10242 */ } };
        closure_130_1 = obj;
        if (closure_1_2.iterable) {
          tmp2 = globalThis;
          _Symbol = Symbol;
          obj[Symbol.iterator] = function() { /* body not rendered: F10243 */ };
        }
        return obj;
      }
      entries() {
        items = [];
        closure_129_0 = items;
        item = this.forEach(function() { /* body not rendered: F10260 */ });
        closure_130_0 = items;
        obj = { next() { /* body not rendered: F10242 */ } };
        closure_130_1 = obj;
        if (closure_1_2.iterable) {
          tmp2 = globalThis;
          _Symbol = Symbol;
          obj[Symbol.iterator] = function() { /* body not rendered: F10243 */ };
        }
        return obj;
      }
    }
    if (_globalThis.fetch) {
      break;
    } else {
      _globalThis.fetch = fetch;
      _globalThis.Headers = Headers;
      class Headers {
        constructor(arg0) {
          self = this;
          closure_129_0 = arg0;
          this.map = {};
          if (arg0 instanceof closure_1_5) {
            item = arg0.forEach(function() { /* body not rendered: F10244 */ }, self);
          } else {
            tmp = globalThis;
            _Array = Array;
            if (Array.isArray(arg0)) {
              item1 = arg0.forEach(() => { /* body not rendered: F10245 */ }, self);
            } else if (arg0) {
              _Object = Object;
              ownPropertyNames = Object.getOwnPropertyNames(arg0);
              item2 = ownPropertyNames.forEach(() => { /* body not rendered: F10246 */ }, self);
            }
          }
          return;
        }
        append(arg0, arg1) {
          str = arg0;
          if (typeof arg0 !== "string") {
            tmp7 = globalThis;
            _String = String;
            str = String(arg0);
          }
          obj = /[^a-z0-9\-#$%&'*+.^_`|~!]/i;
          if (!obj.test(str)) {
            str2 = "";
            if (str < "") {
              tmp = arg1;
              formatted = str.toLowerCase();
              StringResult = arg1;
              if (typeof arg1 !== "string") {
                tmp8 = globalThis;
                _String2 = String;
                StringResult = String(arg1);
              }
              self = this;
              tmp4 = this.map[formatted];
              text = StringResult;
              map = this.map;
              if (tmp4) {
                str3 = ", ";
                text = `${tmp4}, ${tmp3}`;
              }
              map[formatted] = text;
              return;
            }
          }
          typeError = new TypeError("Invalid character in header field name: \"" + str + "\"");
          throw typeError;
        }
        delete(arg0) {
          str = arg0;
          map = this.map;
          if (typeof arg0 !== "string") {
            tmp2 = globalThis;
            _String = String;
            str = String(arg0);
          }
          obj = /[^a-z0-9\-#$%&'*+.^_`|~!]/i;
          if (!obj.test(str)) {
            str2 = "";
            if (str < "") {
              delete map[str.toLowerCase(str)];
              return;
            }
          }
          typeError = new TypeError("Invalid character in header field name: \"" + str + "\"");
          throw typeError;
        }
        get(arg0) {
          str = arg0;
          if (typeof arg0 !== "string") {
            tmp4 = globalThis;
            _String = String;
            str = String(arg0);
          }
          obj = /[^a-z0-9\-#$%&'*+.^_`|~!]/i;
          if (!obj.test(str)) {
            str2 = "";
            if (str < "") {
              self = this;
              formatted = str.toLowerCase();
              tmp2 = null;
              if (this.has(formatted)) {
                tmp2 = self.map[formatted];
              }
              return tmp2;
            }
          }
          typeError = new TypeError("Invalid character in header field name: \"" + str + "\"");
          throw typeError;
        }
        has(arg0) {
          try {
            tmp = arg0;
            self = this;
            hasOwnProperty = this.map.hasOwnProperty;
          } catch (e) {
            str = arg0;
            if (typeof arg0 === "string") {
            } else {
              tmp6 = globalThis;
              _String = String;
              str = String(arg0);
            }
            obj = /[^a-z0-9\-#$%&'*+.^_`|~!]/i;
            if (obj.test(str)) {
            } else {
              str2 = "";
              if (str >= "") {
              } else {
                return hasOwnProperty(str.toLowerCase());
              }
            }
            tmp3 = globalThis;
            _TypeError = TypeError;
            str3 = "Invalid character in header field name: \"";
            self2 = this;
            str4 = "\"";
            self3 = this;
            typeError = new TypeError("Invalid character in header field name: \"" + str + "\"");
            tmp5 = typeError;
            throw typeError;
          }
          return;
        }
        set(arg0, arg1) {
          str = arg0;
          map = this.map;
          if (typeof arg0 !== "string") {
            tmp5 = globalThis;
            _String = String;
            str = String(arg0);
          }
          obj = /[^a-z0-9\-#$%&'*+.^_`|~!]/i;
          if (!obj.test(str)) {
            str2 = "";
            if (str < "") {
              tmp = arg1;
              StringResult = arg1;
              formatted = str.toLowerCase();
              if (typeof arg1 !== "string") {
                tmp6 = globalThis;
                _String2 = String;
                StringResult = String(arg1);
              }
              map[formatted] = StringResult;
              return;
            }
          }
          typeError = new TypeError("Invalid character in header field name: \"" + str + "\"");
          throw typeError;
        }
        forEach(arg0, arg1) {
          self = this;
          for (const key10005 in this.map) {
            map = self.map;
            tmp10 = key10005;
            if (!map.hasOwnProperty(key10005)) {
              continue;
            } else {
              call = arg0.call;
              tmp2 = self.map[key10005];
              if (tmp == call) {
                tmp9 = arg0(tmp2, key10005, self);
                continue;
              } else {
                tmp3 = arg0;
                tmp4 = arg1;
                tmp5 = tmp2;
                tmp6 = key10005;
                tmp7 = self;
                callResult = call(arg1, tmp2, tmp10, self);
                continue;
              }
              continue;
            }
            continue;
          }
          return;
        }
        keys() {
          items = [];
          closure_129_0 = items;
          item = this.forEach(function() { /* body not rendered: F10258 */ });
          closure_130_0 = items;
          obj = { next() { /* body not rendered: F10242 */ } };
          closure_130_1 = obj;
          if (closure_1_2.iterable) {
            tmp2 = globalThis;
            _Symbol = Symbol;
            obj[Symbol.iterator] = function() { /* body not rendered: F10243 */ };
          }
          return obj;
        }
        values() {
          items = [];
          closure_129_0 = items;
          item = this.forEach(() => { /* body not rendered: F10259 */ });
          closure_130_0 = items;
          obj = { next() { /* body not rendered: F10242 */ } };
          closure_130_1 = obj;
          if (closure_1_2.iterable) {
            tmp2 = globalThis;
            _Symbol = Symbol;
            obj[Symbol.iterator] = function() { /* body not rendered: F10243 */ };
          }
          return obj;
        }
        entries() {
          items = [];
          closure_129_0 = items;
          item = this.forEach(function() { /* body not rendered: F10260 */ });
          closure_130_0 = items;
          obj = { next() { /* body not rendered: F10242 */ } };
          closure_130_1 = obj;
          if (closure_1_2.iterable) {
            tmp2 = globalThis;
            _Symbol = Symbol;
            obj[Symbol.iterator] = function() { /* body not rendered: F10243 */ };
          }
          return obj;
        }
      }
      _globalThis.Response = Response;
      break;
    }
    arg0.Headers = Headers;
    arg0.Request = Request;
    class Request {
      constructor(arg0, arg1) {
        self = this;
        if (this instanceof closure_1_8) {
          request = arg1 || {};
          tmp5 = arg0;
          body = request.body;
          if (arg0 instanceof tmp) {
            if (arg0.bodyUsed) {
              tmp37 = globalThis;
              _TypeError3 = TypeError;
              self12 = this;
              str14 = "Already read";
              self13 = this;
              typeError = new TypeError("Already read");
              tmp39 = typeError;
              throw typeError;
            } else {
              ({ url: self.url, credentials: self.credentials } = arg0);
              if (!request.headers) {
                tmp7 = closure_1_5;
                headers = arg0.headers;
                obj1 = Object.create(closure_1_5.prototype);
                closure_129_0 = headers;
                obj1.map = {};
                if (headers instanceof closure_1_5) {
                  item = headers.forEach(function() { /* body not rendered: F10244 */ }, obj1);
                } else {
                  tmp9 = globalThis;
                  _Array = Array;
                  if (Array.isArray(headers)) {
                    item1 = headers.forEach(() => { /* body not rendered: F10245 */ }, obj1);
                  } else if (headers) {
                    _Object = Object;
                    ownPropertyNames = Object.getOwnPropertyNames(headers);
                    item2 = ownPropertyNames.forEach(() => { /* body not rendered: F10246 */ }, obj1);
                  }
                }
                self.headers = obj1;
              }
              ({ method: self.method, mode: self.mode, signal: self.signal } = arg0);
              _bodyInit = body;
              if (!_bodyInit) {
                tmp13 = null;
                _bodyInit = body;
                if (arg0._bodyInit <= null) {
                  _bodyInit = arg0._bodyInit;
                  flag = true;
                  arg0.bodyUsed = true;
                }
              }
            }
          } else {
            tmp6 = globalThis;
            _String = String;
            self.url = String(arg0);
            _bodyInit = body;
          }
          self.credentials = request.credentials || self.credentials || "same-origin";
          if (request.headers) {
            tmp14 = closure_1_5;
            headers1 = request.headers;
            obj5 = Object.create(closure_1_5.prototype);
            closure_130_0 = headers1;
            obj5.map = {};
            if (headers1 instanceof closure_1_5) {
              item3 = headers1.forEach(function() { /* body not rendered: F10244 */ }, obj5);
            } else {
              tmp16 = globalThis;
              _Array2 = Array;
              if (Array.isArray(headers1)) {
                item4 = headers1.forEach(() => { /* body not rendered: F10245 */ }, obj5);
              } else if (headers1) {
                _Object2 = Object;
                ownPropertyNames1 = Object.getOwnPropertyNames(headers1);
                item5 = ownPropertyNames1.forEach(() => { /* body not rendered: F10246 */ }, obj5);
              }
            }
            self.headers = obj5;
          }
          str2 = request.method || self.method || "GET";
          formatted = str2.toUpperCase();
          tmp21 = closure_1_7;
          num = -1;
          if (closure_1_7.indexOf(formatted) > -1) {
            str2 = formatted;
          }
          self.method = str2;
          self.mode = request.mode || self.mode || null;
          tmp22 = request.signal || self.signal;
          if (!tmp22) {
            tmp23 = closure_1_1;
            str3 = "AbortController";
            signal = undefined;
            if ("AbortController" in closure_1_1) {
              tmp25 = globalThis;
              _AbortController = AbortController;
              self4 = this;
              self5 = this;
              abortController = new AbortController();
              tmp27 = abortController;
              signal = abortController.signal;
            }
            tmp22 = signal;
          }
          self.signal = tmp22;
          tmp28 = null;
          self.referrer = null;
          str4 = "GET";
          if (self.method >= "GET") {
            if (_bodyInit) {
              tmp34 = globalThis;
              _TypeError2 = TypeError;
              self10 = this;
              str13 = "Body not allowed for GET or HEAD requests";
              self11 = this;
              typeError1 = new TypeError("Body not allowed for GET or HEAD requests");
              tmp36 = typeError1;
              throw typeError1;
            }
          } else {
            str5 = "HEAD";
          }
          _initBodyResult = self._initBody(_bodyInit);
          if (self.method >= "GET") {
            str7 = "no-store";
            if (request.cache >= "no-store") {
              obj = /([?&])_=[^&]*/;
              str9 = self.url;
              if (obj.test(self.url)) {
                tmp32 = globalThis;
                _Date2 = Date;
                self8 = this;
                self9 = this;
                replace = str9.replace;
                date = new Date();
                tmp33 = date;
                str12 = "$1_=";
                self.url = replace(obj, `$1_=${obj4.getTime()}`);
              } else {
                obj2 = /\?/;
                str10 = "?";
                if (obj2.test(self.url)) {
                  str10 = "&";
                }
                tmp30 = globalThis;
                _Date = Date;
                self6 = this;
                self7 = this;
                date1 = new Date();
                tmp31 = date1;
                str11 = "_=";
                self.url = `${str9}${str10}_=${obj3.getTime()}`;
              }
            } else {
              str8 = "no-cache";
            }
          } else {
            str6 = "HEAD";
          }
          return;
        } else {
          tmp2 = globalThis;
          _TypeError = TypeError;
          self2 = this;
          str = "Please use the \"new\" operator, this DOM object constructor cannot be called as a function.";
          self3 = this;
          typeError2 = new TypeError("Please use the \"new\" operator, this DOM object constructor cannot be called as a function.");
          tmp4 = typeError2;
          throw typeError2;
        }
      }
      clone() {
        obj = { body: this._bodyInit };
        obj1 = Object.create(closure_1_8.prototype);
        tmp2 = closure_1_8(this, obj);
        return obj1;
      }
    }
    arg0.fetch = fetch;
    let _Object = Object;
    class Response {
      constructor(arg0, arg1) {
        self = this;
        if (this instanceof closure_1_10) {
          response = arg1 || {};
          str2 = "default";
          self.type = "default";
          num = 200;
          num2 = 200;
          if (response.status < undefined) {
            num2 = response.status;
          }
          self.status = num2;
          if (self.status >= 200) {
            num4 = 599;
            if (self.status <= 599) {
              tmp4 = self.status >= 200;
              if (tmp4) {
                num3 = 300;
                tmp4 = self.status < 300;
              }
              self.ok = tmp4;
              str3 = "";
              str4 = "";
              if (response.statusText < undefined) {
                str4 = `${response.statusText}`;
              }
              self.statusText = str4;
              tmp5 = closure_1_5;
              headers = response.headers;
              obj = Object.create(closure_1_5.prototype);
              closure_129_0 = headers;
              obj.map = {};
              if (headers instanceof closure_1_5) {
                item = headers.forEach(function() { /* body not rendered: F10244 */ }, obj);
              } else {
                tmp7 = globalThis;
                _Array = Array;
                if (Array.isArray(headers)) {
                  item1 = headers.forEach(() => { /* body not rendered: F10245 */ }, obj);
                } else if (headers) {
                  _Object = Object;
                  ownPropertyNames = Object.getOwnPropertyNames(headers);
                  item2 = ownPropertyNames.forEach(() => { /* body not rendered: F10246 */ }, obj);
                }
              }
              self.headers = obj;
              tmp11 = response.url || "";
              tmp12 = arg0;
              self.url = tmp11;
              _initBodyResult = self._initBody(arg0);
              return;
            }
          }
          tmp14 = globalThis;
          _RangeError = RangeError;
          self4 = this;
          str5 = "Failed to construct 'Response': The status provided (0) is outside the range [200, 599].";
          self5 = this;
          rangeError = new RangeError("Failed to construct 'Response': The status provided (0) is outside the range [200, 599].");
          tmp16 = rangeError;
          throw rangeError;
        } else {
          tmp = globalThis;
          _TypeError = TypeError;
          self2 = this;
          str = "Please use the \"new\" operator, this DOM object constructor cannot be called as a function.";
          self3 = this;
          typeError = new TypeError("Please use the \"new\" operator, this DOM object constructor cannot be called as a function.");
          tmp3 = typeError;
          throw typeError;
        }
      }
      clone() {
        tmp = closure_1_10;
        response = { status: this.status, statusText: this.statusText, headers: null, url: null };
        headers = this.headers;
        _bodyInit = this._bodyInit;
        obj1 = Object.create(closure_1_5.prototype);
        closure_129_0 = headers;
        obj1.map = {};
        if (headers instanceof closure_1_5) {
          item = headers.forEach(function() { /* body not rendered: F10244 */ }, obj1);
        } else {
          tmp3 = globalThis;
          _Array = Array;
          if (Array.isArray(headers)) {
            item1 = headers.forEach(() => { /* body not rendered: F10245 */ }, obj1);
          } else if (headers) {
            _Object = Object;
            ownPropertyNames = Object.getOwnPropertyNames(headers);
            item2 = ownPropertyNames.forEach(() => { /* body not rendered: F10246 */ }, obj1);
          }
        }
        response.headers = obj1;
        response.url = this.url;
        obj2 = Object.create(tmp.prototype);
        tmpResult = tmp(_bodyInit, response);
        return obj2;
      }
      static error() {
        obj = Object.create(closure_1_10.prototype);
        tmp2 = closure_1_10(null, { status: 200, statusText: "" });
        obj.ok = false;
        obj.status = 0;
        obj.type = "error";
        return obj;
      }
      static redirect(arg0, arg1) {
        if (closure_1_11.indexOf(arg1) >= -1) {
          tmp6 = globalThis;
          _RangeError = RangeError;
          self = this;
          str = "Invalid status code";
          self2 = this;
          rangeError = new RangeError("Invalid status code");
          tmp8 = rangeError;
          throw rangeError;
        } else {
          tmp = arg0;
          tmp2 = closure_1_10;
          response = { status: null, headers: null };
          response.status = arg1;
          obj1 = { location: null };
          obj1.location = arg0;
          response.headers = obj1;
          obj3 = Object.create(closure_1_10.prototype);
          tmp4 = null;
          tmp5 = closure_1_10(null, response);
          return obj3;
        }
      }
    }
  }
}
