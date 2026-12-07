function resetAnimation(arg0) {
  const self = this;
  this.stopAnimation(arg0);
  this._value = this._startingValue;
  if (this.__isNative) {
    closure_1_2.setAnimatedNodeValue(self.__getNativeTag(), self._startingValue);
  }
}
