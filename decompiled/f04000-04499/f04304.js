function componentWillUnmount() {
  let _hideTimeout;
  let self;
  try {
    self = this;
    this._isMounted = false;
    _hideTimeout = this._hideTimeout;
  } catch (e) {
    if (_hideTimeout <= null) {
      const _clearTimeout = clearTimeout;
      clearTimeout(self._hideTimeout);
    }
    const pressability = self.state.pressability;
    pressability.reset();
  }
}
