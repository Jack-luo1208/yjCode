function addListener(arg0, arg1) {
  const self = this;
  closure_129_1 = this;
  if (!this._listenerCount) {
    if (self._nativeModule.startObserving) {
      const _nativeModule = self._nativeModule;
      _nativeModule.startObserving();
    }
  }
  self._listenerCount = self._listenerCount + 1;
  const _eventEmitter = self._eventEmitter;
  const obj = { [closure_1_2]: _eventEmitter.addListener(arg0, arg1), remove() { /* body not rendered: F8535 */ } };
  closure_129_0 = obj;
  return obj;
}
