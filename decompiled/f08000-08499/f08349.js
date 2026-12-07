function _handleTouchCancel(arg0) {
  closure_1_0._isTouching = false;
  if (closure_1_0.props.onTouchCancel) {
    const props = tmp.props;
    props.onTouchCancel(arg0);
  }
}
