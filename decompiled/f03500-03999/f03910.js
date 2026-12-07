function _adjustCellsAroundViewport(arg0, arg1, arg2) {
  let data;
  let getItemCount;
  const self = this;
  ({ data, getItemCount } = arg0);
  const obj = closure_1_9;
  const visibleLength = this._scrollMetrics.visibleLength;
  const _listMetrics = this._listMetrics;
  const result = closure_1_9.onEndReachedThresholdOrDefault(arg0.onEndReachedThreshold);
  const contentLength = _listMetrics.getContentLength();
  if (visibleLength > 0) {
    if (contentLength > 0) {
      let windowedRenderLimits;
      if (arg0.disableVirtualization) {
        let num = 0;
        if (tmp3 < result * visibleLength) {
          num = obj.maxToRenderPerBatchOrDefault(arg0.maxToRenderPerBatch);
        }
        const obj1 = { first: 0, last: null };
        const _Math = Math;
        const sum = arg1.last + num;
        obj1.last = Math.min(sum, getItemCount(data) - 1);
        windowedRenderLimits = obj1;
      } else if (arg2 > 0) {
        let result1 = arg1;
        if (arg1.last >= getItemCount(data)) {
          result1 = closure_1_23._constrainToItemCount(arg1, arg0);
        }
        return result1;
      } else {
        const computeWindowedRenderLimits = closure_1_10.computeWindowedRenderLimits;
        const result2 = obj.maxToRenderPerBatchOrDefault(arg0.maxToRenderPerBatch);
        windowedRenderLimits = computeWindowedRenderLimits(arg0, result2, obj.windowSizeOrDefault(arg0.windowSize), arg1, self._listMetrics, self._scrollMetrics);
        closure_1_11.default(windowedRenderLimits.last < getItemCount(data), "computeWindowedRenderLimits() should return range in-bounds");
      }
      const _nestedChildLists = self._nestedChildLists;
      if (_nestedChildLists.size() > 0) {
        let last = self._findFirstChildWithMore(windowedRenderLimits.first, windowedRenderLimits.last);
        if (last > null) {
          last = windowedRenderLimits.last;
        }
        windowedRenderLimits.last = last;
      }
      return windowedRenderLimits;
    }
  }
  let result3 = arg1;
  if (arg1.last >= getItemCount(data)) {
    result3 = closure_1_23._constrainToItemCount(arg1, arg0);
  }
  return result3;
}
