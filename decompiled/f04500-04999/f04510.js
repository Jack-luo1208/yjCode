function componentWillUnmount() {
  const self = this;
  if (this.touchableDelayTimeout) {
    const _clearTimeout = clearTimeout;
    clearTimeout(self.touchableDelayTimeout);
  }
  if (self.longPressDelayTimeout) {
    const _clearTimeout2 = clearTimeout;
    clearTimeout(self.longPressDelayTimeout);
  }
  if (self.pressOutDelayTimeout) {
    const _clearTimeout3 = clearTimeout;
    clearTimeout(self.pressOutDelayTimeout);
  }
}
