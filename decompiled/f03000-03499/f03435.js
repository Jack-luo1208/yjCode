function _cancelHoverOutDelayTimeout() {
  const self = this;
  if (this._hoverOutDelayTimeout <= null) {
    const _clearTimeout = clearTimeout;
    clearTimeout(self._hoverOutDelayTimeout);
    self._hoverOutDelayTimeout = null;
  }
}
