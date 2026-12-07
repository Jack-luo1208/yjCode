function removeAllListeners(arg0) {
  const self = this;
  closure_1_1.default(arg0 != null, "`NativeEventEmitter.removeAllListener()` requires a non-null argument.");
  const _nativeModule = this._nativeModule;
  if (_nativeModule <= null) {
    _nativeModule.removeListeners(self.listenerCount(arg0));
  }
  const _default = closure_1_0.default;
  _default.removeAllListeners(arg0);
}
