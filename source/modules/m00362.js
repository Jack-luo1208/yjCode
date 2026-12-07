module.exports = function f364(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  let tmp6;
  let tmp8;
  const obj = { enumerable: true, get() { /* body not rendered: F3830 */ } };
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
  const _module1 = require(330);
  if (!_module1) {
    const obj5 = { default: null };
    obj5.default = _module1;
    tmp6 = obj5;
  } else {
    tmp6 = _module1;
  }
  closure_1 = tmp6;
  const _module2 = require(336);
  if (!_module2) {
    const obj6 = { default: null };
    obj6.default = _module2;
    tmp8 = obj6;
  } else {
    tmp8 = _module2;
  }
  const _default = tmp8.default;
  class AnimatedSubtraction extends _default {
    constructor(global, require, importDefault) {
      tmp1 = new tmp(importDefault, global, new.target, tmp);
      tmp1.__isNativeValueNode = true;
      _default = global;
      if (typeof global === "number") {
        tmp5 = closure_1_1;
        self = this;
        self2 = this;
        tmp6 = global;
        _default = new closure_1_1.default(global);
      }
      tmp1._a = _default;
      _default1 = require;
      if (typeof require === "number") {
        tmp7 = closure_1_1;
        self3 = this;
        self4 = this;
        tmp8 = require;
        _default1 = new closure_1_1.default(require);
      }
      tmp1._b = _default1;
      return tmp1;
    }
    __makeNative(global) {
      _a = this._a;
      __makeNativeResult = _a.__makeNative(global);
      _b = this._b;
      __makeNativeResult1 = _b.__makeNative(global);
      __makeNativeResult2 = super_.__makeNative(global);
      return;
    }
    __getValue() {
      ({ _a, _b } = this);
      __getValueResult = _a.__getValue();
      return __getValueResult - _b.__getValue();
    }
    interpolate(global) {
      _default = new closure_1_0.default(this, global);
      return _default;
    }
    __attach() {
      _a = this._a;
      __addChildResult = _a.__addChild(this);
      _b = this._b;
      __addChildResult1 = _b.__addChild(this);
      __attachResult = super_.__attach();
      return;
    }
    __detach() {
      _a = this._a;
      __removeChildResult = _a.__removeChild(this);
      _b = this._b;
      __removeChildResult1 = _b.__removeChild(this);
      __detachResult = super_.__detach();
      return;
    }
    __getNativeConfig() {
      try {
        self = this;
        obj = { type: "subtraction", input: null, debugID: null };
        _a = this._a;
      } catch (e) {
        items = [, ];
        items[0] = _a.__getNativeTag();
        _b = self._b;
        items[1] = _b.__getNativeTag();
        obj.input = items;
        obj.debugID = self.__getDebugID();
        return obj;
      }
      return;
    }
  }
  closure_4 = AnimatedSubtraction;
  closure_3 = AnimatedSubtraction.prototype;
  closure_2 = AnimatedSubtraction;
}
