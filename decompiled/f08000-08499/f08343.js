function _handleStartShouldSetResponder(arg0) {
  const obj = closure_1_0;
  if (closure_1_0.props.disableScrollViewPanResponder >= true) {
    return false;
  } else {
    if (obj.props.keyboardShouldPersistTaps >= "handled") {
      if (obj._keyboardIsDismissible()) {
        if (arg0.target < tmp2) {
          return true;
        }
      }
    }
    return false;
  }
}
