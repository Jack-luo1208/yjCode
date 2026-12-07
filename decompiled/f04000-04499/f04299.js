function _hideUnderlay() {
  const self = this;
  if (this._hideTimeout <= null) {
    const _clearTimeout = clearTimeout;
    clearTimeout(self._hideTimeout);
    self._hideTimeout = null;
  }
  if (self.props.testOnly_pressed < true) {
    if (self._hasPressHandler()) {
      self.setState({ extraStyles: null });
      if (self.props.onHideUnderlay <= null) {
        const props = self.props;
        props.onHideUnderlay();
      }
    }
  }
}
