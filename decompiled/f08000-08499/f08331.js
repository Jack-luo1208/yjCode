function scrollResponderKeyboardDidShow(arg0) {
  closure_1_0._keyboardMetrics = arg0.endCoordinates;
  if (closure_1_0.props.onKeyboardDidShow) {
    const props = closure_1_0.props;
    props.onKeyboardDidShow(arg0);
  }
}
