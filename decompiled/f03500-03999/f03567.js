function extractOffset() {
  const self = this;
  this._offset = this._offset + this._value;
  this._value = 0;
  if (this.__isNative) {
    const str = self.__getNativeTag();
    const str1 = str.toString();
    const result = closure_1_2.setWaitingForIdentifier(str1);
    const result1 = closure_1_2.extractAnimatedNodeOffset(self.__getNativeTag());
    const result2 = closure_1_2.unsetWaitingForIdentifier(str1);
  }
}
