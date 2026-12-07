function scrollResponderKeyboardWillShow(arg0) {
  closure_1_0._keyboardMetrics = arg0.endCoordinates;
  if (closure_1_0.props.onKeyboardWillShow) {
    const props = closure_1_0.props;
    props.onKeyboardWillShow(arg0);
  }
}
