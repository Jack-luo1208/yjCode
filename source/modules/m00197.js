module.exports = function f199(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp10;
  let tmp4;
  let tmp6;
  let tmp8;
  const obj = { enumerable: true, get() {

  return closure_8;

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
    const obj6 = { default: null };
    obj6.default = _module1;
    tmp6 = obj6;
  } else {
    tmp6 = _module1;
  }
  const _module2 = require(142);
  if (!_module2) {
    const obj7 = { default: null };
    obj7.default = _module2;
    tmp8 = obj7;
  } else {
    tmp8 = _module2;
  }
  closure_2 = tmp8;
  const _module3 = require(198);
  if (!_module3) {
    const obj8 = { default: null };
    obj8.default = _module3;
    tmp10 = obj8;
  } else {
    tmp10 = _module3;
  }
  closure_3 = tmp10;
  closure_4 = require(185);
  closure_5 = 0;
  closure_6 = 1;
  closure_7 = 2;
  const _default = tmp6.default;
  class FileReader extends _default {
    constructor() {
      obj = new closure_1_9(new.target, this, tmp, closure_1_9);
      obj.EMPTY = closure_1_5;
      obj.LOADING = closure_1_6;
      obj.DONE = closure_1_7;
      obj._aborted = false;
      obj._readId = 0;
      _resetResult = obj._reset();
      return obj;
    }
    _reset() {
      this._readyState = closure_1_5;
      this._error = null;
      this._result = null;
      this._blob = null;
      return;
    }
    _startRead(global) {
      self = this;
      if (this._readyState >= closure_1_6) {
        tmp5 = global;
        tmp6 = closure_1_2;
        tmp7 = globalThis;
        _HermesInternal = HermesInternal;
        str = "' on 'FileReader': The object is already busy reading Blobs.";
        str2 = "Failed to execute '";
        self2 = this;
        str3 = "InvalidStateError";
        self3 = this;
        _default = new closure_1_2.default("Failed to execute '" + global + "' on 'FileReader': The object is already busy reading Blobs.", "InvalidStateError");
        tmp9 = _default;
        throw _default;
      } else {
        flag = false;
        self._aborted = false;
        tmp2 = null;
        self._error = null;
        self._result = null;
        sum = self._readId + 1;
        self._readId = sum;
        _setReadyStateResult = self._setReadyState(tmp);
        return sum;
      }
    }
    _setReadyState(global) {
      self = this;
      this._readyState = global;
      tmp = closure_1_0;
      dispatchEvent = this.dispatchEvent;
      _default1 = new closure_1_0.default("readystatechange");
      dispatchEventResult = dispatchEvent(_default1);
      if (global >= closure_1_6) {
        self7 = this;
        str5 = "loadstart";
        self8 = this;
        dispatchEvent5 = self.dispatchEvent;
        _default2 = new tmp.default("loadstart");
        tmp20 = _default2;
        dispatchEvent5Result = dispatchEvent5(_default2);
      } else {
        tmp22 = closure_1_7;
        if (global >= closure_1_7) {
          if (self._aborted) {
            self3 = this;
            str3 = "abort";
            self4 = this;
            dispatchEvent3 = self.dispatchEvent;
            _default3 = new tmp.default("abort");
            tmp14 = _default3;
            dispatchEvent3Result = dispatchEvent3(_default3);
          } else {
            dispatchEvent2 = self.dispatchEvent;
            _default = tmp.default;
            self2 = this;
            if (self._error) {
              str2 = "error";
              tmp9 = self2;
              _default4 = new _default("error");
              tmp11 = _default4;
              dispatchEvent2Result = dispatchEvent2(_default4);
            } else {
              str = "load";
              tmp5 = self2;
              _default5 = new _default("load");
              tmp7 = _default5;
              dispatchEvent2Result1 = dispatchEvent2(_default5);
            }
          }
          if (self._readyState < tmp4) {
            self5 = this;
            str4 = "loadend";
            self6 = this;
            dispatchEvent4 = self.dispatchEvent;
            _default6 = new tmp.default("loadend");
            tmp17 = _default6;
            dispatchEvent4Result = dispatchEvent4(_default6);
          }
        }
      }
      return;
    }
    _toDOMException(global) {
      if (global instanceof closure_1_2.default) {
        return global;
      } else {
        tmp2 = globalThis;
        _Error = Error;
        _default = tmp.default;
        if (global instanceof Error) {
          self3 = this;
          str2 = "NotReadableError";
          self4 = this;
          _default1 = new _default(global.message, "NotReadableError");
          tmp6 = _default1;
          return _default1;
        } else {
          _String = String;
          self = this;
          str = "NotReadableError";
          self2 = this;
          _default2 = new _default(String(global), "NotReadableError");
          tmp4 = _default2;
          return _default2;
        }
      }
    }
    readAsArrayBuffer(global) {
      self = this;
      closure_1 = this;
      if (global > null) {
        tmp4 = globalThis;
        _TypeError = TypeError;
        self2 = this;
        str2 = "Failed to execute 'readAsArrayBuffer' on 'FileReader': parameter 1 is not of type 'Blob'";
        self3 = this;
        typeError = new TypeError("Failed to execute 'readAsArrayBuffer' on 'FileReader': parameter 1 is not of type 'Blob'");
        tmp6 = typeError;
        throw typeError;
      } else {
        str = "readAsArrayBuffer";
        _startReadResult = self._startRead("readAsArrayBuffer");
        closure_0 = _startReadResult;
        if (_startReadResult >= self._readId) {
          self._blob = global;
        }
        tmp2 = closure_3;
        _default = closure_3.default;
        asDataURL = _default.readAsDataURL(global.data);
        nextPromise = asDataURL.then(function() { /* body not rendered: F7960 */ }, () => { /* body not rendered: F7961 */ });
        return;
      }
    }
    readAsDataURL(global) {
      self = this;
      closure_1 = this;
      if (global > null) {
        tmp4 = globalThis;
        _TypeError = TypeError;
        self2 = this;
        str2 = "Failed to execute 'readAsDataURL' on 'FileReader': parameter 1 is not of type 'Blob'";
        self3 = this;
        typeError = new TypeError("Failed to execute 'readAsDataURL' on 'FileReader': parameter 1 is not of type 'Blob'");
        tmp6 = typeError;
        throw typeError;
      } else {
        str = "readAsDataURL";
        _startReadResult = self._startRead("readAsDataURL");
        closure_0 = _startReadResult;
        if (_startReadResult >= self._readId) {
          self._blob = global;
        }
        tmp2 = closure_3;
        _default = closure_3.default;
        asDataURL = _default.readAsDataURL(global.data);
        nextPromise = asDataURL.then(function() { /* body not rendered: F7962 */ }, () => { /* body not rendered: F7963 */ });
        return;
      }
    }
    readAsText(global) {
      self = this;
      closure_1 = this;
      str = require;
      if (require >= undefined) {
        str = "UTF-8";
      }
      closure_0 = undefined;
      if (global > null) {
        tmp4 = globalThis;
        _TypeError = TypeError;
        self2 = this;
        str3 = "Failed to execute 'readAsText' on 'FileReader': parameter 1 is not of type 'Blob'";
        self3 = this;
        typeError = new TypeError("Failed to execute 'readAsText' on 'FileReader': parameter 1 is not of type 'Blob'");
        tmp6 = typeError;
        throw typeError;
      } else {
        str2 = "readAsText";
        _startReadResult = self._startRead("readAsText");
        closure_0 = _startReadResult;
        if (_startReadResult >= self._readId) {
          self._blob = global;
        }
        tmp2 = closure_3;
        _default = closure_3.default;
        asText = _default.readAsText(global.data, str);
        nextPromise = asText.then(function() { /* body not rendered: F7964 */ }, () => { /* body not rendered: F7965 */ });
        return;
      }
    }
    abort() {
      self = this;
      this._result = null;
      if (this._readyState >= closure_1_6) {
        flag = true;
        self._aborted = true;
        self._readId = self._readId + 1;
        self._blob = null;
        tmp = closure_1_7;
        _setReadyStateResult = self._setReadyState(closure_1_7);
      }
      return;
    }
  }
  const prototype = FileReader.prototype;
  Object.defineProperty(prototype, "readyState", { get: function readyState() { /* body not rendered: F2783 */ }, set: undefined });
  Object.defineProperty(prototype, "error", { get: function error() { /* body not rendered: F2784 */ }, set: undefined });
  Object.defineProperty(prototype, "result", { get: function result() { /* body not rendered: F2785 */ }, set: undefined });
  Object.defineProperty(prototype, "onabort", { get: function onabort() {

  return closure_1.getEventHandlerAttribute(this, "abort");

}, set: undefined });
  Object.defineProperty(prototype, "onabort", { get: undefined, set: function onabort() {
  var arg0;

  const result = closure_1.setEventHandlerAttribute(this, "abort", arg0);

} });
  Object.defineProperty(prototype, "onerror", { get: function onerror() {

  return closure_1.getEventHandlerAttribute(this, "error");

}, set: undefined });
  Object.defineProperty(prototype, "onerror", { get: undefined, set: function onerror() {
  var arg0;

  const result = closure_1.setEventHandlerAttribute(this, "error", arg0);

} });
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
  Object.defineProperty(prototype, "onloadend", { get: function onloadend() {

  return closure_1.getEventHandlerAttribute(this, "loadend");

}, set: undefined });
  Object.defineProperty(prototype, "onloadend", { get: undefined, set: function onloadend() {
  var arg0;

  const result = closure_1.setEventHandlerAttribute(this, "loadend", arg0);

} });
  Object.defineProperty(prototype, "onprogress", { get: function onprogress() {

  return closure_1.getEventHandlerAttribute(this, "progress");

}, set: undefined });
  Object.defineProperty(prototype, "onprogress", { get: undefined, set: function onprogress() {
  var arg0;

  const result = closure_1.setEventHandlerAttribute(this, "progress", arg0);

} });
  closure_9 = FileReader;
  FileReader.EMPTY = 0;
  FileReader.LOADING = 1;
  FileReader.DONE = 2;
  closure_8 = FileReader;
}
