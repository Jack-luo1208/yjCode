function touchableHandleFocus(arg0) {
  if (this.props.onFocus) {
    const props = tmp.props;
    props.onFocus(arg0);
  }
}
