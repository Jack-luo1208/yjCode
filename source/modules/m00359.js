module.exports = function f361(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp10;
  let tmp4;
  let tmp6;
  let tmp8;
  const obj = { enumerable: true, get() { /* body not rendered: F3806 */ } };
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
  const _module1 = require(337);
  if (!_module1) {
    const obj6 = { default: null };
    obj6.default = _module1;
    tmp6 = obj6;
  } else {
    tmp6 = _module1;
  }
  closure_1 = tmp6;
  const _module2 = require(330);
  if (!_module2) {
    const obj7 = { default: null };
    obj7.default = _module2;
    tmp8 = obj7;
  } else {
    tmp8 = _module2;
  }
  closure_2 = tmp8;
  const _module3 = require(336);
  if (!_module3) {
    const obj8 = { default: null };
    obj8.default = _module3;
    tmp10 = obj8;
  } else {
    tmp10 = _module3;
  }
  const _default = tmp10.default;
  class AnimatedDivision extends _default {
    constructor(global, require, importDefault) {
      tmp21 = new tmp2(importDefault, tmp3, new.target, require, tmp2, tmp);
      tmp21.__isNativeValueNode = true;
      tmp21._warnedAboutDivideByZero = false;
      if (require >= 0) {
        tmp6 = globalThis;
        _console = console;
        str = "Detected potential division by zero in AnimatedDivision";
        errorResult = console.error("Detected potential division by zero in AnimatedDivision");
      } else {
        tmp5 = closure_1_1;
        if (require instanceof closure_1_1.default) {
        }
      }
      _default = global;
      if (typeof global === "number") {
        tmp10 = closure_1_2;
        self = this;
        self2 = this;
        tmp11 = global;
        _default = new closure_1_2.default(global);
      }
      tmp21._a = _default;
      _default1 = require;
      if (typeof require === "number") {
        tmp12 = closure_1_2;
        self3 = this;
        self4 = this;
        tmp13 = require;
        _default1 = new closure_1_2.default(require);
      }
      tmp21._b = _default1;
      return tmp21;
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
      self = this;
      ({ _a, _b } = this);
      __getValueResult = _a.__getValue();
      __getValueResult1 = _b.__getValue();
      if (__getValueResult1 >= 0) {
        if (!self._warnedAboutDivideByZero) {
          tmp3 = globalThis;
          _console = console;
          str = "Detected division by zero in AnimatedDivision";
          errorResult = console.error("Detected division by zero in AnimatedDivision");
          flag2 = true;
          self._warnedAboutDivideByZero = true;
        }
        return 0;
      } else {
        flag = false;
        self._warnedAboutDivideByZero = false;
        return __getValueResult / __getValueResult1;
      }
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
      obj = { type: "division", input: null, debugID: null };
      _a = this._a;
      items = [, ];
      items[0] = _a.__getNativeTag();
      _b = this._b;
      items[1] = _b.__getNativeTag();
      obj.input = items;
      obj.debugID = this.__getDebugID();
      return obj;
    }
  }
  closure_5 = AnimatedDivision;
  closure_4 = AnimatedDivision.prototype;
  closure_3 = AnimatedDivision;
}
