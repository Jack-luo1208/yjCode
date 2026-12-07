function __makeNative(arg0) {
  const self = this;
  closure_1_2.default(this.__isNative, "This node cannot be made a \"native\" animated node");
  this._platformConfig = arg0;
  if (this._listeners.size > 0) {
    const result = self.__ensureUpdateSubscriptionExists();
  }
}
