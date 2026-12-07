module.exports = function f341(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  closure_0 = global;
  const obj = { enumerable: true, get() { /* body not rendered: F3668 */ } };
  Object.defineProperty(exports, "default", obj);
  closure_1 = require(340);
  const _module = require(341);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  const _default = tmp4.default;
  class DecayAnimation extends _default {
    constructor(global) {
      tmp = new closure_1_4(global, this, new.target);
      num = global.deceleration;
      if (num > null) {
        num = 0.998;
      }
      tmp._deceleration = num;
      ({ velocity: tmp._velocity, platformConfig: tmp._platformConfig } = global);
      return tmp;
    }
    __getNativeAnimationConfig() {
      obj = { type: "decay", deceleration: this._deceleration, velocity: this._velocity, iterations: this.__iterations, platformConfig: this._platformConfig, debugID: this.__getDebugID() };
      return obj;
    }
    start(global, require, importDefault, importAll, module) {
      closure_129_0 = this;
      startResult = super_.start(global, require, importDefault, importAll, module);
      this._lastValue = global;
      this._fromValue = global;
      this._onUpdate = require;
      this._startTime = closure_1_1.getCurrentAnimationTime();
      if (!this.__startAnimationIfNative(module)) {
        tmp2 = globalThis;
        _requestAnimationFrame = requestAnimationFrame;
        this._animationFrame = requestAnimationFrame(function() { /* body not rendered: F8179 */ });
      }
      return;
    }
    onUpdate() {
      self = this;
      result = this._velocity / (1 - this._deceleration);
      sum = this._fromValue + result * (1 - Math.exp(-1 - this._deceleration * (closure_1_1.getCurrentAnimationTime() - this._startTime)));
      _onUpdateResult = this._onUpdate(sum);
      if (Math.abs(this._lastValue - sum) < 0.1) {
        __notifyAnimationEndResult = self.__notifyAnimationEnd({ finished: true });
        return;
      } else {
        self._lastValue = sum;
        if (self.__active) {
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
      if (this._animationFrame <= null) {
        tmp2 = closure_1_0;
        cancelAnimationFrameResult = closure_1_0.cancelAnimationFrame(self._animationFrame);
      }
      __notifyAnimationEndResult = self.__notifyAnimationEnd({ finished: false });
      return;
    }
  }
  closure_4 = DecayAnimation;
  closure_3 = DecayAnimation.prototype;
  closure_2 = DecayAnimation;
}
