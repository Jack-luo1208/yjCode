function __ensureUpdateSubscriptionExists() {
  const self = this;
  closure_2 = this;
  if (this.__isNativeValueNode) {
    if (self.__updateSubscription > null) {
      const __getNativeTagResult = self.__getNativeTag();
      closure_1 = __getNativeTagResult;
      const API = closure_0.default.API;
      const result = API.startListeningToAnimatedNodeValue(__getNativeTagResult);
      const nativeEventEmitter = closure_0.default.nativeEventEmitter;
      closure_0 = nativeEventEmitter.addListener("onAnimatedValueUpdate", function() { /* body not rendered: F8175 */ });
      const obj = { remove: null };
      obj.remove = function remove() { /* body not rendered: F8176 */ };
      self.__updateSubscription = obj;
    }
  }
}
