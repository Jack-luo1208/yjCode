module.exports = function f340(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  let tmp6;
  let tmp8;
  const obj = { enumerable: true, get() {

  return closure_3;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(330);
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
    const obj5 = { default: null };
    obj5.default = _module1;
    tmp6 = obj5;
  } else {
    tmp6 = _module1;
  }
  const _module2 = require(22);
  if (!_module2) {
    const obj6 = { default: null };
    obj6.default = _module2;
    tmp8 = obj6;
  } else {
    tmp8 = _module2;
  }
  closure_1 = tmp8;
  closure_2 = 1;
  const _default = tmp6.default;
  class AnimatedValueXY extends _default {
    constructor(global, require) {
      try {
        point = global;
        tmp4 = require;
        tmp5 = new.target;
        tmp6 = closure_1_5;
      } catch (e) {
        self = this;
        self2 = this;
        tmp7 = require;
        tmp61 = new tmp6(require, tmp3, tmp2, tmp, tmp5, this);
        if (point) {
        } else {
          point = { x: 0, y: 0 };
        }
        tmp8 = tmp61;
        if (typeof point.x !== "number") {
        } else {
          if (typeof point.y === "number") {
            tmp13 = closure_1_0;
            self3 = this;
            self4 = this;
            _default1 = new closure_1_0.default(point.x);
            tmp15 = _default1;
            tmp61.x = _default1;
            self5 = this;
            self6 = this;
            _default2 = new closure_1_0.default(point.y);
            tmp17 = _default2;
            tmp61.y = _default2;
          }
          tmp61._listeners = {};
          if (!require) {
          } else if (!require.useNativeDriver) {
          } else {
            __makeNativeResult = tmp61.__makeNative();
          }
          return tmp61;
        }
        tmp9 = closure_1_1;
        tmp11 = point.x instanceof closure_1_0.default;
        _default = closure_1_1.default;
        if (!tmp11) {
        } else {
          tmp11 = point.y instanceof tmp10.default;
        }
        str = "AnimatedValueXY must be initialized with an object of numbers or AnimatedValues.";
        _defaultResult = _default(tmp11, "AnimatedValueXY must be initialized with an object of numbers or AnimatedValues.");
        ({ x: obj.x, y: obj.y } = point);
      }
      return;
    }
    setValue(global) {
      x = this.x;
      setValueResult = x.setValue(global.x);
      y = this.y;
      setValueResult1 = y.setValue(global.y);
      return;
    }
    setOffset(global) {
      x = this.x;
      setOffsetResult = x.setOffset(global.x);
      y = this.y;
      setOffsetResult1 = y.setOffset(global.y);
      return;
    }
    flattenOffset() {
      x = this.x;
      flattenOffsetResult = x.flattenOffset();
      y = this.y;
      flattenOffsetResult1 = y.flattenOffset();
      return;
    }
    extractOffset() {
      try {
        self = this;
        extractOffset = this.x.extractOffset;
      } catch (e) {
        extractOffsetResult = extractOffset();
        y = self.y;
        extractOffsetResult1 = y.extractOffset();
        return;
      }
      return;
    }
    __getValue() {
      point = { x: null, y: null };
      x = this.x;
      point.x = x.__getValue();
      y = this.y;
      point.y = y.__getValue();
      return point;
    }
    resetAnimation(global) {
      self = this;
      x = this.x;
      resetAnimationResult = x.resetAnimation();
      y = this.y;
      resetAnimationResult1 = y.resetAnimation();
      if (global) {
        tmp3 = global(self.__getValue());
      }
      return;
    }
    stopAnimation(global) {
      self = this;
      x = this.x;
      stopAnimationResult = x.stopAnimation();
      y = this.y;
      stopAnimationResult1 = y.stopAnimation();
      if (global) {
        tmp3 = global(self.__getValue());
      }
      return;
    }
    addListener(global) {
      closure_129_1 = this;
      closure_129_0 = global;
      tmp = +closure_1_2;
      closure_1_2 = tmp + 1;
      StringResult = String(tmp);
      jointCallback = function jointCallback() {
  var arg0;

  closure_0(closure_1.__getValue());

};
      point = { x: x.addListener(jointCallback), y: null };
      ({ x, _listeners } = this);
      y = this.y;
      point.y = y.addListener(jointCallback);
      _listeners[StringResult] = point;
      return StringResult;
    }
    removeListener(global) {
      x = this.x;
      tmp = global;
      removeListenerResult = x.removeListener(this._listeners[global].x);
      y = this.y;
      removeListenerResult1 = y.removeListener(this._listeners[global].y);
      delete this._listeners[tmp];
      return;
    }
    removeAllListeners() {
      x = this.x;
      removeAllListenersResult = x.removeAllListeners();
      y = this.y;
      removeAllListenersResult1 = y.removeAllListeners();
      this._listeners = {};
      return;
    }
    getLayout() {
      rect = { left: this.x, top: this.y };
      return rect;
    }
    getTranslateTransform() {
      obj = { translateX: this.x };
      items = [, ];
      items[0] = obj;
      items[1] = { translateY: this.y };
      return items;
    }
    __attach() {
      x = this.x;
      __addChildResult = x.__addChild(this);
      y = this.y;
      __addChildResult1 = y.__addChild(this);
      __attachResult = super_.__attach();
      return;
    }
    __detach() {
      x = this.x;
      __removeChildResult = x.__removeChild(this);
      y = this.y;
      __removeChildResult1 = y.__removeChild(this);
      __detachResult = super_.__detach();
      return;
    }
    __makeNative(global) {
      x = this.x;
      __makeNativeResult = x.__makeNative(global);
      y = this.y;
      __makeNativeResult1 = y.__makeNative(global);
      __makeNativeResult2 = super_.__makeNative(global);
      return;
    }
  }
  closure_5 = AnimatedValueXY;
  closure_4 = AnimatedValueXY.prototype;
  closure_3 = AnimatedValueXY;
}
