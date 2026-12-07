module.exports = function f362(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  let tmp6;
  const obj = { enumerable: true, get() { /* body not rendered: F3814 */ } };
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
  class AnimatedModulo extends _default {
    constructor(global, require, importDefault) {
      tmp1 = new tmp(importDefault, new.target, tmp);
      tmp1.__isNativeValueNode = true;
      tmp1._a = global;
      tmp1._modulus = require;
      return tmp1;
    }
    __makeNative(global) {
      _a = this._a;
      __makeNativeResult = _a.__makeNative(global);
      __makeNativeResult1 = super_.__makeNative(global);
      return;
    }
    __getValue() {
      _a = this._a;
      return (_a.__getValue() % this._modulus + this._modulus) % this._modulus;
    }
    interpolate(global) {
      _default = new closure_1_0.default(this, global);
      return _default;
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
      obj = { type: "modulus", input: null, modulus: this._modulus, debugID: this.__getDebugID() };
      _a = this._a;
      obj.input = _a.__getNativeTag();
      return obj;
    }
  }
  closure_3 = AnimatedModulo;
  closure_2 = AnimatedModulo.prototype;
  closure_1 = AnimatedModulo;
}
