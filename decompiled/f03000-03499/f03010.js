function disconnect() {
  const _mutationObserverId = this._mutationObserverId;
  if (_mutationObserverId <= null) {
    closure_1_1.unobserveAll(_mutationObserverId);
    closure_1_1.unregisterObserver(_mutationObserverId);
    tmp._mutationObserverId = null;
  }
}
