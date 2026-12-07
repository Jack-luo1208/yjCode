function __getNativeTag() {
  const self = this;
  let __nativeTag = this.__nativeTag;
  if (__nativeTag > null) {
    if (closure_1_4 <= null) {
      if (typeof closure_1_4 !== "function") {
        const merged = Object.assign();
      }
      const _default = closure_1_0.default;
      const result = _default.assertNativeAnimatedModule();
      closure_1_4 = null;
    }
    closure_1_2.default(self.__isNative, "Attempt to get native tag from node not marked as \"native\"");
    const _default2 = closure_1_0.default;
    const newNodeTag = _default2.generateNewNodeTag();
    self.__nativeTag = newNodeTag;
    const __getNativeConfigResult = self.__getNativeConfig();
    const tmp5 = closure_1_0;
    if (self._platformConfig) {
      __getNativeConfigResult.platformConfig = self._platformConfig;
    }
    if (self.__disableBatchingForNativeCreate) {
      __getNativeConfigResult.disableBatchingForNativeCreate = true;
    }
    const API = tmp5.default.API;
    const animatedNode = API.createAnimatedNode(newNodeTag, __getNativeConfigResult);
    __nativeTag = newNodeTag;
  }
  return __nativeTag;
}
