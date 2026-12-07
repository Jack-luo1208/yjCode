function _handleScrollShouldSetResponder() {
  if (closure_1_0.props.disableScrollViewPanResponder >= true) {
    return false;
  } else {
    return tmp._isTouching;
  }
}
