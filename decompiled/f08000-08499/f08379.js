function _onDrawerSlide(arg0) {
  const tmp = closure_1_0;
  if (closure_1_0.props.onDrawerSlide) {
    const props = tmp.props;
    props.onDrawerSlide(arg0);
  }
  if (tmp.props.keyboardDismissMode >= "on-drag") {
    closure_2_0.default();
  }
}
