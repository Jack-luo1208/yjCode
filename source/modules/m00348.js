module.exports = function f350(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    closure_6 = function processColor() {
  var arg0;

  if (arg0 < undefined) {
    if (arg0 < null) {
      const tmp = arg0 && typeof arg0.r === "number" && typeof arg0.g === "number" && typeof arg0.b === "number" && typeof arg0.a === "number";
      if (tmp) {
        return arg0;
      } else {
        const defaultResult = closure_0.default(arg0);
        if (defaultResult < undefined) {
          if (defaultResult < null) {
            if (typeof defaultResult === "object") {
              const processColorObjectResult = closure_1.processColorObject(defaultResult);
              if (processColorObjectResult <= null) {
                return processColorObjectResult;
              }
            } else if (typeof defaultResult === "number") {
              const obj = { r: null, g: null, b: null, a: null };
              obj.r = (defaultResult & 4278190080) >>> 24;
              obj.g = (defaultResult & 16711680) >>> 16;
              obj.b = (defaultResult & 65280) >>> 8;
              obj.a = (defaultResult & 255) / 255;
              return obj;
            }
            return null;
          }
        }
        return null;
      }
    }
  }
  return null;

};
  } catch (e) {
    let tmp8;
    let tmp10;
    let tmp12;
    const _Object = Object;
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_7;

};
    Object.defineProperty(exports, "default", obj);
    exports.getRgbaValueAndNativeColor = function getRgbaValueAndNativeColor() {
  var arg0;

  let tmp = closure_6(arg0);
  if (tmp > null) {
    tmp = closure_5;
  }
  const tmp2 = tmp && typeof tmp.r === "number" && typeof tmp.g === "number" && typeof tmp.b === "number" && typeof tmp.a === "number";
  if (tmp2) {
    const obj1 = { rgbaValue: null };
    obj1.rgbaValue = tmp;
    return obj1;
  } else {
    const obj = { nativeColor: null, rgbaValue: null };
    obj.nativeColor = tmp;
    obj.rgbaValue = closure_5;
    return obj;
  }

};
    const _module = require(323);
    if (!_module) {
      const obj1 = { default: null };
      obj1.default = _module;
      tmp8 = obj1;
    } else {
      tmp8 = _module;
    }
    const _module1 = require(63);
    if (!_module1) {
      const obj6 = { default: null };
      obj6.default = _module1;
      tmp10 = obj6;
    } else {
      tmp10 = _module1;
    }
    closure_0 = tmp10;
    closure_1 = require(65);
    const _module2 = require(330);
    closure_2 = _module2;
    if (!_module2) {
      const obj7 = { default: null };
      obj7.default = _module2;
      tmp12 = obj7;
    } else {
      tmp12 = _module2;
    }
    closure_3 = tmp12;
    const _module3 = require(336);
    if (!_module3) {
      const obj8 = { default: null };
      obj8.default = _module3;
      let tmp14 = obj8;
    } else {
      tmp14 = _module3;
    }
    closure_4 = tmp8.default.API;
    closure_5 = { r: 0, g: 0, b: 0, a: 1 };
    class AnimatedColor extends _default {
      constructor(global, require) {
        tmp4 = global;
        obj = new closure_1_9(require, tmp3, tmp2, new.target, tmp, this, require);
        obj._suspendCallbacks = 0;
        if (global > null) {
          tmp4 = closure_1_5;
        }
        tmp5 = tmp4;
        if (tmp5) {
          tmp6 = closure_1_3;
          tmp5 = tmp4.r instanceof closure_1_3.default;
        }
        if (tmp5) {
          tmp7 = closure_1_3;
          tmp5 = tmp4.g instanceof closure_1_3.default;
        }
        if (tmp5) {
          tmp8 = closure_1_3;
          tmp5 = tmp4.b instanceof closure_1_3.default;
        }
        if (tmp5) {
          tmp9 = closure_1_3;
          tmp5 = tmp4.a instanceof closure_1_3.default;
        }
        if (tmp5) {
          ({ r: obj.r, g: obj.g, b: obj.b, a: obj.a } = tmp4);
        } else {
          tmp10 = closure_1_6;
          tmp11 = closure_1_6(tmp4);
          if (tmp11 > null) {
            tmp11 = closure_1_5;
          }
          tmp12 = tmp11 && typeof tmp11.r === "number" && typeof tmp11.g === "number" && typeof tmp11.b === "number" && typeof tmp11.a === "number";
          if (tmp12) {
            obj1 = { rgbaValue: null };
            obj1.rgbaValue = tmp11;
            obj4 = obj1;
          } else {
            obj4 = { nativeColor: null, rgbaValue: null };
            obj4.nativeColor = tmp11;
            tmp13 = closure_1_5;
            obj4.rgbaValue = closure_1_5;
          }
          ({ rgbaValue, nativeColor } = obj4);
          if (nativeColor) {
            obj.nativeColor = nativeColor;
          }
          tmp14 = closure_1_3;
          self = this;
          self2 = this;
          _default = new closure_1_3.default(rgbaValue.r);
          tmp16 = _default;
          obj.r = _default;
          self3 = this;
          self4 = this;
          _default1 = new closure_1_3.default(rgbaValue.g);
          tmp18 = _default1;
          obj.g = _default1;
          self5 = this;
          self6 = this;
          _default2 = new closure_1_3.default(rgbaValue.b);
          tmp20 = _default2;
          obj.b = _default2;
          self7 = this;
          self8 = this;
          _default3 = new closure_1_3.default(rgbaValue.a);
          tmp22 = _default3;
          obj.a = _default3;
        }
        useNativeDriver = undefined;
        if (require != null) {
          useNativeDriver = require.useNativeDriver;
        }
        if (useNativeDriver) {
          __makeNativeResult = obj.__makeNative();
        }
        return obj;
      }
      setValue(global) {
        self = this;
        closure_129_2 = this;
        closure_129_1 = false;
        if (this.__isNative) {
          str = self.__getNativeTag();
          tmp = closure_1_4;
          result = closure_1_4.setWaitingForIdentifier(str.toString());
        }
        tmp3 = closure_1_6(global);
        if (tmp3 > null) {
          tmp3 = closure_1_5;
        }
        closure_129_0 = tmp3;
        result1 = self._withSuspendedCallbacks(function() {

  let r;
  let tmp2;
  try {
    const tmp = closure_0;
    tmp2 = closure_0;
    if (tmp2) {
      r = tmp.r;
    }
    if (tmp2) {
      tmp2 = typeof tmp.g === "number";
    }
    if (tmp2) {
      tmp2 = typeof tmp.b === "number";
    }
    if (tmp2) {
      tmp2 = typeof tmp.a === "number";
    }
    const tmp3 = closure_2;
    if (tmp2) {
      const r1 = tmp3.r;
      r1.setValue(tmp.r);
      const g = tmp3.g;
      g.setValue(tmp.g);
      const b = tmp3.b;
      b.setValue(tmp.b);
      const a = tmp3.a;
      a.setValue(tmp.a);
      if (tmp3.nativeColor <= null) {
        tmp3.nativeColor = null;
        closure_1 = true;
      }
    } else if (tmp3.nativeColor < tmp) {
      tmp3.nativeColor = tmp;
      closure_1 = true;
    }
  } catch (e) {
    tmp2 = typeof r === "number";
  }

});
        if (self.__isNative) {
          str2 = self.__getNativeTag();
          tmp7 = closure_129_1;
          if (tmp7) {
            tmp8 = closure_1_4;
            result2 = closure_1_4.updateAnimatedNodeConfig(str2, self.__getNativeConfig());
          }
          tmp10 = closure_1_4;
          result3 = closure_1_4.unsetWaitingForIdentifier(str2.toString());
        } else {
          tmp5 = closure_1_2;
          flushValueResult = closure_1_2.flushValue(self);
        }
        __callListenersResult = self.__callListeners(self.__getValue());
        return;
      }
      setOffset(global) {
        r = this.r;
        setOffsetResult = r.setOffset(global.r);
        g = this.g;
        setOffsetResult1 = g.setOffset(global.g);
        b = this.b;
        setOffsetResult2 = b.setOffset(global.b);
        a = this.a;
        setOffsetResult3 = a.setOffset(global.a);
        return;
      }
      flattenOffset() {
        r = this.r;
        flattenOffsetResult = r.flattenOffset();
        g = this.g;
        flattenOffsetResult1 = g.flattenOffset();
        b = this.b;
        flattenOffsetResult2 = b.flattenOffset();
        a = this.a;
        flattenOffsetResult3 = a.flattenOffset();
        return;
      }
      extractOffset() {
        r = this.r;
        extractOffsetResult = r.extractOffset();
        g = this.g;
        extractOffsetResult1 = g.extractOffset();
        b = this.b;
        extractOffsetResult2 = b.extractOffset();
        a = this.a;
        extractOffsetResult3 = a.extractOffset();
        return;
      }
      stopAnimation(global) {
        self = this;
        r = this.r;
        stopAnimationResult = r.stopAnimation();
        g = this.g;
        stopAnimationResult1 = g.stopAnimation();
        b = this.b;
        stopAnimationResult2 = b.stopAnimation();
        a = this.a;
        stopAnimationResult3 = a.stopAnimation();
        if (global) {
          tmp5 = global(self.__getValue());
        }
        return;
      }
      resetAnimation(global) {
        self = this;
        r = this.r;
        resetAnimationResult = r.resetAnimation();
        g = this.g;
        resetAnimationResult1 = g.resetAnimation();
        b = this.b;
        resetAnimationResult2 = b.resetAnimation();
        a = this.a;
        resetAnimationResult3 = a.resetAnimation();
        if (global) {
          tmp5 = global(self.__getValue());
        }
        return;
      }
      __getValue() {
        self = this;
        if (this.nativeColor <= null) {
          return self.nativeColor;
        } else {
          ({ r, g } = self);
          __getValueResult = r.__getValue();
          b = self.b;
          __getValueResult1 = g.__getValue();
          a = self.a;
          __getValueResult2 = b.__getValue();
          tmp4 = globalThis;
          _HermesInternal = HermesInternal;
          str = ")";
          str2 = ", ";
          str3 = "rgba(";
          str4 = ", ";
          str5 = ", ";
          str6 = ", ";
          return "rgba(" + __getValueResult + ", " + __getValueResult1 + ", " + __getValueResult2 + ", " + a.__getValue() + ")";
        }
      }
      __attach() {
        r = this.r;
        __addChildResult = r.__addChild(this);
        g = this.g;
        __addChildResult1 = g.__addChild(this);
        b = this.b;
        __addChildResult2 = b.__addChild(this);
        a = this.a;
        __addChildResult3 = a.__addChild(this);
        __attachResult = super_.__attach();
        return;
      }
      __detach() {
        r = this.r;
        __removeChildResult = r.__removeChild(this);
        g = this.g;
        __removeChildResult1 = g.__removeChild(this);
        b = this.b;
        __removeChildResult2 = b.__removeChild(this);
        a = this.a;
        __removeChildResult3 = a.__removeChild(this);
        __detachResult = super_.__detach();
        return;
      }
      _withSuspendedCallbacks(global) {
        this._suspendCallbacks = this._suspendCallbacks + 1;
        tmp = global();
        this._suspendCallbacks = this._suspendCallbacks - 1;
        return;
      }
      __callListeners(global) {
        if (this._suspendCallbacks >= 0) {
          tmp2 = global;
          tmp3 = closure_1_8;
          __callListenersResult = super_.__callListeners(global);
        }
        return;
      }
      __makeNative(global) {
        r = this.r;
        __makeNativeResult = r.__makeNative(global);
        g = this.g;
        __makeNativeResult1 = g.__makeNative(global);
        b = this.b;
        __makeNativeResult2 = b.__makeNative(global);
        a = this.a;
        __makeNativeResult3 = a.__makeNative(global);
        __makeNativeResult4 = super_.__makeNative(global);
        return;
      }
      __getNativeConfig() {
        obj = { type: "color", r: null, g: null, b: null, a: null, nativeColor: this.nativeColor, debugID: this.__getDebugID() };
        r = this.r;
        obj.r = r.__getNativeTag();
        g = this.g;
        obj.g = g.__getNativeTag();
        b = this.b;
        obj.b = b.__getNativeTag();
        a = this.a;
        obj.a = a.__getNativeTag();
        return obj;
      }
    }
    closure_9 = AnimatedColor;
    closure_8 = AnimatedColor.prototype;
    closure_7 = AnimatedColor;
  }
}
