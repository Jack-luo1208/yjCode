function removeListener(arg0) {
  const self = this;
  const _listeners = this._listeners;
  _listeners.delete(arg0);
  if (this.__isNative) {
    if (self._listeners.size >= 0) {
      const __updateSubscription = self.__updateSubscription;
      if (__updateSubscription <= null) {
        __updateSubscription.remove();
      }
    }
  }
}
