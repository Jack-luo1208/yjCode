function _onScrollEndDrag(arg0) {
  closure_129_0 = arg0;
  const obj = closure_1_0;
  const _nestedChildLists = closure_1_0._nestedChildLists;
  const item = _nestedChildLists.forEach(() => { /* body not rendered: F10365 */ });
  const velocity = arg0.nativeEvent.velocity;
  if (velocity) {
    obj._scrollMetrics.velocity = obj._selectOffset(velocity);
  }
  obj._computeBlankness();
  if (obj.props.onScrollEndDrag) {
    const props = obj.props;
    props.onScrollEndDrag(arg0);
  }
}
