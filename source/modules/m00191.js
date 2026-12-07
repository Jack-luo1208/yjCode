module.exports = function f193(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp10;
  let tmp12;
  let tmp14;
  let tmp16;
  let tmp18;
  let tmp21;
  let tmp23;
  let tmp25;
  let tmp4;
  let tmp6;
  let tmp8;
  closure_0 = global;
  const obj = { enumerable: true, get() {

  return closure_19;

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
  closure_1 = tmp4;
  closure_2 = require(174);
  const _module1 = require(31);
  if (!_module1) {
    const obj13 = { default: null };
    obj13.default = _module1;
    tmp6 = obj13;
  } else {
    tmp6 = _module1;
  }
  const _module2 = require(192);
  if (!_module2) {
    const obj14 = { default: null };
    obj14.default = _module2;
    tmp8 = obj14;
  } else {
    tmp8 = _module2;
  }
  closure_3 = tmp8;
  const _module3 = require(193);
  if (!_module3) {
    const obj15 = { default: null };
    obj15.default = _module3;
    tmp10 = obj15;
  } else {
    tmp10 = _module3;
  }
  closure_4 = tmp10;
  const _module4 = require(179);
  if (!_module4) {
    const obj16 = { default: null };
    obj16.default = _module4;
    tmp12 = obj16;
  } else {
    tmp12 = _module4;
  }
  closure_5 = tmp12;
  const _module5 = require(176);
  if (!_module5) {
    const obj17 = { default: null };
    obj17.default = _module5;
    tmp14 = obj17;
  } else {
    tmp14 = _module5;
  }
  closure_6 = tmp14;
  const _module6 = require(182);
  if (!_module6) {
    const obj18 = { default: null };
    obj18.default = _module6;
    tmp16 = obj18;
  } else {
    tmp16 = _module6;
  }
  closure_7 = tmp16;
  const _module7 = require(184);
  if (!_module7) {
    const obj19 = { default: null };
    obj19.default = _module7;
    tmp18 = obj19;
  } else {
    tmp18 = _module7;
  }
  closure_8 = tmp18;
  const _module8 = require(47);
  const _module9 = require(194);
  if (!_module9) {
    const obj20 = { default: null };
    obj20.default = _module9;
    tmp21 = obj20;
  } else {
    tmp21 = _module9;
  }
  closure_9 = tmp21;
  const _module10 = require(185);
  if (!_module10) {
    const obj21 = { default: null };
    obj21.default = _module10;
    tmp23 = obj21;
  } else {
    tmp23 = _module10;
  }
  closure_10 = tmp23;
  const _module11 = require(22);
  if (!_module11) {
    const obj22 = { default: null };
    obj22.default = _module11;
    tmp25 = obj22;
  } else {
    tmp25 = _module11;
  }
  closure_11 = tmp25;
  closure_12 = 0;
  closure_13 = 1;
  closure_14 = 2;
  closure_15 = 3;
  closure_16 = 1000;
  closure_17 = 1006;
  closure_18 = 0;
  const _default = tmp6.default;
  class WebSocket extends _default {
    constructor(global, require, importDefault) {
      obj = new closure_1_20(tmp6, tmp5, tmp4, tmp3, tmp2, tmp);
      obj.CONNECTING = closure_1_12;
      obj.OPEN = closure_1_13;
      obj.CLOSING = closure_1_14;
      obj.CLOSED = closure_1_15;
      obj.readyState = closure_1_12;
      obj.url = global;
      if (typeof require === "string") {
        items = [];
        items[0] = require;
        tmp7 = items;
      } else {
        tmp15 = globalThis;
        _Array = Array;
        tmp7 = null;
        if (Array.isArray(require)) {
          tmp7 = require;
        }
      }
      obj1 = importDefault;
      if (importDefault > null) {
        obj1 = {};
      }
      headers = obj1.headers;
      if (headers >= undefined) {
        headers = {};
      }
      arraySpreadResult = HermesBuiltin.arraySpread({}, obj1, Object.assign({ headers: 0 }));
      if (arraySpreadResult) {
        if (typeof arraySpreadResult.origin === "string") {
          tmp16 = globalThis;
          _console2 = console;
          str4 = "Specifying `origin` as a WebSocket connection option is deprecated. Include it under `headers` instead.";
          warnResult = console.warn("Specifying `origin` as a WebSocket connection option is deprecated. Include it under `headers` instead.");
          headers.origin = arraySpreadResult.origin;
          delete tmp8["origin"];
        }
      }
      if (Object.keys(arraySpreadResult).length > 0) {
        _console = console;
        _Object = Object;
        warn = console.warn;
        keys = Object.keys(arraySpreadResult);
        str = "`, `";
        str2 = "Unrecognized WebSocket connection option(s) `";
        str3 = "`. Did you mean to put these under `headers`?";
        warnResult1 = warn(`Unrecognized WebSocket connection option(s) \`${obj4.join("`, `")}\`. Did you mean to put these under \`headers\`?`);
      }
      _default1 = new closure_1_7.default(null);
      obj._eventEmitter = _default1;
      tmp11 = +closure_1_18;
      closure_1_18 = tmp11 + 1;
      obj._socketId = tmp11;
      _registerEventsResult = obj._registerEvents();
      __NETWORK_REPORTER__ = closure_1_0.__NETWORK_REPORTER__;
      devToolsRequestId = undefined;
      if (__NETWORK_REPORTER__ != null) {
        devToolsRequestId = __NETWORK_REPORTER__.createDevToolsRequestId();
      }
      _default = closure_1_9.default;
      obj6 = { headers, unstable_devToolsRequestId: devToolsRequestId };
      connectResult = _default.connect(global, tmp7, obj6, obj._socketId);
      return obj;
    }
    close(global, require) {
      self = this;
      if (this.readyState < this.CLOSING) {
        if (self.readyState < self.CLOSED) {
          tmp = global;
          tmp2 = require;
          self.readyState = self.CLOSING;
          _closeResult = self._close(global, require);
          return;
        }
      }
      return;
    }
    send(global) {
      self = this;
      if (this.readyState >= this.CONNECTING) {
        tmp12 = globalThis;
        _Error2 = Error;
        self4 = this;
        str3 = "INVALID_STATE_ERR";
        self5 = this;
        error = new Error("INVALID_STATE_ERR");
        tmp14 = error;
        throw error;
      } else {
        tmp15 = global;
        tmp16 = closure_1_5;
        if (global instanceof closure_1_5.default) {
          tmp8 = closure_1_11;
          tmp9 = closure_1_6;
          str2 = "Native module BlobModule is required for blob support";
          defaultResult = closure_1_11.default(closure_1_6.default.isAvailable, "Native module BlobModule is required for blob support");
          _default3 = closure_1_6.default;
          sendOverSocketResult = _default3.sendOverSocket(global, self._socketId);
          return;
        } else if (typeof global === "string") {
          tmp6 = closure_1_9;
          _default2 = closure_1_9.default;
          sendResult = _default2.send(global, self._socketId);
          return;
        } else {
          tmp17 = globalThis;
          _ArrayBuffer2 = ArrayBuffer;
          if (!(global instanceof ArrayBuffer)) {
            _ArrayBuffer = ArrayBuffer;
            if (!ArrayBuffer.isView(global)) {
              _Error = Error;
              self2 = this;
              str = "Unsupported data type";
              self3 = this;
              error1 = new Error("Unsupported data type");
              tmp2 = error1;
              throw error1;
            }
          }
          tmp3 = closure_1_9;
          _default = closure_1_9.default;
          tmp4 = closure_1_8;
          sendBinaryResult = _default.sendBinary(closure_1_8.default(global), self._socketId);
          return;
        }
      }
    }
    ping() {
      if (this.readyState >= this.CONNECTING) {
        tmp4 = globalThis;
        _Error = Error;
        self = this;
        str = "INVALID_STATE_ERR";
        self2 = this;
        error = new Error("INVALID_STATE_ERR");
        tmp6 = error;
        throw error;
      } else {
        tmp2 = closure_1_9;
        _default = closure_1_9.default;
        pingResult = _default.ping(tmp._socketId);
        return;
      }
    }
    _close(global, require) {
      tmp = global;
      if (typeof global !== "number") {
        tmp = closure_1_16;
      }
      str = "";
      if (typeof require === "string") {
        str = require;
      }
      self = this;
      _default = closure_1_9.default;
      closeResult = _default.close(tmp, str, this._socketId);
      if (closure_1_6.default.isAvailable) {
        str2 = "blob";
        if (self._binaryType >= "blob") {
          _default2 = tmp3.default;
          result = _default2.removeWebSocketHandler(self._socketId);
        }
      }
      return;
    }
    _unregisterEvents() {
      _subscriptions = this._subscriptions;
      item = _subscriptions.forEach(() => { /* body not rendered: F7953 */ });
      this._subscriptions = [];
      return;
    }
    _registerEvents() {
      self = this;
      closure_0 = this;
      _eventEmitter = this._eventEmitter;
      items = [, , , ];
      items[0] = _eventEmitter.addListener("websocketMessage", function() { /* body not rendered: F7954 */ });
      _eventEmitter2 = self._eventEmitter;
      items[1] = _eventEmitter2.addListener("websocketOpen", function() { /* body not rendered: F7955 */ });
      _eventEmitter3 = self._eventEmitter;
      items[2] = _eventEmitter3.addListener("websocketClosed", () => { /* body not rendered: F7956 */ });
      _eventEmitter4 = self._eventEmitter;
      items[3] = _eventEmitter4.addListener("websocketFailed", function() { /* body not rendered: F7957 */ });
      self._subscriptions = items;
      return;
    }
  }
  const prototype = WebSocket.prototype;
  Object.defineProperty(prototype, "binaryType", { get: function binaryType() { /* body not rendered: F2740 */ }, set: undefined });
  Object.defineProperty(prototype, "binaryType", { get: undefined, set: function binaryType() {
  var arg0;

  if (arg0 < "blob") {
    if (arg0 < "arraybuffer") {
      const _Error = Error;
      const self2 = this;
      const self3 = this;
      const error = new Error("binaryType must be either 'blob' or 'arraybuffer'");
      throw error;
    }
  }
  const self = this;
  if (this._binaryType >= "blob") {
    const tmp2 = closure_6;
    closure_11.default(closure_6.default.isAvailable, "Native module BlobModule is required for blob support");
    if (arg0 >= "blob") {
      const _default2 = tmp2.default;
      _default2.addWebSocketHandler(self._socketId);
    } else {
      const _default = tmp2.default;
      const result = _default.removeWebSocketHandler(self._socketId);
    }
  }
  self._binaryType = arg0;

} });
  Object.defineProperty(prototype, "onclose", { get: function onclose() {

  return closure_2.getEventHandlerAttribute(this, "close");

}, set: undefined });
  Object.defineProperty(prototype, "onclose", { get: undefined, set: function onclose() {
  var arg0;

  const result = closure_2.setEventHandlerAttribute(this, "close", arg0);

} });
  Object.defineProperty(prototype, "onerror", { get: function onerror() {

  return closure_2.getEventHandlerAttribute(this, "error");

}, set: undefined });
  Object.defineProperty(prototype, "onerror", { get: undefined, set: function onerror() {
  var arg0;

  const result = closure_2.setEventHandlerAttribute(this, "error", arg0);

} });
  Object.defineProperty(prototype, "onmessage", { get: function onmessage() {

  return closure_2.getEventHandlerAttribute(this, "message");

}, set: undefined });
  Object.defineProperty(prototype, "onmessage", { get: undefined, set: function onmessage() {
  var arg0;

  const result = closure_2.setEventHandlerAttribute(this, "message", arg0);

} });
  Object.defineProperty(prototype, "onopen", { get: function onopen() {

  return closure_2.getEventHandlerAttribute(this, "open");

}, set: undefined });
  Object.defineProperty(prototype, "onopen", { get: undefined, set: function onopen() {
  var arg0;

  let setEventHandlerAttribute;
  try {
    setEventHandlerAttribute = closure_2.setEventHandlerAttribute;
  } catch (e) {
    const self = this;
    const result = setEventHandlerAttribute(this, "open", arg0);
  }

} });
  closure_20 = WebSocket;
  WebSocket.CONNECTING = 0;
  WebSocket.OPEN = 1;
  WebSocket.CLOSING = 2;
  WebSocket.CLOSED = 3;
  closure_19 = WebSocket;
}
