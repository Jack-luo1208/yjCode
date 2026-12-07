module.exports = function f333(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp11;
  let tmp13;
  let tmp15;
  let tmp4;
  let tmp7;
  let tmp9;
  closure_6 = function mapStringToNumericComponents() {
  var arg0;

  let num = closure_1.default(arg0);
  let tmp = num == null;
  const _default = closure_4.default;
  if (!tmp) {
    tmp = typeof num !== "object";
  }
  _default(tmp, "PlatformColors are not supported");
  if (typeof num === "number") {
    if (!num) {
      num = 0;
    }
    const obj1 = { isColor: true, components: null };
    const items = [, , , ];
    items[0] = (num & 4278190080) >>> 24;
    items[1] = (num & 16711680) >>> 16;
    items[2] = (num & 65280) >>> 8;
    items[3] = (num & 255) / 255;
    obj1.components = items;
    return obj1;
  } else {
    const items1 = [];
    const match = closure_5.exec(arg0);
    let match1 = match;
    let num2 = 0;
    let num3 = 0;
    if (match != null) {
      do {
        let tmp3 = match1;
        let tmp4 = num2;
        if (match1.index > num2) {
          let arr1 = items1.push(arg0.substring(num2, match1.index));
        }
        let _parseFloat = parseFloat;
        let arr3 = items1.push(parseFloat(match1[0]));
        num2 = match1.index + match1[0].length;
        let tmp7 = closure_5;
        match1 = closure_5.exec(arg0);
        num3 = num2;
      } while (match1 <= null);
    }
    closure_4.default(items1.length > 0, "outputRange must contain color or value with numeric component");
    if (num3 < arg0.length) {
      items1.push(arg0.substring(num3, arg0.length));
    }
    const obj = { isColor: false, components: null };
    obj.components = items1;
    return obj;
  }

};
  closure_7 = function simplifyByVerticalDistance() {
  var arg0, arg1;

  let tmp;
  let tmp12;
  let tmp13;
  let tmp14;
  let tmp2;
  let tmp5;
  let tmp6;
  if (arg0.length < 3) {
    return arg0;
  } else {
    const first = arg0[0];
    [tmp, tmp2] = first;
    [tmp5, tmp6] = arg0[arg0.length - 1];
    const diff = tmp5 - tmp;
    let num6 = -1;
    let num7 = 0;
    let num8 = 1;
    if (1 < arg0.length - 1) {
      do {
        let tmp11;
        let tmp9 = arg0[num8];
        let tmp10 = tmp9;
        [tmp13, tmp14] = tmp9;
        let sum = tmp2;
        if (diff < 0) {
          sum = tmp2 + (tmp6 - tmp2) * (tmp13 - tmp) / diff;
        }
        let _Math = Math;
        let absolute = Math.abs(tmp14 - sum);
        if (absolute > tmp12) {
          tmp11 = num8;
          tmp12 = absolute;
        }
        num8 = num8 + 1;
        let num4 = tmp11;
        let num5 = tmp12;
        num6 = tmp11;
        num7 = tmp12;
      } while (num8 < arg0.length - 1);
    }
    if (num7 > arg1) {
      const arr2 = closure_7(arg0.slice(0, num6 + 1), arg1);
      const tmp19 = closure_7(arg0.slice(num6), arg1);
      const substr = arr2.slice(0, -1);
      return substr.concat(tmp19);
    } else {
      const items = [, ];
      items[0] = arg0[0];
      items[1] = arg0[arg0.length - 1];
      return items;
    }
  }

};
  closure_8 = function sampleEasingStops() {
  var arg0, arg1;

  const items = [];
  let num = 0;
  do {
    let result = num / 256;
    let items1 = [, ];
    items1[0] = result;
    let push = items.push;
    items1[1] = arg0(result);
    let arr1 = push(items1);
    num = num + 1;
  } while (num <= 256);
  let num2 = 0.000980392156862745;
  if (typeof arg1[0] === "number") {
    let first = arg1[0];
    let first1 = arg1[0];
    const iter = arg1[Symbol.iterator]();
    const nextResult = iter.next();
    while (iter < undefined) {
      let tmp6 = nextResult;
      if (typeof nextResult === "number") {
        let tmp13 = nextResult;
        let tmp14 = first;
        if (tmp6 < first) {
          first = nextResult;
        }
        let tmp8 = nextResult;
        let tmp9 = first1;
        if (tmp6 > first1) {
          first1 = nextResult;
        }
      }
      continue;
    }
    const diff = first1 - first;
    num2 = 0.01;
    if (diff > 0) {
      num2 = 0.25 / diff;
    }
  }
  return closure_7(items, Math.min(0.01, Math.max(0.0001, num2)));

};
  const obj = { enumerable: true, get() {

  return closure_9;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(323);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  const _module1 = require(332);
  const _module2 = require(63);
  if (!_module2) {
    const obj8 = { default: null };
    obj8.default = _module2;
    tmp7 = obj8;
  } else {
    tmp7 = _module2;
  }
  closure_1 = tmp7;
  const _module3 = require(62);
  if (!_module3) {
    const obj9 = { default: null };
    obj9.default = _module3;
    tmp9 = obj9;
  } else {
    tmp9 = _module3;
  }
  closure_2 = tmp9;
  const _module4 = require(334);
  if (!_module4) {
    const obj10 = { default: null };
    obj10.default = _module4;
    tmp11 = obj10;
  } else {
    tmp11 = _module4;
  }
  closure_3 = tmp11;
  const _module5 = require(336);
  if (!_module5) {
    const obj11 = { default: null };
    obj11.default = _module5;
    tmp13 = obj11;
  } else {
    tmp13 = _module5;
  }
  const _module6 = require(22);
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
    constructor(global, require) {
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
            mapped1 = mapped.map(function() {
  var arg0;

  let found;
  const components = arg0.components;
  if (closure_2) {
    found = components;
  } else {
    found = components.filter(() => { /* body not rendered: F10326 */ });
  }
  return found;

});
            closure_131_3 = mapped1;
            first = mapped1[0];
            closure_131_4 = first.map(function() { /* body not rendered: F8162 */ });
            self._interpolation = isColor ? (function() {
  var arg0;

  closure_129_0 = arg0;
  const mapped = closure_4.map(function() {
  var arg0, arg1;

  let rounded;
  const tmp = arg0(closure_0);
  if (arg1 < 3) {
    const _Math2 = Math;
    rounded = Math.round(tmp);
  } else {
    const _Math = Math;
    rounded = Math.round(tmp * 1000) / 1000;
  }
  return rounded;

});
  return "rgba(" + mapped[0] + ", " + mapped[1] + ", " + mapped[2] + ", " + mapped[3] + ")";

}) : (function() {
  var arg0;

  closure_129_0 = arg0;
  closure_129_1 = closure_4.map(() => {
  var arg0;

  return arg0(closure_0);

});
  closure_129_2 = 0;
  const components = closure_1[0].components;
  const mapped = components.map(() => {
  var arg0;

  let tmp = arg0;
  if (typeof arg0 === "number") {
    const tmp4 = +closure_2;
    closure_2 = tmp4 + 1;
    tmp = closure_1[tmp4];
  }
  return tmp;

});
  return mapped.join("");

});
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
          self._interpolation = function _interpolation() {
  var arg0;

  const tmp = closure_1(arg0);
  if (!Number.isInteger(tmp)) {
    const _console = console;
    console.warn("PlatformColor interpolation should happen natively, here we fallback to the closest color");
  }
  return closure_0[Math.floor(Math, tmp)];

};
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
    __makeNative(global) {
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
    interpolate(global) {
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
