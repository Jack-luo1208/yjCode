function _getOrCreateIntersectionObserverId() {
  const self = this;
  let _intersectionObserverId = this._intersectionObserverId;
  if (_intersectionObserverId > null) {
    const registerObserverResult = closure_1_1.registerObserver(self, self._callback);
    self._intersectionObserverId = registerObserverResult;
    _intersectionObserverId = registerObserverResult;
  }
  return _intersectionObserverId;
}
