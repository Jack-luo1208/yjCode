function _onContentSizeChange(arg0, arg1) {
  let obj;
  try {
    obj = closure_1_0;
  } catch (e) {
    const _listMetrics = obj._listMetrics;
    const obj1 = { layout: null, orientation: null };
    const size = { width: null, height: null };
    size.width = arg0;
    size.height = arg1;
    obj1.layout = size;
    const notifyListContentLayout = _listMetrics.notifyListContentLayout;
    obj1.orientation = obj._orientation();
    const result = notifyListContentLayout(obj1);
    const result1 = obj._maybeScrollToInitialScrollIndex(arg0, arg1);
    if (obj.props.onContentSizeChange) {
      const props = obj.props;
      props.onContentSizeChange(arg0, arg1);
    }
    const result2 = obj._scheduleCellsToRenderUpdate();
    const result3 = obj._maybeCallOnEdgeReached();
  }
}
