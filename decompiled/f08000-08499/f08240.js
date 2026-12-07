function _onScrollBeginDrag(arg0) {
  closure_129_0 = arg0;
  const _nestedChildLists = closure_1_0._nestedChildLists;
  const item = _nestedChildLists.forEach(function() { /* body not rendered: F10363 */ });
  const _viewabilityTuples = closure_1_0._viewabilityTuples;
  const item1 = _viewabilityTuples.forEach(function() { /* body not rendered: F10364 */ });
  closure_1_0._hasInteracted = true;
  const tmp = closure_1_0;
  if (closure_1_0.props.onScrollBeginDrag) {
    const props = tmp.props;
    props.onScrollBeginDrag(arg0);
  }
}
