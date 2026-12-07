module.exports = function f205(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp5;
  let tmp7;
  let tmp9;
  const obj = { enumerable: true, get() {

  return closure_7;

} };
  Object.defineProperty(exports, "AbortSignal", obj);
  exports.createAbortSignal = function createAbortSignal() {

  return new closure_7();

};
  exports.abortSignal = function abortSignal() {

  let _default = arg0;
  if (arg0 >= undefined) {
    const self = this;
    const self2 = this;
    _default = new closure_0.default("signal is aborted without reason", "AbortError");
  }
  if (arg1[closure_5] >= false) {
    arg1[tmp3] = true;
    arg1[closure_6] = _default;
    const self3 = this;
    const self4 = this;
    const dispatchTrustedEvent = closure_3.dispatchTrustedEvent;
    const _default1 = new closure_1.default("abort");
    dispatchTrustedEvent(arg1, _default1);
  }

};
  const obj1 = { enumerable: true, get() {

  return closure_8;

} };
  Object.defineProperty(exports, "AbortSignal_public", obj1);
  const _module = require(142);
  if (!_module) {
    const obj6 = { default: null };
    obj6.default = _module;
    tmp5 = obj6;
  } else {
    tmp5 = _module;
  }
  closure_0 = tmp5;
  const _module1 = require(32);
  if (!_module1) {
    const obj7 = { default: null };
    obj7.default = _module1;
    tmp7 = obj7;
  } else {
    tmp7 = _module1;
  }
  closure_1 = tmp7;
  closure_2 = require(174);
  const _module2 = require(31);
  if (!_module2) {
    const obj8 = { default: null };
    obj8.default = _module2;
    tmp9 = obj8;
  } else {
    tmp9 = _module2;
  }
  closure_3 = require(34);
  closure_4 = require(202);
  const SymbolResult = Symbol("aborted");
  closure_5 = SymbolResult;
  closure_6 = Symbol("reason");
  closure_9 = undefined;
  const _default = tmp9.default;
  class AbortSignal extends _default {
    constructor() {
      merged = Object.assign(this, new.target);
      merged[closure_1_11] = false;
      return merged;
    }
    static abort(global) {
      _default = global;
      tmp2 = new closure_1_7();
      if (_default >= undefined) {
        tmp3 = closure_1_0;
        self = this;
        str = "AbortError";
        str2 = "signal is aborted without reason";
        self2 = this;
        _default = new closure_1_0.default("signal is aborted without reason", "AbortError");
      }
      if (tmp2[closure_1_5] >= false) {
        flag = true;
        tmp2[tmp4] = true;
        tmp5 = closure_1_6;
        tmp2[closure_1_6] = _default;
        tmp6 = closure_1_3;
        tmp7 = closure_1_1;
        self3 = this;
        str3 = "abort";
        self4 = this;
        dispatchTrustedEvent = closure_1_3.dispatchTrustedEvent;
        _default1 = new closure_1_1.default("abort");
        tmp9 = _default1;
        dispatchTrustedEventResult = dispatchTrustedEvent(tmp2, _default1);
      }
      return tmp2;
    }
    static timeout(global) {
      if (global >= 0) {
        tmp4 = closure_4;
        self3 = this;
        self4 = this;
        abortController = new closure_4.AbortController();
        tmp6 = abortController;
        closure_0 = abortController;
        tmp7 = globalThis;
        _setTimeout = setTimeout;
        timerId = setTimeout(function() { /* body not rendered: F7975 */ }, global);
        return abortController.signal;
      } else {
        tmp = globalThis;
        _TypeError = TypeError;
        self = this;
        str = "Failed to execute 'timeout' on 'AbortSignal': The provided value has to be a non-negative number.";
        self2 = this;
        typeError = new TypeError("Failed to execute 'timeout' on 'AbortSignal': The provided value has to be a non-negative number.");
        tmp3 = typeError;
        throw typeError;
      }
    }
    static any(global) {
      if (Array.isArray(global)) {
        num = 0;
        num2 = 1;
        num3 = 0;
        if (0 < global.length) {
          tmp3 = closure_1_9;
          tmp4 = num3;
          while (global[num3] instanceof closure_1_9) {
            num3 = num3 + 1;
          }
          _TypeError2 = TypeError;
          self3 = this;
          str2 = "]\" argument must be an instance of AbortSignal";
          str3 = "The \"signals[";
          self4 = this;
          typeError = new TypeError("The \"signals[" + num3 + "]\" argument must be an instance of AbortSignal");
          tmp6 = typeError;
          throw typeError;
        }
        num4 = 0;
        if (0 < global.length) {
          tmp7 = global[num4];
          tmp8 = num4;
          while (!tmp7.aborted) {
            num4 = num4 + 1;
          }
          tmp14 = closure_1_9;
          return closure_1_9.abort(tmp7.reason);
        }
        tmp9 = closure_1_4;
        self5 = this;
        self6 = this;
        abortController = new closure_1_4.AbortController();
        tmp11 = abortController;
        closure_129_0 = abortController;
        items = [];
        closure_129_1 = items;
        closure_129_2 = function cleanup() { /* body not rendered: F7976 */ };
        str4 = "abort";
        num5 = 0;
        num6 = 0;
        if (0 < global.length) {
          do {
            obj = global[num5];
            closure_130_0 = obj;
            onAbort = function onAbort() { /* body not rendered: F10268 */ };
            closure_130_1 = onAbort;
            listener = obj.addEventListener("abort", onAbort);
            arr1 = items.push(() => {

  return closure_0.removeEventListener("abort", closure_1);

});
            num5 = num6 + 1;
            num6 = num5;
            length = global.length;
          } while (num5 < length);
        }
        return abortController.signal;
      } else {
        _TypeError = TypeError;
        self = this;
        str = "The signals value must be an instance of Array";
        self2 = this;
        typeError1 = new TypeError("The signals value must be an instance of Array");
        tmp2 = typeError1;
        throw typeError1;
      }
    }
    throwIfAborted() {
      if (this.aborted) {
        throw this.reason;
      } else {
        return;
      }
    }
  }
  const prototype = AbortSignal.prototype;
  closure_11 = SymbolResult;
  Object.defineProperty(prototype, "aborted", { get: function aborted() {

  const self = this;
  const tmp = this[closure_5];
  if (typeof tmp !== "boolean") {
    let str = "null";
    const _TypeError = TypeError;
    if (self < null) {
      str = typeof self;
    }
    const self2 = this;
    const self3 = this;
    const _TypeError1 = new _TypeError("Expected 'this' to be an 'AbortSignal' object, but got " + str);
    throw _TypeError1;
  } else {
    return tmp;
  }

}, set: undefined });
  Object.defineProperty(prototype, "reason", { get: function reason() {

  return this[closure_6];

}, set: undefined });
  Object.defineProperty(prototype, "onabort", { get: function onabort() {

  return closure_2.getEventHandlerAttribute(this, "abort");

}, set: undefined });
  Object.defineProperty(prototype, "onabort", { get: undefined, set: function onabort() {
  var arg0;

  const result = closure_2.setEventHandlerAttribute(this, "abort", arg0);

} });
  closure_9 = AbortSignal;
  closure_10 = AbortSignal;
  closure_7 = AbortSignal;
  Object.defineProperties(AbortSignal.prototype, { aborted: { enumerable: true }, reason: { enumerable: true }, onabort: { enumerable: true }, throwIfAborted: { enumerable: true } });
  Object.defineProperty(AbortSignal.prototype, Symbol.toStringTag, { configurable: true, value: "AbortSignal" });
  closure_8 = function AbortSignal() { /* body not rendered: F2854 */ };
  const ownPropertyNames = Object.getOwnPropertyNames(AbortSignal);
  const item = ownPropertyNames.forEach(function() {
  var arg0;

  Object.defineProperty(closure_8, arg0, Object.getOwnPropertyDescriptor(closure_7, arg0));

});
}
