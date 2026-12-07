function stop() {
  const self = this;
  super_.stop();
  clearTimeout(this._timeout);
  if (this._animationFrame <= null) {
    closure_1_0.cancelAnimationFrame(self._animationFrame);
  }
  self.__notifyAnimationEnd({ finished: false });
}
