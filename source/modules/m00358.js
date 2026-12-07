module.exports = function f360(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  let tmp6;
  const obj = { enumerable: true, get() { /* body not rendered: F3798 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(331);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  const _module1 = require(336);
  if (!_module1) {
    const obj4 = { default: null };
    obj4.default = _module1;
    tmp6 = obj4;
  } else {
    tmp6 = _module1;
  }
  const _default = tmp6.default;
  class AnimatedDiffClamp extends _default {
    constructor(global, require, importDefault, importAll) {
      tmp1 = new tmp(importAll, new.target, tmp);
      tmp1.__isNativeValueNode = true;
      tmp1._a = global;
      tmp1._min = require;
      tmp1._max = importDefault;
      _a = tmp1._a;
      __getValueResult = _a.__getValue();
      tmp1._lastValue = __getValueResult;
      tmp1._value = __getValueResult;
      return tmp1;
    }
    __makeNative(global) {
      _a = this._a;
      __makeNativeResult = _a.__makeNative(global);
      __makeNativeResult1 = super_.__makeNative(global);
      return;
    }
    interpolate(global) {
      _default = new closure_1_0.default(this, global);
      return _default;
    }
    __getValue() {
      _a = this._a;
      __getValueResult = _a.__getValue();
      this._lastValue = __getValueResult;
      this._value = Math.min(Math.max(this._value + (__getValueResult - this._lastValue), this._min), this._max);
      return this._value;
    }
    __attach() {
      _a = this._a;
      __addChildResult = _a.__addChild(this);
      __attachResult = super_.__attach();
      return;
    }
    __detach() {
      _a = this._a;
      __removeChildResult = _a.__removeChild(this);
      __detachResult = super_.__detach();
      return;
    }
    __getNativeConfig() {
      range = { type: "diffclamp", input: null, min: this._min, max: this._max, debugID: this.__getDebugID() };
      _a = this._a;
      range.input = _a.__getNativeTag();
      return range;
    }
  }
  closure_3 = AnimatedDiffClamp;
  closure_2 = AnimatedDiffClamp.prototype;
  closure_1 = AnimatedDiffClamp;
}
