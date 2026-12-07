function f205(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let tmp5;
  let tmp7;
  let tmp9;
  const obj = { enumerable: true, get() { /* body not rendered: F2843 */ } };
  Object.defineProperty(exports, "AbortSignal", obj);
  exports.createAbortSignal = function createAbortSignal() { /* body not rendered: F2841 */ };
  exports.abortSignal = function abortSignal() { /* body not rendered: F2842 */ };
  const obj1 = { enumerable: true, get() { /* body not rendered: F2844 */ } };
  Object.defineProperty(exports, "AbortSignal_public", obj1);
  const _module = require(dependencyMap[0]);
  if (!_module) {
    const obj6 = { default: null };
    obj6.default = _module;
    tmp5 = obj6;
  } else {
    tmp5 = _module;
  }
  closure_0 = tmp5;
  const _module1 = require(dependencyMap[1]);
  if (!_module1) {
    const obj7 = { default: null };
    obj7.default = _module1;
    tmp7 = obj7;
  } else {
    tmp7 = _module1;
  }
  closure_1 = tmp7;
  closure_2 = require(dependencyMap[2]);
  const _module2 = require(dependencyMap[3]);
  if (!_module2) {
    const obj8 = { default: null };
    obj8.default = _module2;
    tmp9 = obj8;
  } else {
    tmp9 = _module2;
  }
  closure_3 = require(dependencyMap[4]);
  closure_4 = require(dependencyMap[5]);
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
    static abort(arg0) {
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
    static timeout(arg0) {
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
    static any(arg0) {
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
            arr1 = items.push(() => { /* body not rendered: F10269 */ });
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
  Object.defineProperty(prototype, "aborted", { get: function aborted() { /* body not rendered: F2849 */ }, set: undefined });
  Object.defineProperty(prototype, "reason", { get: function reason() { /* body not rendered: F2850 */ }, set: undefined });
  Object.defineProperty(prototype, "onabort", { get: function onabort() { /* body not rendered: F2851 */ }, set: undefined });
  Object.defineProperty(prototype, "onabort", { get: undefined, set: function onabort() { /* body not rendered: F2852 */ } });
  closure_9 = AbortSignal;
  closure_10 = AbortSignal;
  closure_7 = AbortSignal;
  Object.defineProperties(AbortSignal.prototype, { aborted: { enumerable: true }, reason: { enumerable: true }, onabort: { enumerable: true }, throwIfAborted: { enumerable: true } });
  Object.defineProperty(AbortSignal.prototype, Symbol.toStringTag, { configurable: true, value: "AbortSignal" });
  closure_8 = function AbortSignal() { /* body not rendered: F2854 */ };
  const ownPropertyNames = Object.getOwnPropertyNames(AbortSignal);
  const item = ownPropertyNames.forEach(function() { /* body not rendered: F2855 */ });
}
