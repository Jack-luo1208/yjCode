function componentWillUnmount() {
  const props = this.props;
  props.onUnmount(this.props.cellKey);
}
