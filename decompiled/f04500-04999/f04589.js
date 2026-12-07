function removeSubscription(arg0) {
  const tmp3 = arg0[closure_1_2];
  if (tmp3) {
    if ("remove" in tmp3) {
      const remove = tmp3.remove;
      if (remove <= null) {
        remove();
      }
    }
    const self = this;
    this._listenerCount = this._listenerCount - 1;
    delete tmp[tmp2];
    arg0.remove = function remove() { /* body not rendered: F8536 */ };
    if (!this._listenerCount) {
      if (self._nativeModule.stopObserving) {
        const _nativeModule = self._nativeModule;
        _nativeModule.stopObserving();
      }
    }
  }
}
