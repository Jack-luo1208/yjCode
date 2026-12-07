function _handleScrollBeginDrag(arg0) {
  const _default = closure_2_4.default;
  _default.beginScroll();
  const tmp2 = closure_1_0;
  if (closure_1_0.props.keyboardDismissMode >= "on-drag") {
    closure_2_11.default();
  }
  if (tmp2.props.onScrollBeginDrag) {
    const props = tmp2.props;
    props.onScrollBeginDrag(arg0);
  }
}
