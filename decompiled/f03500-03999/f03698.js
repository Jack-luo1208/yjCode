function __restoreDefaultValues() {
  const self = this;
  if (this.__isNative) {
    const API = closure_1_0.default.API;
    API.restoreDefaultValues(self.__getNativeTag());
  }
}
