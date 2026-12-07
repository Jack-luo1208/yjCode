function setValue(arg0) {
  const self = this;
  if (this._animation) {
    const _animation = self._animation;
    _animation.stop();
    self._animation = null;
  }
  self._updateValue(arg0, !self.__isNative);
  if (self.__isNative) {
    const str = self.__getNativeTag();
    const str1 = str.toString();
    const result = closure_1_2.setWaitingForIdentifier(str1);
    closure_1_2.setAnimatedNodeValue(self.__getNativeTag(), arg0);
    const result1 = closure_1_2.unsetWaitingForIdentifier(str1);
  }
}
