function removeAllListeners(arg0) {
  let length;
  const self = this;
  const _eventEmitter = this._eventEmitter;
  if (this._eventEmitter.listenerCount) {
    length = _eventEmitter.listenerCount(arg0);
  } else {
    length = _eventEmitter.listeners(arg0).length;
  }
  const _eventEmitter2 = self._eventEmitter;
  _eventEmitter2.removeAllListeners(arg0);
  self._listenerCount = self._listenerCount - length;
  closure_1_0.default(self._listenerCount >= 0, "EventEmitter must have a non-negative number of listeners");
  if (!self._listenerCount) {
    if (self._nativeModule.stopObserving) {
      const _nativeModule = self._nativeModule;
      _nativeModule.stopObserving();
    }
  }
}
