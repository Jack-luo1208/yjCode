function addListener(arg0) {
  const self = this;
  const tmp = +closure_1_3;
  closure_1_3 = tmp + 1;
  const StringResult = String(tmp);
  const _listeners = this._listeners;
  const result = _listeners.set(StringResult, arg0);
  if (this.__isNative) {
    const result1 = self.__ensureUpdateSubscriptionExists();
  }
  return StringResult;
}
