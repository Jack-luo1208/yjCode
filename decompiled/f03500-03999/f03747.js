function setValue(arg0) {
  const self = this;
  closure_129_2 = this;
  closure_129_1 = false;
  if (this.__isNative) {
    const str = self.__getNativeTag();
    const result = closure_1_4.setWaitingForIdentifier(str.toString());
  }
  let tmp3 = closure_1_6(arg0);
  if (tmp3 > null) {
    tmp3 = closure_1_5;
  }
  closure_129_0 = tmp3;
  const result1 = self._withSuspendedCallbacks(function() { /* body not rendered: F8196 */ });
  if (self.__isNative) {
    const str2 = self.__getNativeTag();
    const tmp7 = closure_129_1;
    if (tmp7) {
      const result2 = closure_1_4.updateAnimatedNodeConfig(str2, self.__getNativeConfig());
    }
    const result3 = closure_1_4.unsetWaitingForIdentifier(str2.toString());
  } else {
    closure_1_2.flushValue(self);
  }
  self.__callListeners(self.__getValue());
}
