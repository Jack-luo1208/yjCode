function f331(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let attachNativeEventImpl;
  try {
    attachNativeEventImpl = function attachNativeEventImpl() { /* body not rendered: F3550 */ };
    closure_5 = attachNativeEventImpl;
  } catch (e) {
    let tmp8;
    let tmp10;
    let tmp12;
    let tmp14;
    const _Object = Object;
    exports.attachNativeEventImpl = attachNativeEventImpl;
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() { /* body not rendered: F3551 */ };
    Object.defineProperty(exports, "AnimatedEvent", obj);
    const _module = require(dependencyMap[0]);
    if (!_module) {
      const obj1 = { default: null };
      obj1.default = _module;
      tmp8 = obj1;
    } else {
      tmp8 = _module;
    }
    closure_0 = tmp8;
    closure_1 = require(dependencyMap[1]);
    const _module1 = require(dependencyMap[2]);
    if (!_module1) {
      const obj6 = { default: null };
      obj6.default = _module1;
      tmp10 = obj6;
    } else {
      tmp10 = _module1;
    }
    closure_2 = tmp10;
    const _module2 = require(dependencyMap[3]);
    if (!_module2) {
      const obj7 = { default: null };
      obj7.default = _module2;
      tmp12 = obj7;
    } else {
      tmp12 = _module2;
    }
    closure_3 = tmp12;
    const _module3 = require(dependencyMap[4]);
    if (!_module3) {
      const obj8 = { default: null };
      obj8.default = _module3;
      tmp14 = obj8;
    } else {
      tmp14 = _module3;
    }
    closure_4 = tmp14;
    class AnimatedEvent {
      constructor(arg0, arg1) {
        obj = Object.create(new.target.prototype);
        closure_129_0 = obj;
        obj._listeners = [];
        obj._callListeners = function _callListeners() { /* body not rendered: F8150 */ };
        obj1 = require;
        obj._argMapping = global;
        if (require > null) {
          tmp = globalThis;
          _console = console;
          str = "Animated.event now requires a second argument for options";
          warnResult = console.warn("Animated.event now requires a second argument for options");
          obj1 = { useNativeDriver: false };
        }
        if (obj1.listener) {
          __addListenerResult = obj.__addListener(obj1.listener);
        }
        obj._attachedEvent = null;
        _default = closure_1_0.default;
        obj.__isNative = _default.shouldUseNativeDriver(obj1);
        obj.__platformConfig = obj1.platformConfig;
        return obj;
      }
      __addListener(arg0) {
        _listeners = this._listeners;
        arr1 = _listeners.push(global);
        return;
      }
      __removeListener(arg0) {
        closure_0 = global;
        _listeners = this._listeners;
        this._listeners = _listeners.filter(function() { /* body not rendered: F8151 */ });
        return;
      }
      __attach(arg0, arg1) {
        defaultResult = closure_1_4.default(this.__isNative, "Only native driven events need to be attached.");
        this._attachedEvent = closure_1_5(global, require, this._argMapping, this.__platformConfig);
        return;
      }
      __detach(arg0, arg1) {
        defaultResult = closure_1_4.default(this.__isNative, "Only native driven events need to be detached.");
        if (this._attachedEvent) {
          _attachedEvent = this._attachedEvent;
          detachResult = _attachedEvent.detach();
        }
        return;
      }
      __getHandler() {
        closure_0 = this;
        return this.__isNative ? this._callListeners : (function() { /* body not rendered: F8152 */ });
      }
    }
    const prototype = AnimatedEvent.prototype;
    closure_6 = AnimatedEvent;
  }
}
