function f8255(arg0, arg1, arg2, arg3) {
  let _convertParentScrollMetrics;
  let context;
  let obj;
  try {
    obj = closure_1_0;
  } catch (e) {
    const point = { x: null, y: null };
    point.x = arg0;
    point.y = arg1;
    obj._offsetFromParentVirtualizedList = obj._selectOffset(point);
    const size = { width: null, height: null };
    size.width = arg2;
    size.height = arg3;
    const result = obj._selectCrossAxisLength(size);
    const _listMetrics = obj._listMetrics;
    const obj1 = { layout: null, orientation: null };
    const size1 = { width: null, height: null };
    size1.width = arg2;
    size1.height = arg3;
    obj1.layout = size1;
    const notifyListContentLayout = _listMetrics.notifyListContentLayout;
    obj1.orientation = obj._orientation();
    const result1 = notifyListContentLayout(obj1);
    ({ context, _convertParentScrollMetrics } = obj);
    const result2 = _convertParentScrollMetrics(context.getScrollMetrics());
    let tmp8 = obj._scrollMetrics.crossAxisLength !== result;
    if (!tmp8) {
      tmp8 = obj._scrollMetrics.visibleLength !== result2.visibleLength;
    }
    if (!tmp8) {
      tmp8 = obj._scrollMetrics.offset !== result2.offset;
    }
    if (tmp8) {
      obj._scrollMetrics.crossAxisLength = result;
      ({ visibleLength: obj._scrollMetrics.visibleLength, offset: obj._scrollMetrics.offset } = result2);
      const _nestedChildLists = obj._nestedChildLists;
      const item = _nestedChildLists.forEach(function() { /* body not rendered: F10370 */ });
    }
  }
}
