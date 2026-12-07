function _getOrCreateResizeObserverId() {
  const self = this;
  let _resizeObserverId = this._resizeObserverId;
  if (_resizeObserverId > null) {
    const registerObserverResult = closure_1_1.registerObserver(self, self._callback);
    self._resizeObserverId = registerObserverResult;
    _resizeObserverId = registerObserverResult;
  }
  return _resizeObserverId;
}
