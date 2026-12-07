function _handleTouchStart(arg0) {
  closure_1_0._isTouching = true;
  if (closure_1_0.props.onTouchStart) {
    const props = tmp.props;
    props.onTouchStart(arg0);
  }
}
