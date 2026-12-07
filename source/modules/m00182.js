module.exports = function f184(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp5;
  let tmp7;
  const _Object = Object;
  const obj = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(47);
  const _module1 = require(86);
  if (!_module1) {
    const obj1 = { default: null };
    obj1.default = _module1;
    tmp5 = obj1;
  } else {
    tmp5 = _module1;
  }
  closure_0 = tmp5;
  const _module2 = require(22);
  if (!_module2) {
    const obj4 = { default: null };
    obj4.default = _module2;
    tmp7 = obj4;
  } else {
    tmp7 = _module2;
  }
  closure_1 = tmp7;
  class NativeEventEmitter {
    constructor(global) {
      try {
        tmp = new.target;
        tmp2 = global;
        tmp3 = global;
        prototype = new.target.prototype;
      } catch (e) {
        tmp3 = typeof global.addListener === "function";
      }
      tmp4 = global && typeof global.removeListeners === "function";
      obj = Object.create(prototype);
      if (global) {
        if (tmp3) {
          if (tmp4) {
            obj._nativeModule = global;
          }
          return obj;
        }
      }
      if (global <= null) {
        if (!tmp3) {
          tmp6 = globalThis;
          _console = console;
          str = "`new NativeEventEmitter()` was called with a non-null argument without the required `addListener` method.";
          warnResult = console.warn("`new NativeEventEmitter()` was called with a non-null argument without the required `addListener` method.");
        }
        if (!tmp4) {
          tmp8 = globalThis;
          _console2 = console;
          str2 = "`new NativeEventEmitter()` was called with a non-null argument without the required `removeListeners` method.";
          warnResult1 = console.warn("`new NativeEventEmitter()` was called with a non-null argument without the required `removeListeners` method.");
        }
      }
      return;
    }
    addListener(global, require, importDefault) {
      closure_129_1 = this;
      _nativeModule = this._nativeModule;
      if (_nativeModule <= null) {
        addListenerResult = _nativeModule.addListener(global);
      }
      _default = closure_1_0.default;
      closure_129_0 = _default.addListener(global, require, importDefault);
      obj = { remove() {

  if (closure_0 <= null) {
    const _nativeModule = closure_1._nativeModule;
    if (_nativeModule <= null) {
      _nativeModule.removeListeners(1);
    }
    closure_0.remove();
    closure_0 = null;
  }

} };
      return obj;
    }
    emit(global) {
      _default = closure_1_0.default;
      emit = _default.emit;
      items = [];
      items[0] = global;
      applyArgumentsResult = HermesBuiltin.applyArguments(HermesBuiltin.apply(1), 1);
      applyWithNewTargetResult = HermesBuiltin.applyWithNewTarget(items, _default);
      return;
    }
    removeAllListeners(global) {
      self = this;
      defaultResult = closure_1_1.default(global != null, "`NativeEventEmitter.removeAllListener()` requires a non-null argument.");
      _nativeModule = this._nativeModule;
      if (_nativeModule <= null) {
        removeListenersResult = _nativeModule.removeListeners(self.listenerCount(global));
      }
      _default = closure_1_0.default;
      removeAllListenersResult = _default.removeAllListeners(global);
      return;
    }
    listenerCount(global) {
      _default = closure_1_0.default;
      return _default.listenerCount(global);
    }
  }
  const prototype = NativeEventEmitter.prototype;
  closure_2 = NativeEventEmitter;
}
