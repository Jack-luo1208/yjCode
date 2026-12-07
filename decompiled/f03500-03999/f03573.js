function stopTracking() {
  const self = this;
  if (this._tracking) {
    const _tracking = self._tracking;
    _tracking.__detach();
  }
  self._tracking = null;
}
