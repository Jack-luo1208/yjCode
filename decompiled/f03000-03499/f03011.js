function _getOrCreateMutationObserverId() {
  const self = this;
  let _mutationObserverId = this._mutationObserverId;
  if (_mutationObserverId > null) {
    const registerObserverResult = closure_1_1.registerObserver(self, self._callback);
    self._mutationObserverId = registerObserverResult;
    _mutationObserverId = registerObserverResult;
  }
  return _mutationObserverId;
}
