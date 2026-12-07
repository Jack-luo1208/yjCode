function flattenOffset() {
  const self = this;
  this._value = this._value + this._offset;
  this._offset = 0;
  if (this.__isNative) {
    const result = closure_1_2.flattenAnimatedNodeOffset(self.__getNativeTag());
  }
}
