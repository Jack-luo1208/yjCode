module.exports = function f365(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    let tmp8;
    defineProperty(exports, "__esModule", { value: true });
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() { /* body not rendered: F3838 */ };
    Object.defineProperty(exports, "default", obj);
    const _module = require(323);
    if (!_module) {
      const obj1 = { default: null };
      obj1.default = _module;
      tmp8 = obj1;
    } else {
      tmp8 = _module;
    }
    closure_0 = tmp8;
    const _module1 = require(337);
    if (!_module1) {
      const obj4 = { default: null };
      obj4.default = _module1;
      let tmp10 = obj4;
    } else {
      tmp10 = _module1;
    }
    class AnimatedTracking extends _default {
      constructor(global, require, importDefault, importAll, module, exports) {
        tmp1 = new tmp(exports, new.target, tmp, importAll);
        tmp1._value = global;
        tmp1._parent = require;
        tmp1._animationClass = importDefault;
        tmp1._animationConfig = importAll;
        _default = closure_1_0.default;
        tmp1._useNativeDriver = _default.shouldUseNativeDriver(importAll);
        tmp1._callback = module;
        __attachResult = tmp1.__attach();
        return tmp1;
      }
      __makeNative(global) {
        this.__isNative = true;
        _parent = this._parent;
        __makeNativeResult = _parent.__makeNative(global);
        __makeNativeResult1 = super_.__makeNative(global);
        _value = this._value;
        __makeNativeResult2 = _value.__makeNative(global);
        return;
      }
      __getValue() {
        _parent = this._parent;
        return _parent.__getValue();
      }
      __attach() {
        self = this;
        _parent = this._parent;
        __addChildResult = _parent.__addChild(this);
        if (this._useNativeDriver) {
          __makeNativeResult = self.__makeNative(self._animationConfig.platformConfig);
        }
        __attachResult = super_.__attach();
        return;
      }
      __detach() {
        _parent = this._parent;
        __removeChildResult = _parent.__removeChild(this);
        __detachResult = super_.__detach();
        return;
      }
      update() {
        _value = this._value;
        obj = {};
        animate = _value.animate;
        _animationClass = this._animationClass;
        arraySpreadResult = HermesBuiltin.arraySpread(obj, this._animationConfig);
        toValue = this._animationConfig.toValue;
        obj.toValue = toValue.__getValue();
        _animationClass1 = new _animationClass(obj);
        animateResult = animate(_animationClass1, this._callback);
        return;
      }
      __getNativeConfig() {
        obj = {};
        _animationClass = this._animationClass;
        arraySpreadResult = HermesBuiltin.arraySpread(obj, this._animationConfig);
        obj.toValue = undefined;
        _animationClass1 = new _animationClass(obj);
        obj1 = { type: "tracking", animationId: null, animationConfig: null, toValue: null, value: null, debugID: null };
        _default = closure_1_0.default;
        result = _animationClass1.__getNativeAnimationConfig();
        obj1.animationId = _default.generateNewAnimationId();
        obj1.animationConfig = result;
        _parent = this._parent;
        obj1.toValue = _parent.__getNativeTag();
        _value = this._value;
        obj1.value = _value.__getNativeTag();
        obj1.debugID = this.__getDebugID();
        return obj1;
      }
    }
    closure_3 = AnimatedTracking;
    closure_2 = AnimatedTracking.prototype;
    closure_1 = AnimatedTracking;
  }
}
