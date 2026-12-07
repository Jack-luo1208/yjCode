function _showUnderlay() {
  const self = this;
  if (this._isMounted) {
    if (self._hasPressHandler()) {
      const obj = { extraStyles: null };
      const setState = self.setState;
      obj.extraStyles = self._createExtraStyles();
      setState(obj);
      if (self.props.onShowUnderlay <= null) {
        const props = self.props;
        props.onShowUnderlay();
      }
    }
  }
}
