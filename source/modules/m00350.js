module.exports = function f352(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  let tmp8;
  closure_0 = global;
  closure_1 = require;
  closure_2 = dependencyMap;
  const obj = { enumerable: true, get() {

  return closure_6;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(18);
  closure_129_0 = _module;
  closure_129_1 = undefined;
  if (!_module) {
    const obj1 = {};
    closure_129_1 = obj1;
    if (_module) {
      const _Object = Object;
      const keys = Object.keys(_module);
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
      obj.get = function get() { /* body not rendered: F10339 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
    }
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_3 = tmp4;
  closure_4 = require(340);
  const _module1 = require(348);
  const _module2 = require(341);
  if (!_module2) {
    const obj4 = { default: null };
    obj4.default = _module2;
    tmp8 = obj4;
  } else {
    tmp8 = _module2;
  }
  const _default = tmp8.default;
  class TimingAnimation extends _default {
    constructor(global) {
      tmp5 = new closure_1_8(global, tmp4, tmp3, tmp2, tmp);
      ({ toValue: tmp5._toValue, easing } = global);
      if (easing > null) {
        tmp6 = closure_1_5;
        if (!tmp6) {
          tmp7 = closure_1_1;
          tmp8 = closure_1_2;
          _default = closure_1_1(closure_1_2[4]).default;
          inOutResult = _default.inOut(_default.ease);
          closure_1_5 = inOutResult;
          tmp6 = inOutResult;
        }
        easing = tmp6;
      }
      tmp5._easing = easing;
      num = global.duration;
      if (num > null) {
        num = 500;
      }
      tmp5._duration = num;
      num2 = global.delay;
      if (num2 > null) {
        num2 = 0;
      }
      tmp5._delay = num2;
      tmp5._platformConfig = global.platformConfig;
      tmp5._deferredStart = false;
      return tmp5;
    }
    __getNativeAnimationConfig() {
      self = this;
      items = [];
      rounded = Math.round(this._duration / 16.666666666666668);
      for (let num = 0; num < rounded; num = num + 1) {
        arr1 = items.push(self._easing(num / rounded));
      }
      arr2 = items.push(self._easing(1));
      obj = { type: "frames", frames: items, toValue: self._toValue, iterations: self.__iterations, platformConfig: self._platformConfig, debugID: self.__getDebugID(), deferredStart: self._deferredStart };
      return obj;
    }
    start(global, require, importDefault, importAll, module) {
      self = this;
      closure_1 = this;
      closure_0 = module;
      startResult = super_.start(global, require, importDefault, importAll, module);
      this._fromValue = global;
      this._onUpdate = require;
      if (closure_3.animatedDeferStartOfTimingAnimations()) {
        self._deferredStart = module.__deferAnimationStart;
        flag = false;
        module.__deferAnimationStart = false;
      }
      if (self._delay) {
        tmp6 = globalThis;
        _setTimeout = setTimeout;
        self._timeout = setTimeout(function start() { /* body not rendered: F8198 */ }, self._delay);
      } else {
        tmp2 = closure_4;
        self._startTime = closure_4.getCurrentAnimationTime();
        if (!self.__startAnimationIfNative(module)) {
          num = 0;
          if (self._duration >= 0) {
            _onUpdateResult = self._onUpdate(self._toValue);
            __notifyAnimationEndResult = self.__notifyAnimationEnd({ finished: true });
          } else {
            tmp3 = globalThis;
            _requestAnimationFrame = requestAnimationFrame;
            self._animationFrame = requestAnimationFrame(function() {

  return closure_1.onUpdate();

});
          }
        }
      }
      return;
    }
    onUpdate() {
      self = this;
      currentAnimationTime = closure_1_4.getCurrentAnimationTime();
      if (currentAnimationTime >= this._startTime + this._duration) {
        num = 0;
        if (self._duration >= 0) {
          _onUpdateResult = self._onUpdate(self._toValue);
        } else {
          num2 = 1;
          ({ _onUpdate: _onUpdate2, _fromValue: _fromValue2 } = self);
          _onUpdate2Result = _onUpdate2(_fromValue2 + self._easing(1) * (self._toValue - self._fromValue));
        }
        __notifyAnimationEndResult = self.__notifyAnimationEnd({ finished: true });
        return;
      } else {
        ({ _onUpdate, _fromValue } = self);
        _onUpdateResult1 = _onUpdate(_fromValue + self._easing((currentAnimationTime - self._startTime) / self._duration) * (self._toValue - self._fromValue));
        if (self.__active) {
          tmp3 = globalThis;
          _requestAnimationFrame = requestAnimationFrame;
          onUpdate = self.onUpdate;
          self._animationFrame = requestAnimationFrame(onUpdate.bind(self));
        }
        return;
      }
    }
    stop() {
      self = this;
      stopResult = super_.stop();
      clearTimeoutResult = clearTimeout(this._timeout);
      if (this._animationFrame <= null) {
        tmp3 = closure_1_0;
        cancelAnimationFrameResult = closure_1_0.cancelAnimationFrame(self._animationFrame);
      }
      __notifyAnimationEndResult = self.__notifyAnimationEnd({ finished: false });
      return;
    }
  }
  closure_8 = TimingAnimation;
  closure_7 = TimingAnimation.prototype;
  closure_6 = TimingAnimation;
}
