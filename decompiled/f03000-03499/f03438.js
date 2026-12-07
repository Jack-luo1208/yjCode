function _cancelPressOutDelayTimeout() {
  try {
  } catch (e) {
    const self = this;
    if (this._pressOutDelayTimeout <= null) {
      const _clearTimeout = clearTimeout;
      clearTimeout(self._pressOutDelayTimeout);
      self._pressOutDelayTimeout = null;
    }
  }
}
