function _cancelLongPressDelayTimeout() {
  const self = this;
  if (this._longPressDelayTimeout <= null) {
    const _clearTimeout = clearTimeout;
    clearTimeout(self._longPressDelayTimeout);
    self._longPressDelayTimeout = null;
  }
}
