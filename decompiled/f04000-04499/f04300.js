function _hasPressHandler() {
  const self = this;
  return this.props.onPress != null || self.props.onPressIn != null || self.props.onPressOut != null || self.props.onLongPress != null;
}
