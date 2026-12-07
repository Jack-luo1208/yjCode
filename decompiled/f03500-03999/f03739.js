function start(arg0, arg1, arg2, arg3, arg4) {
  const self = this;
  closure_129_1 = this;
  closure_129_0 = arg4;
  super_.start(arg0, arg1, arg2, arg3, arg4);
  this._startPosition = arg0;
  this._lastPosition = this._startPosition;
  this._onUpdate = arg1;
  this._lastTime = closure_1_1.getCurrentAnimationTime();
  this._frameTime = 0;
  if (arg3 instanceof closure_1_5) {
    const internalState = arg3.getInternalState();
    ({ lastPosition: self._lastPosition, lastVelocity: self._lastVelocity } = internalState);
    self._initialVelocity = self._lastVelocity;
    self._lastTime = internalState.lastTime;
  }
  if (self._delay) {
    const _setTimeout = setTimeout;
    self._timeout = setTimeout(function start() { /* body not rendered: F8195 */ }, self._delay);
  } else if (!self.__startAnimationIfNative(arg4)) {
    self.onUpdate();
  }
}
