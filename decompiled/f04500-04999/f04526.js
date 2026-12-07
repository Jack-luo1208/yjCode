function _cancelLongPressDelayTimeout() {
  const self = this;
  if (this.longPressDelayTimeout) {
    const _clearTimeout = clearTimeout;
    clearTimeout(self.longPressDelayTimeout);
  }
  self.longPressDelayTimeout = null;
}
