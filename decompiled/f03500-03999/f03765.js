function start(arg0, arg1, arg2, arg3, arg4) {
  const self = this;
  closure_1 = this;
  closure_0 = arg4;
  super_.start(arg0, arg1, arg2, arg3, arg4);
  this._fromValue = arg0;
  this._onUpdate = arg1;
  if (closure_3.animatedDeferStartOfTimingAnimations()) {
    self._deferredStart = arg4.__deferAnimationStart;
    arg4.__deferAnimationStart = false;
  }
  if (self._delay) {
    const _setTimeout = setTimeout;
    self._timeout = setTimeout(function start() { /* body not rendered: F8198 */ }, self._delay);
  } else {
    self._startTime = closure_4.getCurrentAnimationTime();
    if (!self.__startAnimationIfNative(arg4)) {
      if (self._duration >= 0) {
        self._onUpdate(self._toValue);
        self.__notifyAnimationEnd({ finished: true });
      } else {
        const _requestAnimationFrame = requestAnimationFrame;
        self._animationFrame = requestAnimationFrame(function() { /* body not rendered: F10340 */ });
      }
    }
  }
}
