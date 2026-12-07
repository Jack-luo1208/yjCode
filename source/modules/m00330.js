module.exports = function f332(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp11;
  let tmp4;
  let tmp6;
  let tmp9;
  const obj = { enumerable: true, get() {

  return closure_3;

} };
  Object.defineProperty(exports, "default", obj);
  exports.flushValue = function flushValue() { /* body not rendered: F3558 */ };
  const _module = require(323);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  const _module1 = require(18);
  closure_129_0 = _module1;
  closure_129_1 = undefined;
  if (!_module1) {
    const obj6 = {};
    closure_129_1 = obj6;
    if (_module1) {
      const _Object = Object;
      const keys = Object.keys(_module1);
      const item = keys.forEach(function() {
  var arg0;

  closure_0 = arg0;
  if (arg0 < "default") {
    const _Object = Object;
    let ownPropertyDescriptor = Object.getOwnPropertyDescriptor(closure_0, arg0);
    const _Object2 = Object;
    const tmp4 = closure_1;
    if (!ownPropertyDescriptor.get) {
      const obj = { enumerable: true, get: null };
      obj.get = function get() { /* body not rendered: F10325 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
    }
    obj6.default = _module1;
    tmp6 = obj6;
  } else {
    tmp6 = _module1;
  }
  closure_0 = tmp6;
  const _module2 = require(331);
  if (!_module2) {
    const obj7 = { default: null };
    obj7.default = _module2;
    tmp9 = obj7;
  } else {
    tmp9 = _module2;
  }
  closure_1 = tmp9;
  const _module3 = require(336);
  if (!_module3) {
    const obj8 = { default: null };
    obj8.default = _module3;
    tmp11 = obj8;
  } else {
    tmp11 = _module3;
  }
  closure_2 = tmp4.default.API;
  const _default = tmp11.default;
  class AnimatedValue extends _default {
    constructor(global, require) {
      obj = new closure_1_5(require, new.target, this, global, tmp, require);
      obj.__isNativeValueNode = true;
      if (typeof global !== "number") {
        tmp4 = globalThis;
        _Error = Error;
        self = this;
        str = "AnimatedValue: Attempting to set value to undefined";
        self2 = this;
        error = new Error("AnimatedValue: Attempting to set value to undefined");
        tmp6 = error;
        throw error;
      } else {
        obj._value = global;
        obj._startingValue = global;
        num = 0;
        obj._offset = 0;
        obj.__deferAnimationStart = closure_1_0.animatedDeferStartOfTimingAnimations();
        tmp2 = null;
        obj._animation = null;
        if (require) {
          if (require.useNativeDriver) {
            __makeNativeResult = obj.__makeNative();
          }
        }
        return obj;
      }
    }
    __detach() {
      self = this;
      closure_129_0 = this;
      if (this.__isNative) {
        tmp = closure_1_2;
        value = closure_1_2.getValue(self.__getNativeTag(), () => {
  var arg0;

  closure_0._value = arg0 - closure_0._offset;

});
      }
      stopAnimationResult = self.stopAnimation();
      __detachResult = super_.__detach();
      return;
    }
    __getValue() {
      return this._value + this._offset;
    }
    addListener(global) {
      return super_.addListener(global);
    }
    setValue(global) {
      self = this;
      if (this._animation) {
        _animation = self._animation;
        stopResult = _animation.stop();
        tmp2 = null;
        self._animation = null;
      }
      _updateValueResult = self._updateValue(global, !self.__isNative);
      if (self.__isNative) {
        str = self.__getNativeTag();
        str1 = str.toString();
        tmp5 = closure_1_2;
        result = closure_1_2.setWaitingForIdentifier(str1);
        setAnimatedNodeValueResult = closure_1_2.setAnimatedNodeValue(self.__getNativeTag(), global);
        result1 = closure_1_2.unsetWaitingForIdentifier(str1);
      }
      return;
    }
    setOffset(global) {
      self = this;
      this._offset = global;
      if (this.__isNative) {
        tmp = closure_1_2;
        result = closure_1_2.setAnimatedNodeOffset(self.__getNativeTag(), global);
      }
      return;
    }
    flattenOffset() {
      self = this;
      this._value = this._value + this._offset;
      this._offset = 0;
      if (this.__isNative) {
        tmp = closure_1_2;
        result = closure_1_2.flattenAnimatedNodeOffset(self.__getNativeTag());
      }
      return;
    }
    extractOffset() {
      self = this;
      this._offset = this._offset + this._value;
      this._value = 0;
      if (this.__isNative) {
        str = self.__getNativeTag();
        str1 = str.toString();
        tmp2 = closure_1_2;
        result = closure_1_2.setWaitingForIdentifier(str1);
        result1 = closure_1_2.extractAnimatedNodeOffset(self.__getNativeTag());
        result2 = closure_1_2.unsetWaitingForIdentifier(str1);
      }
      return;
    }
    stopAnimation(global) {
      self = this;
      stopTrackingResult = this.stopTracking();
      if (this._animation) {
        _animation = self._animation;
        stopResult = _animation.stop();
      }
      self._animation = null;
      if (global) {
        if (self.__isNative) {
          tmp4 = closure_1_2;
          value = closure_1_2.getValue(self.__getNativeTag(), global);
        } else {
          tmp3 = global(self.__getValue());
        }
      }
      return;
    }
    resetAnimation(global) {
      self = this;
      stopAnimationResult = this.stopAnimation(global);
      this._value = this._startingValue;
      if (this.__isNative) {
        tmp2 = closure_1_2;
        setAnimatedNodeValueResult = closure_1_2.setAnimatedNodeValue(self.__getNativeTag(), self._startingValue);
      }
      return;
    }
    __onAnimatedValueUpdateReceived(global, require) {
      try {
        self = this;
        tmp = require;
        flag = false;
        _updateValue = this._updateValue;
      } catch (e) {
        tmp2 = global;
        _updateValueResult = _updateValue(global, false);
        tmp4 = null;
        if (require > null) {
        } else {
          self._offset = require;
        }
        return;
      }
      return;
    }
    interpolate(global) {
      _default = new closure_1_1.default(this, global);
      return _default;
    }
    animate(global, require) {
      self = this;
      closure_1 = this;
      closure_0 = require;
      _animation = this._animation;
      if (_animation) {
        _animation2 = self._animation;
        stopResult = _animation2.stop();
      }
      self._animation = global;
      startResult = global.start(self._value, () => {
  var arg0;

  closure_1._updateValue(arg0, true);

}, () => { /* body not rendered: F8158 */ }, _animation, self);
      return;
    }
    stopTracking() {
      self = this;
      if (this._tracking) {
        _tracking = self._tracking;
        __detachResult = _tracking.__detach();
      }
      self._tracking = null;
      return;
    }
    track(global) {
      stopTrackingResult = this.stopTracking();
      this._tracking = global;
      if (this._tracking) {
        _tracking = this._tracking;
        updateResult = _tracking.update();
      }
      return;
    }
    _updateValue(global, require) {
      if (global >= undefined) {
        tmp6 = globalThis;
        _Error = Error;
        self3 = this;
        str = "AnimatedValue: Attempting to set value to undefined";
        self4 = this;
        error = new Error("AnimatedValue: Attempting to set value to undefined");
        tmp8 = error;
        throw error;
      } else {
        self5 = this;
        tmp9 = require;
        this._value = global;
        if (require) {
          findAnimatedStyles = function findAnimatedStyles() {
  var arg0;

  if (typeof arg0.update === "function") {
    closure_0.add(arg0);
  } else {
    const __getChildrenResult = arg0.__getChildren();
    const item = __getChildrenResult.forEach(closure_1);
  }

};
          closure_1 = findAnimatedStyles;
          tmp = globalThis;
          _Set = Set;
          self = this;
          self2 = this;
          set = new Set();
          tmp2 = set;
          closure_0 = set;
          if (typeof self5.update === "function") {
            addResult = set.add(self5);
          } else {
            __getChildrenResult = self5.__getChildren();
            item = __getChildrenResult.forEach(findAnimatedStyles);
          }
          item1 = set.forEach(() => { /* body not rendered: F8155 */ });
        }
        __callListenersResult = self5.__callListeners(self5.__getValue());
        return;
      }
    }
    __getNativeConfig() {
      obj = { type: "value", value: this._value, offset: this._offset, debugID: this.__getDebugID() };
      return obj;
    }
  }
  closure_5 = AnimatedValue;
  closure_4 = AnimatedValue.prototype;
  closure_3 = AnimatedValue;
}
