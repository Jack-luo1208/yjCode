function _convertParentScrollMetrics(arg0) {
  const diff = arg0.offset - closure_1_0._offsetFromParentVirtualizedList;
  const _listMetrics = closure_1_0._listMetrics;
  const diff1 = diff - closure_1_0._scrollMetrics.offset;
  const obj = { visibleLength: arg0.visibleLength, contentLength: _listMetrics.getContentLength(), offset: diff, dOffset: diff1 };
  return obj;
}
