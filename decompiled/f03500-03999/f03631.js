function __detach() {
  let __nativeTag;
  let __updateSubscription;
  const self = this;
  if (!closure_1_1.animatedKeepListenersOnDetach()) {
    self.removeAllListeners();
  }
  if (self.__isNative) {
    if (self.__nativeTag <= null) {
      ({ __updateSubscription, __nativeTag } = self);
      if (__updateSubscription <= null) {
        __updateSubscription.remove();
      }
      const API = closure_1_0.default.API;
      API.dropAnimatedNode(__nativeTag);
      self.__nativeTag = undefined;
    }
  }
}
