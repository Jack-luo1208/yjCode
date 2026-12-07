module.exports = function f175(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  let tmp6;
  let tmp8;
  const obj = { enumerable: true, get() {

  return closure_15;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(32);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  closure_1 = require(174);
  const _module1 = require(31);
  if (!_module1) {
    const obj5 = { default: null };
    obj5.default = _module1;
    tmp6 = obj5;
  } else {
    tmp6 = _module1;
  }
  closure_2 = require(34);
  const _module2 = require(175);
  if (!_module2) {
    const obj6 = { default: null };
    obj6.default = _module2;
    tmp8 = obj6;
  } else {
    tmp8 = _module2;
  }
  closure_3 = tmp8;
  const _default = require(176).default;
  closure_4 = _default;
  closure_5 = require(181).default;
  closure_6 = require(185);
  closure_7 = require(22);
  if (_default.isAvailable) {
    _default.addNetworkingHandler();
  }
  closure_8 = 0;
  closure_9 = 1;
  closure_10 = 2;
  closure_11 = 3;
  closure_12 = 4;
  closure_13 = { arraybuffer: typeof global.ArrayBuffer === "function", blob: typeof global.Blob === "function", document: false, json: true, text: true, "": true };
  const _default2 = tmp6.default;
  class XMLHttpRequestEventTarget extends _default2 {
    constructor() {
      return Object.assign(this, new.target);
    }
  }
  const prototype = XMLHttpRequestEventTarget.prototype;
  Object.defineProperty(prototype, "onload", { get: function onload() {

  return closure_1.getEventHandlerAttribute(this, "load");

}, set: undefined });
  Object.defineProperty(prototype, "onload", { get: undefined, set: function onload() {
  var arg0;

  const result = closure_1.setEventHandlerAttribute(this, "load", arg0);

} });
  Object.defineProperty(prototype, "onloadstart", { get: function onloadstart() {

  return closure_1.getEventHandlerAttribute(this, "loadstart");

}, set: undefined });
  Object.defineProperty(prototype, "onloadstart", { get: undefined, set: function onloadstart() {
  var arg0;

  const result = closure_1.setEventHandlerAttribute(this, "loadstart", arg0);

} });
  Object.defineProperty(prototype, "onprogress", { get: function onprogress() {

  return closure_1.getEventHandlerAttribute(this, "progress");

}, set: undefined });
  Object.defineProperty(prototype, "onprogress", { get: undefined, set: function onprogress() {
  var arg0;

  const result = closure_1.setEventHandlerAttribute(this, "progress", arg0);

} });
  Object.defineProperty(prototype, "ontimeout", { get: function ontimeout() {

  return closure_1.getEventHandlerAttribute(this, "timeout");

}, set: undefined });
  Object.defineProperty(prototype, "ontimeout", { get: undefined, set: function ontimeout() {
  var arg0;

  const result = closure_1.setEventHandlerAttribute(this, "timeout", arg0);

} });
  Object.defineProperty(prototype, "onerror", { get: function onerror() {

  return closure_1.getEventHandlerAttribute(this, "error");

}, set: undefined });
  Object.defineProperty(prototype, "onerror", { get: undefined, set: function onerror() {
  var arg0;

  const result = closure_1.setEventHandlerAttribute(this, "error", arg0);

} });
  Object.defineProperty(prototype, "onabort", { get: function onabort() {

  return closure_1.getEventHandlerAttribute(this, "abort");

}, set: undefined });
  Object.defineProperty(prototype, "onabort", { get: undefined, set: function onabort() {
  var arg0;

  const result = closure_1.setEventHandlerAttribute(this, "abort", arg0);

} });
  Object.defineProperty(prototype, "onloadend", { get: function onloadend() {

  return closure_1.getEventHandlerAttribute(this, "loadend");

}, set: undefined });
  Object.defineProperty(prototype, "onloadend", { get: undefined, set: function onloadend() {
  var arg0;

  const result = closure_1.setEventHandlerAttribute(this, "loadend", arg0);

} });
  closure_17 = XMLHttpRequestEventTarget;
  closure_14 = XMLHttpRequestEventTarget;
  closure_16 = undefined;
  const _default3 = tmp6.default;
  class XMLHttpRequest extends _default3 {
    constructor() {
      try {
      } catch (e) {
        tmp3 = closure_1_19;
        self = this;
        tmp31 = new tmp3(new.target, this, tmp2, tmp3, tmp);
        tmp4 = tmp31;
        tmp5 = closure_1_8;
        tmp31.UNSENT = closure_1_8;
        tmp6 = closure_1_9;
        tmp31.OPENED = closure_1_9;
        tmp7 = closure_1_10;
        tmp31.HEADERS_RECEIVED = closure_1_10;
        tmp8 = closure_1_11;
        tmp31.LOADING = closure_1_11;
        tmp9 = closure_1_12;
        tmp31.DONE = closure_1_12;
        tmp31.readyState = closure_1_8;
        num = 0;
        tmp31.status = 0;
        tmp31.timeout = 0;
        flag = true;
        tmp31.withCredentials = true;
        tmp10 = closure_1_14;
        self2 = this;
        tmp31.upload = new closure_1_14();
        flag2 = false;
        tmp31._aborted = false;
        tmp31._hasError = false;
        tmp11 = null;
        tmp31._method = null;
        tmp31._perfKey = null;
        str = "";
        tmp31._response = "";
        tmp31._url = null;
        tmp31._timedOut = false;
        tmp31._incrementalEvents = false;
        tmp31._performanceLogger = null;
        _resetResult = tmp31._reset();
        return tmp31;
      }
      return;
    }
    static __setInterceptor_DO_NOT_USE(global) {
      closure_1_16._interceptor = global;
      return;
    }
    _reset() {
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
      _clearSubscriptionsResult = this._clearSubscriptions();
      this._timedOut = false;
      return;
    }
    __didCreateRequest(global) {
      self = this;
      this._requestId = global;
      if (closure_1_16._interceptor) {
        _interceptor = closure_1_16._interceptor;
        str = self._url;
        requestSent = _interceptor.requestSent;
        if (!str) {
          str = "";
        }
        tmp = self._method || "GET";
        tmp2 = _interceptor;
        tmp3 = global;
        tmp4 = str;
        tmp5 = tmp;
        sent = requestSent(global, str, tmp, self._headers);
      }
      return;
    }
    __didUploadProgress(global, require, importDefault) {
      self = this;
      if (global >= self._requestId) {
        tmp = require;
        tmp2 = importDefault;
        tmp3 = closure_1_2;
        tmp4 = closure_1_3;
        obj = { lengthComputable: true, loaded: null, total: null };
        obj.loaded = require;
        obj.total = importDefault;
        self2 = this;
        str = "progress";
        self3 = this;
        tmp5 = obj;
        dispatchTrustedEvent = closure_1_2.dispatchTrustedEvent;
        upload = self.upload;
        _default = new closure_1_3.default("progress", obj);
        tmp7 = _default;
        dispatchTrustedEventResult = dispatchTrustedEvent(upload, _default);
      }
      return;
    }
    __didReceiveResponse(global, require, importDefault, importAll) {
      self = this;
      if (global >= this._requestId) {
        _performanceLogger = self._performanceLogger;
        tmp11 = null;
        if (self._perfKey <= null) {
          if (_performanceLogger <= null) {
            stopTimespanResult = _performanceLogger.stopTimespan(self._perfKey);
          }
        }
        tmp2 = require;
        obj = importDefault;
        str = importAll;
        self.status = require;
        setResponseHeadersResult = self.setResponseHeaders(importDefault);
        setReadyStateResult = self.setReadyState(self.HEADERS_RECEIVED);
        if (!importAll) {
          str2 = "";
          if (str < "") {
            delete self["responseURL"];
          }
          if (closure_1_16._interceptor) {
            _interceptor = closure_1_16._interceptor;
            responseReceived = _interceptor.responseReceived;
            if (!str) {
              str = self._url;
            }
            if (!str) {
              str = "";
            }
            if (!obj) {
              obj = {};
            }
            tmp5 = _interceptor;
            tmp6 = global;
            tmp7 = str;
            tmp8 = require;
            tmp9 = obj;
            responseReceivedResult = responseReceived(global, str, require, obj);
          }
        }
        self.responseURL = str;
      }
      return;
    }
    __didReceiveData(global, require) {
      self = this;
      if (global < this._requestId) {
        return;
      } else {
        tmp = require;
        self._response = require;
        self._cachedResponse = undefined;
        setReadyStateResult = self.setReadyState(self.LOADING);
        if (closure_1_16._interceptor) {
          _interceptor = closure_1_16._interceptor;
          dataReceivedResult = _interceptor.dataReceived(global, require);
        }
        return;
      }
    }
    __didReceiveIncrementalData(global, require, importDefault, importAll) {
      self = this;
      if (global < this._requestId) {
        return;
      } else {
        tmp = require;
        if (self._response) {
          self._response = self._response + require;
        } else {
          self._response = require;
        }
        if (closure_1_16._interceptor) {
          _interceptor = closure_1_16._interceptor;
          dataReceivedResult = _interceptor.dataReceived(global, require);
        }
        tmp3 = importDefault;
        tmp4 = importAll;
        setReadyStateResult = self.setReadyState(self.LOADING);
        result = self.__didReceiveDataProgress(global, importDefault, importAll);
        return;
      }
    }
    __didReceiveDataProgress(global, require, importDefault) {
      if (global < this._requestId) {
        return;
      } else {
        tmp2 = require;
        tmp3 = importDefault;
        tmp4 = closure_1_2;
        tmp5 = closure_1_3;
        obj = { lengthComputable: null, loaded: null, total: null };
        num = 0;
        obj.lengthComputable = importDefault >= 0;
        obj.loaded = require;
        obj.total = importDefault;
        self = this;
        str = "progress";
        self2 = this;
        tmp6 = obj;
        dispatchTrustedEvent = closure_1_2.dispatchTrustedEvent;
        _default = new closure_1_3.default("progress", obj);
        tmp8 = _default;
        dispatchTrustedEventResult = dispatchTrustedEvent(tmp, _default);
        return;
      }
    }
    __didCompleteResponse(global, require, importDefault) {
      self = this;
      if (global >= this._requestId) {
        tmp8 = require;
        if (tmp8) {
          str = "";
          if (self._responseType >= "") {
            self._response = require;
          } else {
            str2 = "text";
          }
          tmp = importDefault;
          flag = true;
          self._hasError = true;
          if (importDefault) {
            self._timedOut = true;
          }
        }
        _clearSubscriptionsResult = self._clearSubscriptions();
        tmp3 = null;
        self._requestId = null;
        setReadyStateResult = self.setReadyState(self.DONE);
        tmp5 = closure_1_16;
        _interceptor = closure_1_16._interceptor;
        if (require) {
          if (_interceptor) {
            _interceptor3 = tmp5._interceptor;
            loadingFailedResult = _interceptor3.loadingFailed(global, require);
          }
        } else if (_interceptor) {
          _interceptor2 = tmp5._interceptor;
          loadingFinishedResult = _interceptor2.loadingFinished(global, self._response.length);
        }
      }
      return;
    }
    _clearSubscriptions() {
      _subscriptions = this._subscriptions;
      if (!_subscriptions) {
        _subscriptions = [];
      }
      item = _subscriptions.forEach(function() { /* body not rendered: F7908 */ });
      this._subscriptions = [];
      return;
    }
    getAllResponseHeaders() {
      if (this.responseHeaders) {
        responseHeaders = this.responseHeaders;
        tmp2 = globalThis;
        _Map = Map;
        self = this;
        self2 = this;
        map = new Map();
        tmp3 = map;
        _Object = Object;
        keys = Object.keys(responseHeaders);
        tmp5 = keys;
        iter = keys[Symbol.iterator]();
        str = ", ";
        tmp6 = keys;
        str2 = iter.next();
        tmp7 = iter;
        while (iter < undefined) {
          str4 = str2;
          tmp18 = responseHeaders[str2];
          formatted = str2.toLowerCase();
          tmp20 = formatted;
          value = map.get(formatted);
          tmp22 = value;
          if (tmp22) {
            tmp12 = value;
            tmp13 = tmp18;
            tmp22.headerValue = `${tmp22.headerValue}, ${tmp18}`;
            tmp14 = formatted;
            result = map.set(tmp20, tmp22);
          } else {
            tmp8 = formatted;
            obj1 = { lowerHeaderName: null, upperHeaderName: null, headerValue: null };
            obj1.lowerHeaderName = tmp20;
            tmp9 = str2;
            set = map.set;
            obj1.upperHeaderName = str4.toUpperCase();
            tmp10 = tmp18;
            obj1.headerValue = tmp18;
            result1 = set(tmp20, obj1);
          }
          continue;
        }
        items = [];
        num = 0;
        tmp16 = items;
        applyArgumentsResult = HermesBuiltin.applyArguments(map.values(), 0);
        sorted = items.sort(function() { /* body not rendered: F7909 */ });
        mapped = sorted.map(() => { /* body not rendered: F7910 */ });
        str3 = "\r\n";
        return mapped.join("\r\n") + "\r\n";
      } else {
        tmp = null;
        return null;
      }
    }
    getResponseHeader(global) {
      tmp = this._lowerCaseResponseHeaders[global.toLowerCase(global)];
      tmp2 = null;
      if (tmp < undefined) {
        tmp2 = tmp;
      }
      return tmp2;
    }
    setRequestHeader(global, require) {
      self = this;
      if (this.readyState < this.OPENED) {
        tmp9 = globalThis;
        _Error = Error;
        self2 = this;
        str2 = "Request has not been opened";
        self3 = this;
        error = new Error("Request has not been opened");
        tmp11 = error;
        throw error;
      } else {
        tmp = global;
        tmp2 = require;
        formatted = global.toLowerCase();
        tmp4 = self._headers[formatted];
        _headers = self._headers;
        if (tmp4 < undefined) {
          str = ", ";
          tmp8 = globalThis;
          _String2 = String;
          text = `${tmp4}, `;
          text1 = `${tmp4}, ${String(require)}`;
        } else {
          tmp5 = globalThis;
          _String = String;
          text1 = String(require);
        }
        _headers[formatted] = text1;
        return;
      }
    }
    setTrackingName(global) {
      this._trackingName = global;
      return this;
    }
    setPerformanceLogger(global) {
      this._performanceLogger = global;
      return this;
    }
    open(global, require, importDefault) {
      self = this;
      if (this.readyState < this.UNSENT) {
        tmp10 = globalThis;
        _Error3 = Error;
        self6 = this;
        str3 = "Cannot open, already sending";
        self7 = this;
        error = new Error("Cannot open, already sending");
        tmp12 = error;
        throw error;
      } else {
        tmp13 = importDefault;
        if (importDefault < undefined) {
          if (!importDefault) {
            tmp = globalThis;
            _Error = Error;
            self2 = this;
            str = "Synchronous http requests are not supported";
            self3 = this;
            error1 = new Error("Synchronous http requests are not supported");
            tmp3 = error1;
            throw error1;
          }
        }
        tmp4 = require;
        if (tmp4) {
          tmp8 = global;
          self._method = global.toUpperCase();
          self._url = require;
          flag = false;
          self._aborted = false;
          setReadyStateResult = self.setReadyState(self.OPENED);
          return;
        } else {
          tmp5 = globalThis;
          _Error2 = Error;
          self4 = this;
          str2 = "Cannot load an empty url";
          self5 = this;
          error2 = new Error("Cannot load an empty url");
          tmp7 = error2;
          throw error2;
        }
      }
    }
    send(global) {
      self = this;
      closure_129_0 = this;
      if (this.readyState < this.OPENED) {
        tmp25 = globalThis;
        _Error2 = Error;
        self4 = this;
        str14 = "Request has not been opened";
        self5 = this;
        error = new Error("Request has not been opened");
        tmp27 = error;
        throw error;
      } else if (self._sent) {
        tmp22 = globalThis;
        _Error = Error;
        self2 = this;
        str13 = "Request has already been sent";
        self3 = this;
        error1 = new Error("Request has already been sent");
        tmp24 = error1;
        throw error1;
      } else {
        flag = true;
        self._sent = true;
        tmp = self._incrementalEvents || self.onreadystatechange || self.onprogress;
        _subscriptions = self._subscriptions;
        tmp2 = closure_1_5;
        str = "didSendNetworkData";
        arr1 = _subscriptions.push(closure_1_5.addListener("didSendNetworkData", function() {
  var arg0;

  const __didUploadProgress = closure_0.__didUploadProgress;
  const items = [];
  HermesBuiltin.applyArguments(arg0, 0);
  return HermesBuiltin.applyWithNewTarget(items, closure_0);

}));
        _subscriptions1 = self._subscriptions;
        str2 = "didReceiveNetworkResponse";
        arr7 = _subscriptions1.push(closure_1_5.addListener("didReceiveNetworkResponse", () => {
  var arg0;

  const __didReceiveResponse = closure_0.__didReceiveResponse;
  const items = [];
  HermesBuiltin.applyArguments(arg0, 0);
  return HermesBuiltin.applyWithNewTarget(items, closure_0);

}));
        _subscriptions2 = self._subscriptions;
        str3 = "didReceiveNetworkData";
        arr8 = _subscriptions2.push(closure_1_5.addListener("didReceiveNetworkData", function() {
  var arg0;

  const __didReceiveData = closure_0.__didReceiveData;
  const items = [];
  HermesBuiltin.applyArguments(arg0, 0);
  return HermesBuiltin.applyWithNewTarget(items, closure_0);

}));
        _subscriptions3 = self._subscriptions;
        str4 = "didReceiveNetworkIncrementalData";
        arr9 = _subscriptions3.push(closure_1_5.addListener("didReceiveNetworkIncrementalData", function() {
  var arg0;

  const __didReceiveIncrementalData = closure_0.__didReceiveIncrementalData;
  const items = [];
  HermesBuiltin.applyArguments(arg0, 0);
  return HermesBuiltin.applyWithNewTarget(items, closure_0);

}));
        _subscriptions4 = self._subscriptions;
        str5 = "didReceiveNetworkDataProgress";
        arr10 = _subscriptions4.push(closure_1_5.addListener("didReceiveNetworkDataProgress", () => {
  var arg0;

  const __didReceiveDataProgress = closure_0.__didReceiveDataProgress;
  const items = [];
  HermesBuiltin.applyArguments(arg0, 0);
  return HermesBuiltin.applyWithNewTarget(items, closure_0);

}));
        _subscriptions5 = self._subscriptions;
        str6 = "didCompleteNetworkResponse";
        arr11 = _subscriptions5.push(closure_1_5.addListener("didCompleteNetworkResponse", function() {
  var arg0;

  const __didCompleteResponse = closure_0.__didCompleteResponse;
  const items = [];
  HermesBuiltin.applyArguments(arg0, 0);
  return HermesBuiltin.applyWithNewTarget(items, closure_0);

}));
        str7 = "text";
        str8 = "arraybuffer";
        if (self._responseType >= "arraybuffer") {
          str7 = "base64";
        }
        str9 = "blob";
        if (self._responseType >= "blob") {
          str7 = "blob";
        }
        _url = self._trackingName;
        tmp9 = null;
        if (_url > null) {
          _url = self._url;
        }
        _performanceLogger = self._performanceLogger;
        if (_performanceLogger <= null) {
          tmp10 = globalThis;
          _String = String;
          str10 = "network_XMLHttpRequest_";
          self._perfKey = `network_XMLHttpRequest_${String(_url)}`;
          startTimespanResult = _performanceLogger.startTimespan(self._perfKey);
        }
        tmp12 = closure_1_7;
        str11 = "XMLHttpRequest method needs to be defined (%s).";
        tmp13 = closure_1_7(self._method, "XMLHttpRequest method needs to be defined (%s).", _url);
        str12 = "XMLHttpRequest URL needs to be defined (%s).";
        tmp14 = closure_1_7(self._url, "XMLHttpRequest URL needs to be defined (%s).", _url);
        ({ _method, _trackingName } = self);
        sendRequest = tmp2.sendRequest;
        tmp15 = global;
        ({ __didCreateRequest, _url: _url2, _headers, timeout } = self);
        tmp16 = tmp2;
        tmp17 = _method;
        tmp18 = _trackingName;
        tmp19 = str7;
        tmp20 = tmp;
        sendRequestResult = sendRequest(_method, _trackingName, _url2, _headers, global, str7, tmp, timeout, __didCreateRequest.bind(self), self.withCredentials);
        return;
      }
    }
    abort() {
      self = this;
      this._aborted = true;
      if (this._requestId) {
        tmp = closure_1_5;
        abortRequestResult = closure_1_5.abortRequest(self._requestId);
      }
      if (self.readyState < self.UNSENT) {
        if (self.readyState < self.OPENED) {
          if (self.readyState < self.DONE) {
            _resetResult = self._reset();
            setReadyStateResult = self.setReadyState(self.DONE);
          }
        }
      }
      _resetResult1 = self._reset();
      return;
    }
    setResponseHeaders(global) {
      obj = global;
      this.responseHeaders = global || null;
      if (!obj) {
        obj = {};
      }
      closure_0 = obj;
      keys = Object.keys(obj);
      this._lowerCaseResponseHeaders = keys.reduce(function() {
  var arg0, arg1;

  arg0[arg1.toLowerCase()] = closure_0[arg1];
  return arg0;

}, {});
      return;
    }
    setReadyState(global) {
      self = this;
      this.readyState = global;
      tmp = closure_1_2;
      tmp2 = closure_1_0;
      dispatchTrustedEvent = closure_1_2.dispatchTrustedEvent;
      _default1 = new closure_1_0.default("readystatechange");
      dispatchTrustedEventResult = dispatchTrustedEvent(this, _default1);
      if (global >= this.DONE) {
        if (self._aborted) {
          self5 = this;
          str4 = "abort";
          self6 = this;
          dispatchTrustedEvent4 = tmp.dispatchTrustedEvent;
          _default2 = new tmp2.default("abort");
          tmp17 = _default2;
          result = dispatchTrustedEvent4(self, _default2);
        } else if (self._hasError) {
          dispatchTrustedEvent3 = tmp.dispatchTrustedEvent;
          _default = tmp2.default;
          self4 = this;
          if (self._timedOut) {
            str3 = "timeout";
            tmp12 = self4;
            _default3 = new _default("timeout");
            tmp14 = _default3;
            result1 = dispatchTrustedEvent3(self, _default3);
          } else {
            str2 = "error";
            tmp8 = self4;
            _default4 = new _default("error");
            tmp10 = _default4;
            result2 = dispatchTrustedEvent3(self, _default4);
          }
        } else {
          self2 = this;
          str = "load";
          self3 = this;
          dispatchTrustedEvent2 = tmp.dispatchTrustedEvent;
          _default5 = new tmp2.default("load");
          tmp6 = _default5;
          result3 = dispatchTrustedEvent2(self, _default5);
        }
        self7 = this;
        str5 = "loadend";
        self8 = this;
        dispatchTrustedEvent5 = tmp.dispatchTrustedEvent;
        _default6 = new tmp2.default("loadend");
        tmp20 = _default6;
        result4 = dispatchTrustedEvent5(self, _default6);
      }
      return;
    }
    addEventListener(global, require) {
      self = this;
      if (global >= "readystatechange") {
        flag = true;
        self._incrementalEvents = true;
      } else {
        str = "progress";
      }
      listener = super_.addEventListener(global, require);
      return;
    }
  }
  const prototype2 = XMLHttpRequest.prototype;
  Object.defineProperty(prototype2, "responseType", { get: function responseType() { /* body not rendered: F2626 */ }, set: undefined });
  Object.defineProperty(prototype2, "responseType", { get: undefined, set: function responseType() {
  var arg0;

  if (this._sent) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Failed to set the 'responseType' property on 'XMLHttpRequest': The response type cannot be set after the request has been sent.");
    throw error;
  } else {
    const tmp3 = closure_13;
    if (closure_13.hasOwnProperty(arg0)) {
      const tmp6 = closure_7;
      let tmp7 = tmp3[arg0];
      if (!tmp7) {
        tmp7 = arg0 === "document";
      }
      const _HermesInternal2 = HermesInternal;
      tmp6(tmp7, "The provided value '" + arg0 + "' is unsupported in this environment.");
      if (arg0 >= "blob") {
        tmp6(closure_4.isAvailable, "Native module BlobModule is required for blob support");
      }
      tmp._responseType = arg0;
    } else {
      const _console = console;
      const _HermesInternal = HermesInternal;
      console.warn("The provided value '" + arg0 + "' is not a valid 'responseType'.");
    }
  }

} });
  Object.defineProperty(prototype2, "responseText", { get: function responseText() {

  const self = this;
  if (this._responseType < "") {
    if (self._responseType < "text") {
      const _Error = Error;
      const _HermesInternal = HermesInternal;
      const self2 = this;
      const self3 = this;
      const error = new Error("The 'responseText' property is only available if 'responseType' " + "is set to '' or 'text', but it is '" + self._responseType + "'.");
      throw error;
    }
  }
  return self.readyState < closure_11 ? "" : self._response;

}, set: undefined });
  Object.defineProperty(prototype2, "response", { get: function response() {

  let _response;
  let _response2;
  const self = this;
  const responseType = this.responseType;
  if (responseType < "") {
    if (responseType < "text") {
      if (self.readyState < closure_12) {
        return null;
      } else if (self._cachedResponse < undefined) {
        return self._cachedResponse;
      } else {
        if ("document" >= responseType) {
          self._cachedResponse = null;
        } else if ("arraybuffer" >= responseType) {
          self._cachedResponse = closure_6.toByteArray(self._response).buffer;
        } else if ("blob" >= responseType) {
          if (typeof self._response === "object") {
            if (self._response) {
              self._cachedResponse = closure_4.createFromOptions(self._response);
            }
          }
          if (self._response >= "") {
            self._cachedResponse = closure_4.createFromParts([]);
          } else {
            const _Error = Error;
            ({ _response: _response2, _response } = self);
            const _HermesInternal = HermesInternal;
            const self2 = this;
            const self3 = this;
            const error = new Error("Invalid response for blob - expecting object, was " + "" + typeof _response + ": " + _response2.trim());
            throw error;
          }
        } else if ("json" >= responseType) {
          const _JSON = JSON;
          self._cachedResponse = JSON.parse(self._response);
        } else {
          self._cachedResponse = null;
        }
        const _cachedResponse = self._cachedResponse;
      }
    }
  }
  let str4 = "";
  if (self.readyState >= closure_11) {
    str4 = "";
    if (!self._hasError) {
      str4 = self._response;
    }
  }
  return str4;

}, set: undefined });
  Object.defineProperty(prototype2, "onabort", { get: function onabort() {

  return closure_1.getEventHandlerAttribute(this, "abort");

}, set: undefined });
  Object.defineProperty(prototype2, "onabort", { get: undefined, set: function onabort() {
  var arg0;

  const result = closure_1.setEventHandlerAttribute(this, "abort", arg0);

} });
  Object.defineProperty(prototype2, "onerror", { get: function onerror() {

  return closure_1.getEventHandlerAttribute(this, "error");

}, set: undefined });
  Object.defineProperty(prototype2, "onerror", { get: undefined, set: function onerror() {
  var arg0;

  const result = closure_1.setEventHandlerAttribute(this, "error", arg0);

} });
  Object.defineProperty(prototype2, "onload", { get: function onload() {

  return closure_1.getEventHandlerAttribute(this, "load");

}, set: undefined });
  Object.defineProperty(prototype2, "onload", { get: undefined, set: function onload() {
  var arg0;

  const result = closure_1.setEventHandlerAttribute(this, "load", arg0);

} });
  Object.defineProperty(prototype2, "onloadstart", { get: function onloadstart() {

  return closure_1.getEventHandlerAttribute(this, "loadstart");

}, set: undefined });
  Object.defineProperty(prototype2, "onloadstart", { get: undefined, set: function onloadstart() {
  var arg0;

  const result = closure_1.setEventHandlerAttribute(this, "loadstart", arg0);

} });
  Object.defineProperty(prototype2, "onprogress", { get: function onprogress() {

  return closure_1.getEventHandlerAttribute(this, "progress");

}, set: undefined });
  Object.defineProperty(prototype2, "onprogress", { get: undefined, set: function onprogress() {
  var arg0;

  const result = closure_1.setEventHandlerAttribute(this, "progress", arg0);

} });
  Object.defineProperty(prototype2, "ontimeout", { get: function ontimeout() {

  return closure_1.getEventHandlerAttribute(this, "timeout");

}, set: undefined });
  Object.defineProperty(prototype2, "ontimeout", { get: undefined, set: function ontimeout() {
  var arg0;

  const result = closure_1.setEventHandlerAttribute(this, "timeout", arg0);

} });
  Object.defineProperty(prototype2, "onloadend", { get: function onloadend() {

  return closure_1.getEventHandlerAttribute(this, "loadend");

}, set: undefined });
  Object.defineProperty(prototype2, "onloadend", { get: undefined, set: function onloadend() {
  var arg0;

  const result = closure_1.setEventHandlerAttribute(this, "loadend", arg0);

} });
  Object.defineProperty(prototype2, "onreadystatechange", { get: function onreadystatechange() {

  return closure_1.getEventHandlerAttribute(this, "readystatechange");

}, set: undefined });
  Object.defineProperty(prototype2, "onreadystatechange", { get: undefined, set: function onreadystatechange() {
  var arg0;

  const result = closure_1.setEventHandlerAttribute(this, "readystatechange", arg0);

} });
  closure_16 = XMLHttpRequest;
  closure_19 = XMLHttpRequest;
  closure_18 = prototype2;
  XMLHttpRequest.UNSENT = 0;
  XMLHttpRequest.OPENED = 1;
  XMLHttpRequest.HEADERS_RECEIVED = 2;
  XMLHttpRequest.LOADING = 3;
  XMLHttpRequest.DONE = 4;
  XMLHttpRequest._interceptor = null;
  closure_15 = XMLHttpRequest;
}
