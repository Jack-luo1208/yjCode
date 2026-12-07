function touchableHandleBlur(arg0) {
  if (this.props.onBlur) {
    const props = tmp.props;
    props.onBlur(arg0);
  }
}
