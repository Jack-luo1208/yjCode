function stopAnimation(arg0) {
  const self = this;
  this.stopTracking();
  if (this._animation) {
    const _animation = self._animation;
    _animation.stop();
  }
  self._animation = null;
  if (arg0) {
    if (self.__isNative) {
      const value = closure_1_2.getValue(self.__getNativeTag(), arg0);
    } else {
      arg0(self.__getValue());
    }
  }
}
