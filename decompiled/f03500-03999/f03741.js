function onUpdate() {
  let _mass;
  let _stiffness;
  let diff1;
  let diff2;
  const self = this;
  let currentAnimationTime = closure_1_1.getCurrentAnimationTime();
  if (currentAnimationTime > this._lastTime + 64) {
    currentAnimationTime = self._lastTime + 64;
  }
  self._frameTime = self._frameTime + (currentAnimationTime - self._lastTime) / 1000;
  ({ _mass, _stiffness } = self);
  const result = self._damping / (2 * Math.sqrt(_stiffness * _mass));
  const sqrtResult = Math.sqrt(_stiffness / _mass);
  const result1 = sqrtResult * Math.sqrt(1 - result * result);
  const diff = self._toValue - self._startPosition;
  const _frameTime = self._frameTime;
  if (result < 1) {
    const _Math2 = Math;
    const expResult = Math.exp(-result * sqrtResult * _frameTime);
    const _Math3 = Math;
    const _toValue = self._toValue;
    const result2 = (tmp2 + result * sqrtResult * diff) / result1;
    const _Math4 = Math;
    const result3 = result2 * Math.sin(result1 * _frameTime);
    diff1 = _toValue - expResult * (result3 + diff * Math.cos(result1 * _frameTime));
    const _Math5 = Math;
    const result4 = result * sqrtResult * expResult;
    const _Math6 = Math;
    const result5 = Math.sin(result1 * _frameTime) * (tmp2 + result * sqrtResult * diff) / result1;
    const _Math7 = Math;
    const sum = result5 + diff * Math.cos(result1 * _frameTime);
    const _Math8 = Math;
    const result6 = Math.cos(result1 * _frameTime) * (tmp2 + result * sqrtResult * diff);
    const result7 = result1 * diff;
    diff2 = result4 * sum - expResult * (result6 - result7 * Math.sin(result1 * _frameTime));
  } else {
    const _Math = Math;
    const expResult1 = Math.exp(-sqrtResult * _frameTime);
    diff1 = self._toValue - expResult1 * (diff + (tmp2 + sqrtResult * diff) * _frameTime);
    diff2 = expResult1 * (tmp2 * (_frameTime * sqrtResult - 1) + _frameTime * diff * (sqrtResult * sqrtResult));
  }
  self._lastTime = currentAnimationTime;
  self._lastPosition = diff1;
  self._lastVelocity = diff2;
  self._onUpdate(diff1);
  if (self.__active) {
    let flag = false;
    if (self._overshootClamping) {
      flag = false;
      if (self._stiffness < 0) {
        if (self._startPosition < self._toValue) {
          flag = diff1 > self._toValue;
        } else {
          flag = diff1 < self._toValue;
        }
      }
    }
    const _Math9 = Math;
    let flag2 = true;
    const tmp19 = Math.abs(diff2) <= self._restSpeedThreshold;
    if (self._stiffness < 0) {
      const _Math10 = Math;
      flag2 = Math.abs(self._toValue - diff1) <= self._restDisplacementThreshold;
    }
    if (!flag) {
      const _requestAnimationFrame = requestAnimationFrame;
      const onUpdate = self.onUpdate;
      self._animationFrame = requestAnimationFrame(onUpdate.bind(self));
    }
    if (self._stiffness < 0) {
      self._lastPosition = self._toValue;
      self._lastVelocity = 0;
      self._onUpdate(self._toValue);
    }
    self.__notifyAnimationEnd({ finished: true });
  }
}
