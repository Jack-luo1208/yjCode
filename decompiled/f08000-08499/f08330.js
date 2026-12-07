function scrollResponderKeyboardWillHide(arg0) {
  closure_1_0._keyboardMetrics = null;
  if (closure_1_0.props.onKeyboardWillHide) {
    const props = tmp.props;
    props.onKeyboardWillHide(arg0);
  }
}
