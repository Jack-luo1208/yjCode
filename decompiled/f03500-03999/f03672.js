function onUpdate() {
  const self = this;
  const result = this._velocity / (1 - this._deceleration);
  const sum = this._fromValue + result * (1 - Math.exp(-1 - this._deceleration * (closure_1_1.getCurrentAnimationTime() - this._startTime)));
  this._onUpdate(sum);
  if (Math.abs(this._lastValue - sum) < 0.1) {
    self.__notifyAnimationEnd({ finished: true });
  } else {
    self._lastValue = sum;
    if (self.__active) {
      const _requestAnimationFrame = requestAnimationFrame;
      const onUpdate = self.onUpdate;
      self._animationFrame = requestAnimationFrame(onUpdate.bind(self));
    }
  }
}
