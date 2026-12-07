function scrollResponderKeyboardDidHide(arg0) {
  closure_1_0._keyboardMetrics = null;
  if (closure_1_0.props.onKeyboardDidHide) {
    const props = tmp.props;
    props.onKeyboardDidHide(arg0);
  }
}
