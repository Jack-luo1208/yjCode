function setOffset(arg0) {
  const self = this;
  this._offset = arg0;
  if (this.__isNative) {
    const result = closure_1_2.setAnimatedNodeOffset(self.__getNativeTag(), arg0);
  }
}
