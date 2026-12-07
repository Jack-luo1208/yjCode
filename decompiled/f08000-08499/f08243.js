function _onMomentumScrollEnd(arg0) {
  closure_129_0 = arg0;
  const _nestedChildLists = closure_1_0._nestedChildLists;
  const item = _nestedChildLists.forEach(function() { /* body not rendered: F10367 */ });
  closure_1_0._scrollMetrics.velocity = 0;
  closure_1_0._computeBlankness();
  const tmp = closure_1_0;
  if (closure_1_0.props.onMomentumScrollEnd) {
    const props = tmp.props;
    props.onMomentumScrollEnd(arg0);
  }
}
