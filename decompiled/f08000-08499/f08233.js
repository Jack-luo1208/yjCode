function _onLayout(arg0) {
  const obj = closure_1_0;
  closure_1_0._scrollMetrics.crossAxisLength = closure_1_0._selectCrossAxisLength(arg0.nativeEvent.layout);
  if (closure_1_0._isNestedWithSameOrientation()) {
    const result = obj.measureLayoutRelativeToContainingList();
  } else {
    obj._scrollMetrics.visibleLength = obj._selectLength(arg0.nativeEvent.layout);
  }
  if (obj.props.onLayout) {
    const props = obj.props;
    props.onLayout(arg0);
  }
  const result1 = obj._scheduleCellsToRenderUpdate();
  const result2 = obj._maybeCallOnEdgeReached();
}
