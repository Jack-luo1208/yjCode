function f333(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let tmp11;
  let tmp13;
  let tmp15;
  let tmp4;
  let tmp7;
  let tmp9;
  closure_6 = function mapStringToNumericComponents() { /* body not rendered: F3577 */ };
  closure_7 = function simplifyByVerticalDistance() { /* body not rendered: F3578 */ };
  closure_8 = function sampleEasingStops() { /* body not rendered: F3579 */ };
  const obj = { enumerable: true, get() { /* body not rendered: F3580 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(dependencyMap[0]);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  const _module1 = require(dependencyMap[1]);
  const _module2 = require(dependencyMap[2]);
  if (!_module2) {
    const obj8 = { default: null };
    obj8.default = _module2;
    tmp7 = obj8;
  } else {
    tmp7 = _module2;
  }
  closure_1 = tmp7;
  const _module3 = require(dependencyMap[3]);
  if (!_module3) {
    const obj9 = { default: null };
    obj9.default = _module3;
    tmp9 = obj9;
  } else {
    tmp9 = _module3;
  }
  closure_2 = tmp9;
  const _module4 = require(dependencyMap[4]);
  if (!_module4) {
    const obj10 = { default: null };
    obj10.default = _module4;
    tmp11 = obj10;
  } else {
    tmp11 = _module4;
  }
  closure_3 = tmp11;
  const _module5 = require(dependencyMap[5]);
  if (!_module5) {
    const obj11 = { default: null };
    obj11.default = _module5;
    tmp13 = obj11;
  } else {
    tmp13 = _module5;
  }
  const _module6 = require(dependencyMap[6]);
  if (!_module6) {
    const obj12 = { default: null };
    obj12.default = _module6;
    tmp15 = obj12;
  } else {
    tmp15 = _module6;
  }
  closure_4 = tmp15;
  closure_5 = /[+-]?(?:\d+\.?\d*|\.\d+)(?:[eE][+-]?\d+)?/g;
  closure_10 = undefined;
  const _default = tmp13.default;
  class AnimatedInterpolation extends _default {
    constructor(arg0, arg1) {
      tmp = new closure_1_12(require, new.target, this);
      tmp.__isNativeValueNode = true;
      tmp._parent = global;
      tmp._config = require;
      return tmp;
    }
    _getInterpolation() {
      self = this;
      if (!this._interpolation) {
        _config = self._config;
        if (_config.outputRange) {
          if (typeof _config.outputRange[0] === "string") {
            closure_131_0 = _config;
            tmp9 = closure_4;
            num = 2;
            str3 = "Bad output range";
            defaultResult = closure_4.default(_config.outputRange.length >= 2, "Bad output range");
            outputRange = _config.outputRange;
            tmp11 = closure_6;
            mapped = outputRange.map(closure_6);
            closure_131_1 = mapped;
            isColor = mapped[0].isColor;
            closure_131_2 = isColor;
            mapped1 = mapped.map(function() { /* body not rendered: F8161 */ });
            closure_131_3 = mapped1;
            first = mapped1[0];
            closure_131_4 = first.map(function() { /* body not rendered: F8162 */ });
            self._interpolation = isColor ? (function() { /* body not rendered: F8164 */ }) : (function() { /* body not rendered: F8163 */ });
          }
        }
        if (typeof _config.outputRange[0] === "object") {
          outputRange1 = _config.outputRange;
          closure_129_0 = outputRange1;
          tmp3 = globalThis;
          _Array = Array;
          _Array2 = Array;
          from = Array.from;
          ArrayResult = Array(outputRange1.length);
          obj1 = {};
          tmp5 = obj1;
          tmp6 = _config;
          fromResult = from(ArrayResult.keys());
          arraySpreadResult = HermesBuiltin.arraySpread(obj1, _config);
          obj1.inputRange = _config.inputRange;
          obj1.outputRange = fromResult;
          closure_130_0 = undefined;
          closure_130_1 = undefined;
          closure_130_2 = undefined;
          closure_130_3 = undefined;
          closure_130_4 = undefined;
          ({ outputRange: closure_130_0, inputRange: closure_130_1, easing: easing2 } = obj1);
          if (!easing2) {
            tmp8 = closure_3;
            easing2 = closure_3.default.linear;
          }
          closure_130_2 = easing2;
          str2 = "extend";
          closure_130_3 = "extend";
          if (obj1.extrapolateLeft < undefined) {
            closure_130_3 = obj1.extrapolateLeft;
          } else if (obj1.extrapolate < undefined) {
            closure_130_3 = obj1.extrapolate;
          }
          closure_130_4 = "extend";
          if (obj1.extrapolateRight < undefined) {
            closure_130_4 = obj1.extrapolateRight;
          } else if (obj1.extrapolate < undefined) {
            closure_130_4 = obj1.extrapolate;
          }
          closure_129_1 = () => { /* body not rendered: F8159 */ };
          self._interpolation = function _interpolation() { /* body not rendered: F8160 */ };
        } else {
          ({ outputRange: closure_0, inputRange: closure_1, easing } = _config);
          if (!easing) {
            tmp2 = closure_3;
            easing = closure_3.default.linear;
          }
          closure_2 = easing;
          str = "extend";
          closure_3 = "extend";
          if (_config.extrapolateLeft < undefined) {
            closure_3 = _config.extrapolateLeft;
          } else if (_config.extrapolate < undefined) {
            closure_3 = _config.extrapolate;
          }
          closure_4 = "extend";
          if (_config.extrapolateRight < undefined) {
            closure_4 = _config.extrapolateRight;
          } else if (_config.extrapolate < undefined) {
            closure_4 = _config.extrapolate;
          }
          self._interpolation = function _interpolation() { /* body not rendered: F8159 */ };
        }
      }
      return self._interpolation;
    }
    __makeNative(arg0) {
      _parent = this._parent;
      __makeNativeResult = _parent.__makeNative(global);
      __makeNativeResult1 = super_.__makeNative(global);
      return;
    }
    __getValue() {
      _parent = this._parent;
      __getValueResult = _parent.__getValue();
      defaultResult = closure_1_4.default(typeof __getValueResult === "number", "Cannot interpolate an input which is not a number.");
      return this._getInterpolation()(__getValueResult);
    }
    interpolate(arg0) {
      tmp = closure_1_10;
      if (typeof closure_1_10 !== "function") {
        str = "Trying to call a non-function";
        merged = Object.assign();
      }
      tmp2 = new closure_1_12(global, tmp, this, this);
      tmp2.__isNativeValueNode = true;
      tmp2._parent = this;
      tmp2._config = global;
      return tmp2;
    }
    __attach() {
      _parent = this._parent;
      __addChildResult = _parent.__addChild(this);
      __attachResult = super_.__attach();
      return;
    }
    __detach() {
      _parent = this._parent;
      __removeChildResult = _parent.__removeChild(this);
      __detachResult = super_.__detach();
      return;
    }
    __getNativeConfig() {
      self = this;
      outputRange = this._config.outputRange;
      closure_0 = null;
      if (typeof outputRange[0] === "string") {
        mapped = outputRange.map(function() { /* body not rendered: F8165 */ });
      } else {
        mapped = outputRange;
        if (typeof outputRange[0] === "object") {
          str = "platform_color";
          closure_0 = "platform_color";
          mapped = outputRange;
        }
      }
      easing = self._config.easing;
      tmp2 = undefined;
      if (easing != null) {
        tmp3 = closure_3;
        if (easing < closure_3.default.linear) {
          tmp4 = closure_8;
          num = 0;
          tmp2 = closure_8(easing, self._config.outputRange);
        }
      }
      obj = { inputRange: self._config.inputRange, outputRange: mapped, outputType: closure_0, extrapolateLeft: self._config.extrapolateLeft || self._config.extrapolate || "extend", extrapolateRight: self._config.extrapolateRight || self._config.extrapolate || "extend", type: "interpolation", easingStops: tmp2, debugID: self.__getDebugID() };
      return obj;
    }
  }
  closure_10 = AnimatedInterpolation;
  closure_12 = AnimatedInterpolation;
  closure_11 = AnimatedInterpolation.prototype;
  closure_9 = AnimatedInterpolation;
}
