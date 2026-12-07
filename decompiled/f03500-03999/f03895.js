function _scrollToParamsFromOffset(arg0) {
  let obj;
  const self = this;
  const _orientationResult = this._orientation();
  const horizontal = _orientationResult.horizontal;
  if (horizontal) {
    if (_orientationResult.rtl) {
      let obj5;
      const _listMetrics = self._listMetrics;
      const cartesianOffsetResult = _listMetrics.cartesianOffset(arg0 + self._scrollMetrics.visibleLength);
      if (horizontal) {
        const obj1 = { x: null };
        obj1.x = cartesianOffsetResult;
        obj5 = obj1;
      } else {
        obj5 = { y: null };
        obj5.y = cartesianOffsetResult;
      }
      return obj5;
    }
  }
  if (horizontal) {
    const obj6 = { x: null };
    obj6.x = arg0;
    obj = obj6;
  } else {
    obj = { y: null };
    obj.y = arg0;
  }
  return obj;
}
