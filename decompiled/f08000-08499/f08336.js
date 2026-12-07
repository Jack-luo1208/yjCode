function _handleScrollEndDrag(arg0) {
  const velocity = arg0.nativeEvent.velocity;
  const tmp = closure_1_0;
  if (!closure_1_0._isAnimating()) {
    if (!velocity) {
      const _default = closure_2_4.default;
      _default.endScroll();
    }
  }
  if (tmp.props.onScrollEndDrag) {
    const props = tmp.props;
    props.onScrollEndDrag(arg0);
  }
}
