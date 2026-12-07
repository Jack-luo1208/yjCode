function __getNativeAnimationConfig() {
  const self = this;
  const obj = { type: "spring", overshootClamping: this._overshootClamping, restDisplacementThreshold: this._restDisplacementThreshold, restSpeedThreshold: this._restSpeedThreshold, stiffness: this._stiffness, damping: this._damping, mass: this._mass, initialVelocity: null, toValue: null, iterations: null, platformConfig: null, debugID: null };
  let _lastVelocity = this._initialVelocity;
  if (_lastVelocity > null) {
    _lastVelocity = self._lastVelocity;
  }
  obj.initialVelocity = _lastVelocity;
  ({ _toValue: obj.toValue, __iterations: obj.iterations, _platformConfig: obj.platformConfig } = self);
  obj.debugID = self.__getDebugID();
  return obj;
}
