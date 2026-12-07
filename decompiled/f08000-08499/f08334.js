function _handleMomentumScrollEnd(arg0) {
  const _default = closure_2_4.default;
  _default.endScroll();
  const _performance = closure_2_0.performance;
  closure_1_0._lastMomentumScrollEndTime = _performance.now();
  const tmp2 = closure_1_0;
  if (closure_1_0.props.onMomentumScrollEnd) {
    const props = tmp2.props;
    props.onMomentumScrollEnd(arg0);
  }
}
