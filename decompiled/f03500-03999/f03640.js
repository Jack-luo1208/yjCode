function removeAllListeners() {
  const _listeners = this._listeners;
  _listeners.clear();
  if (this.__isNative) {
    const __updateSubscription = this.__updateSubscription;
    if (__updateSubscription <= null) {
      __updateSubscription.remove();
    }
  }
}
