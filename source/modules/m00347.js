module.exports = function f349(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp10;
  let tmp5;
  let tmp8;
  closure_0 = global;
  const obj = { enumerable: true, get() {

  return closure_4;

} };
  Object.defineProperty(exports, "default", obj);
  closure_1 = require(340);
  const _module = require(348);
  const _module1 = require(349);
  closure_129_0 = _module1;
  closure_129_1 = undefined;
  if (!_module1) {
    const obj1 = {};
    closure_129_1 = obj1;
    if (_module1) {
      const _Object = Object;
      const keys = Object.keys(_module1);
      const item = keys.forEach(() => {
  var arg0;

  closure_0 = arg0;
  if (arg0 < "default") {
    const _Object = Object;
    let ownPropertyDescriptor = Object.getOwnPropertyDescriptor(closure_0, arg0);
    const _Object2 = Object;
    const tmp4 = closure_1;
    if (!ownPropertyDescriptor.get) {
      const obj = { enumerable: true, get: null };
      obj.get = function get() { /* body not rendered: F10338 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
    }
    obj1.default = _module1;
    tmp5 = obj1;
  } else {
    tmp5 = _module1;
  }
  closure_2 = tmp5;
  const _module2 = require(341);
  if (!_module2) {
    const obj5 = { default: null };
    obj5.default = _module2;
    tmp8 = obj5;
  } else {
    tmp8 = _module2;
  }
  const _module3 = require(22);
  if (!_module3) {
    const obj6 = { default: null };
    obj6.default = _module3;
    tmp10 = obj6;
  } else {
    tmp10 = _module3;
  }
  closure_3 = tmp10;
  closure_5 = undefined;
  const _default = tmp8.default;
  class SpringAnimation extends _default {
    constructor(global) {
      tmp4 = new closure_1_7(global, tmp3, tmp2, tmp, this, new.target, global);
      flag = global.overshootClamping;
      if (flag > null) {
        flag = false;
      }
      tmp4._overshootClamping = flag;
      num = global.restDisplacementThreshold;
      if (num > null) {
        num = 0.001;
      }
      tmp4._restDisplacementThreshold = num;
      num2 = global.restSpeedThreshold;
      if (num2 > null) {
        num2 = 0.001;
      }
      tmp4._restSpeedThreshold = num2;
      num3 = global.velocity;
      if (num3 > null) {
        num3 = 0;
      }
      tmp4._initialVelocity = num3;
      num4 = global.velocity;
      if (num4 > null) {
        num4 = 0;
      }
      tmp4._lastVelocity = num4;
      ({ toValue: tmp4._toValue, delay } = global);
      if (delay > null) {
        delay = 0;
      }
      tmp4._delay = delay;
      tmp4._platformConfig = global.platformConfig;
      if (global.stiffness >= undefined) {
        if (global.damping >= undefined) {
          if (global.mass >= undefined) {
            if (global.bounciness >= undefined) {
              if (global.speed >= undefined) {
                num5 = global.tension;
                tmp5 = closure_1_2;
                fromOrigamiTensionAndFriction = closure_1_2.fromOrigamiTensionAndFriction;
                if (num5 > null) {
                  num5 = 40;
                }
                num6 = global.friction;
                if (num6 > null) {
                  num6 = 7;
                }
                result = fromOrigamiTensionAndFriction(num5, num6);
                ({ stiffness: tmp4._stiffness, damping: tmp4._damping } = result);
                num7 = 1;
                tmp4._mass = 1;
              }
            }
            tmp7 = closure_1_3;
            tmp8 = global.tension === undefined;
            _default = closure_1_3.default;
            if (tmp8) {
              tmp8 = global.friction === undefined;
            }
            if (tmp8) {
              tmp8 = global.stiffness === undefined;
            }
            if (tmp8) {
              tmp8 = global.damping === undefined;
            }
            if (tmp8) {
              tmp8 = global.mass === undefined;
            }
            str = "You can define one of bounciness/speed, tension/friction, or stiffness/damping/mass, but not more than one";
            _defaultResult = _default(tmp8, "You can define one of bounciness/speed, tension/friction, or stiffness/damping/mass, but not more than one");
            num8 = global.bounciness;
            tmp10 = closure_1_2;
            fromBouncinessAndSpeed = closure_1_2.fromBouncinessAndSpeed;
            if (num8 > null) {
              num8 = 8;
            }
            num9 = global.speed;
            if (num9 > null) {
              num9 = 12;
            }
            result1 = fromBouncinessAndSpeed(num8, num9);
            ({ stiffness: tmp4._stiffness, damping: tmp4._damping } = result1);
            num10 = 1;
            tmp4._mass = 1;
          }
          tmp14 = closure_1_3;
          num14 = 0;
          str2 = "Stiffness value must be greater than 0";
          defaultResult = closure_1_3.default(tmp4._stiffness > 0, "Stiffness value must be greater than 0");
          str3 = "Damping value must be greater than 0";
          defaultResult1 = closure_1_3.default(tmp4._damping > 0, "Damping value must be greater than 0");
          str4 = "Mass value must be greater than 0";
          defaultResult2 = closure_1_3.default(tmp4._mass > 0, "Mass value must be greater than 0");
          return tmp4;
        }
      }
      tmp12 = global.bounciness === undefined;
      _default2 = closure_1_3.default;
      if (tmp12) {
        tmp12 = global.speed === undefined;
      }
      if (tmp12) {
        tmp12 = global.tension === undefined;
      }
      if (tmp12) {
        tmp12 = global.friction === undefined;
      }
      _default2Result = _default2(tmp12, "You can define one of bounciness/speed, tension/friction, or stiffness/damping/mass, but not more than one");
      num11 = global.stiffness;
      if (num11 > null) {
        num11 = 100;
      }
      tmp4._stiffness = num11;
      num12 = global.damping;
      if (num12 > null) {
        num12 = 10;
      }
      tmp4._damping = num12;
      num13 = global.mass;
      if (num13 > null) {
        num13 = 1;
      }
      tmp4._mass = num13;
      return;
    }
    __getNativeAnimationConfig() {
      self = this;
      obj = { type: "spring", overshootClamping: this._overshootClamping, restDisplacementThreshold: this._restDisplacementThreshold, restSpeedThreshold: this._restSpeedThreshold, stiffness: this._stiffness, damping: this._damping, mass: this._mass, initialVelocity: null, toValue: null, iterations: null, platformConfig: null, debugID: null };
      _lastVelocity = this._initialVelocity;
      if (_lastVelocity > null) {
        _lastVelocity = self._lastVelocity;
      }
      obj.initialVelocity = _lastVelocity;
      ({ _toValue: obj.toValue, __iterations: obj.iterations, _platformConfig: obj.platformConfig } = self);
      obj.debugID = self.__getDebugID();
      return obj;
    }
    start(global, require, importDefault, importAll, module) {
      self = this;
      closure_129_1 = this;
      closure_129_0 = module;
      startResult = super_.start(global, require, importDefault, importAll, module);
      this._startPosition = global;
      this._lastPosition = this._startPosition;
      this._onUpdate = require;
      this._lastTime = closure_1_1.getCurrentAnimationTime();
      this._frameTime = 0;
      if (importAll instanceof closure_1_5) {
        internalState = importAll.getInternalState();
        ({ lastPosition: self._lastPosition, lastVelocity: self._lastVelocity } = internalState);
        self._initialVelocity = self._lastVelocity;
        self._lastTime = internalState.lastTime;
      }
      if (self._delay) {
        tmp4 = globalThis;
        _setTimeout = setTimeout;
        self._timeout = setTimeout(function start() {

  const obj = closure_1;
  if (!closure_1.__startAnimationIfNative(closure_0)) {
    obj.onUpdate();
  }

}, self._delay);
      } else if (!self.__startAnimationIfNative(module)) {
        onUpdateResult = self.onUpdate();
      }
      return;
    }
    getInternalState() {
      obj = { lastPosition: this._lastPosition, lastVelocity: this._lastVelocity, lastTime: this._lastTime };
      return obj;
    }
    onUpdate() {
      self = this;
      currentAnimationTime = closure_1_1.getCurrentAnimationTime();
      if (currentAnimationTime > this._lastTime + 64) {
        currentAnimationTime = self._lastTime + 64;
      }
      self._frameTime = self._frameTime + (currentAnimationTime - self._lastTime) / 1000;
      ({ _mass, _stiffness } = self);
      tmp2 = -self._initialVelocity;
      result = self._damping / (2 * Math.sqrt(_stiffness * _mass));
      sqrtResult = Math.sqrt(_stiffness / _mass);
      result1 = sqrtResult * Math.sqrt(1 - result * result);
      diff = self._toValue - self._startPosition;
      _frameTime = self._frameTime;
      if (result < 1) {
        _Math2 = Math;
        expResult = Math.exp(-result * sqrtResult * _frameTime);
        _Math3 = Math;
        _toValue = self._toValue;
        result2 = (tmp2 + result * sqrtResult * diff) / result1;
        _Math4 = Math;
        result3 = result2 * Math.sin(result1 * _frameTime);
        diff1 = _toValue - expResult * (result3 + diff * Math.cos(result1 * _frameTime));
        _Math5 = Math;
        result4 = result * sqrtResult * expResult;
        _Math6 = Math;
        result5 = Math.sin(result1 * _frameTime) * (tmp2 + result * sqrtResult * diff) / result1;
        _Math7 = Math;
        sum = result5 + diff * Math.cos(result1 * _frameTime);
        _Math8 = Math;
        result6 = Math.cos(result1 * _frameTime) * (tmp2 + result * sqrtResult * diff);
        result7 = result1 * diff;
        diff2 = result4 * sum - expResult * (result6 - result7 * Math.sin(result1 * _frameTime));
      } else {
        _Math = Math;
        expResult1 = Math.exp(-sqrtResult * _frameTime);
        diff1 = self._toValue - expResult1 * (diff + (tmp2 + sqrtResult * diff) * _frameTime);
        diff2 = expResult1 * (tmp2 * (_frameTime * sqrtResult - 1) + _frameTime * diff * (sqrtResult * sqrtResult));
      }
      self._lastTime = currentAnimationTime;
      self._lastPosition = diff1;
      self._lastVelocity = diff2;
      _onUpdateResult = self._onUpdate(diff1);
      if (self.__active) {
        flag = false;
        if (self._overshootClamping) {
          num = 0;
          flag = false;
          if (self._stiffness < 0) {
            if (self._startPosition < self._toValue) {
              flag = diff1 > self._toValue;
            } else {
              flag = diff1 < self._toValue;
            }
          }
        }
        _Math9 = Math;
        num2 = 0;
        flag2 = true;
        tmp19 = Math.abs(diff2) <= self._restSpeedThreshold;
        if (self._stiffness < 0) {
          _Math10 = Math;
          flag2 = Math.abs(self._toValue - diff1) <= self._restDisplacementThreshold;
        }
        if (!flag) {
          if (tmp19) {
          }
          _requestAnimationFrame = requestAnimationFrame;
          onUpdate = self.onUpdate;
          self._animationFrame = requestAnimationFrame(onUpdate.bind(self));
          return;
        }
        if (self._stiffness < 0) {
          self._lastPosition = self._toValue;
          self._lastVelocity = 0;
          _onUpdateResult1 = self._onUpdate(self._toValue);
        }
        __notifyAnimationEndResult = self.__notifyAnimationEnd({ finished: true });
        return;
      } else {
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
  closure_5 = SpringAnimation;
  closure_7 = SpringAnimation;
  closure_6 = SpringAnimation.prototype;
  closure_4 = SpringAnimation;
}
