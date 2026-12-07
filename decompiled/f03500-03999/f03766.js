function onUpdate() {
  let _fromValue;
  let _fromValue2;
  let _onUpdate;
  let _onUpdate2;
  const self = this;
  const currentAnimationTime = closure_1_4.getCurrentAnimationTime();
  if (currentAnimationTime >= this._startTime + this._duration) {
    if (self._duration >= 0) {
      self._onUpdate(self._toValue);
    } else {
      ({ _onUpdate: _onUpdate2, _fromValue: _fromValue2 } = self);
      _onUpdate2(_fromValue2 + self._easing(1) * (self._toValue - self._fromValue));
    }
    self.__notifyAnimationEnd({ finished: true });
  } else {
    ({ _onUpdate, _fromValue } = self);
    _onUpdate(_fromValue + self._easing((currentAnimationTime - self._startTime) / self._duration) * (self._toValue - self._fromValue));
    if (self.__active) {
      const _requestAnimationFrame = requestAnimationFrame;
      const onUpdate = self.onUpdate;
      self._animationFrame = requestAnimationFrame(onUpdate.bind(self));
    }
  }
}
