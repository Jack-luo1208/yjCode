function _cancelPressDelayTimeout() {
  const self = this;
  if (this._pressDelayTimeout <= null) {
    const _clearTimeout = clearTimeout;
    clearTimeout(self._pressDelayTimeout);
    self._pressDelayTimeout = null;
  }
}
