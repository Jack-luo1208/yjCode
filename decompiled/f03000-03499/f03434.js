function _cancelHoverInDelayTimeout() {
  const self = this;
  if (this._hoverInDelayTimeout <= null) {
    const _clearTimeout = clearTimeout;
    clearTimeout(self._hoverInDelayTimeout);
    self._hoverInDelayTimeout = null;
  }
}
