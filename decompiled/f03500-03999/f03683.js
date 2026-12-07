function __startAnimationIfNative(arg0) {
  const self = this;
  closure_1 = this;
  closure_0 = arg0;
  if (this._useNativeDriver) {
    const _HermesInternal = HermesInternal;
    const combined = "" + closure_3 + ":startAnimation";
    closure_3 = closure_3 + 1;
    const API = closure_0.default.API;
    const result = API.setWaitingForIdentifier(combined);
    const result1 = self.__getNativeAnimationConfig();
    arg0.__makeNative(result1.platformConfig);
    const _default = closure_0.default;
    self._nativeID = _default.generateNewAnimationId();
    const API2 = closure_0.default.API;
    API2.startAnimatingNode(self._nativeID, arg0.__getNativeTag(), result1, () => { /* body not rendered: F8181 */ });
    const API3 = closure_0.default.API;
    const result2 = API3.unsetWaitingForIdentifier(combined);
    return true;
  } else {
    return false;
  }
}
