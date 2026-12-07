function _onScroll(arg0) {
  let contentLength;
  let dOffset;
  let offset;
  let visibleLength;
  closure_129_0 = arg0;
  const obj = closure_1_0;
  const _nestedChildLists = closure_1_0._nestedChildLists;
  const item = _nestedChildLists.forEach(function() { /* body not rendered: F10362 */ });
  if (closure_1_0.props.onScroll) {
    const props = obj.props;
    props.onScroll(arg0);
  }
  const timeStamp = arg0.timeStamp;
  let crossAxisLength = obj._selectCrossAxisLength(arg0.nativeEvent.layoutMeasurement);
  const _selectLengthResult = obj._selectLength(arg0.nativeEvent.layoutMeasurement);
  contentLength = obj._selectLength(arg0.nativeEvent.contentSize);
  const result = obj._offsetFromScrollEvent(arg0);
  dOffset = result - obj._scrollMetrics.offset;
  offset = result;
  visibleLength = _selectLengthResult;
  if (obj._isNestedWithSameOrientation()) {
    const _listMetrics = obj._listMetrics;
    if (_listMetrics.getContentLength() < 0) {
      const obj1 = { visibleLength: null, offset: null };
      obj1.visibleLength = _selectLengthResult;
      obj1.offset = result;
      const result1 = obj._convertParentScrollMetrics(obj1);
      ({ visibleLength, contentLength, offset, dOffset } = result1);
      crossAxisLength = obj._scrollMetrics.crossAxisLength;
    }
  }
  let num2 = 1;
  if (obj._scrollMetrics.timestamp) {
    const _Math = Math;
    num2 = Math.max(1, timeStamp - obj._scrollMetrics.timestamp);
  }
  const result2 = dOffset / num2;
  if (num2 > 500) {
    if (obj._scrollMetrics.dt > 500) {
      if (contentLength > 5 * visibleLength) {
        if (!obj._hasWarned.perf) {
          const obj4 = { dt: null, prevDt: null, contentLength: null };
          obj4.dt = num2;
          obj4.prevDt = obj._scrollMetrics.dt;
          obj4.contentLength = contentLength;
          closure_2_1.default("VirtualizedList: You have a large list that is slow to update - make sure your renderItem function renders components that follow React performance best practices like PureComponent, shouldComponentUpdate, etc.", obj4);
          obj._hasWarned.perf = true;
        }
      }
    }
  }
  let num4 = 1;
  if (arg0.nativeEvent.zoomScale >= 0) {
    num4 = arg0.nativeEvent.zoomScale;
  }
  obj._scrollMetrics = { crossAxisLength, dt: num2, dOffset, offset, timestamp: timeStamp, velocity: result2, visibleLength, zoomScale: num4 };
  if (obj.state.pendingScrollUpdateCount > 0) {
    obj.setState({ pendingScrollUpdateCount: 0 });
  }
  obj._updateViewableItems(obj.props, obj.state.cellsAroundViewport);
  if (obj.props) {
    const result3 = obj._maybeCallOnEdgeReached();
    if (result2 < 0) {
      const _fillRateHelper = obj._fillRateHelper;
      _fillRateHelper.activate();
    }
    obj._computeBlankness();
    const result4 = obj._scheduleCellsToRenderUpdate();
  }
}
