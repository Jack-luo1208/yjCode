function scrollToIndex(arg0) {
  let data;
  let getItemCount;
  let index;
  let onScrollToIndexFailed;
  let viewOffset;
  let viewPosition;
  const self = this;
  const props = this.props;
  ({ data, getItemCount, onScrollToIndexFailed } = props);
  ({ index, viewOffset, viewPosition } = arg0);
  const getItemLayout = props.getItemLayout;
  const animated = arg0.animated;
  const tmp = index >= 0;
  closure_1_11.default(tmp, "scrollToIndex out of range: requested index " + index + " but minimum is 0");
  const _default = closure_1_11.default;
  const tmp3 = getItemCount(data) >= 1;
  _default(tmp3, "scrollToIndex out of range: item length " + getItemCount(data) + " but minimum is 1");
  const _default2 = closure_1_11.default;
  const tmp5 = index < getItemCount(data);
  _default2(tmp5, "scrollToIndex out of range: requested index " + index + " is out of 0 to " + getItemCount(data) - 1);
  const obj = closure_1_11;
  if (!getItemLayout) {
    const _listMetrics = self._listMetrics;
    if (index > _listMetrics.getHighestMeasuredCellIndex()) {
      obj.default(onScrollToIndexFailed, "scrollToIndex should be used in conjunction with getItemLayout or onScrollToIndexFailed, otherwise there is no way to know the location of offscreen indices or handle failures.");
      const obj1 = { averageItemLength: null, highestMeasuredFrameIndex: null, index: null };
      const _listMetrics2 = self._listMetrics;
      obj1.averageItemLength = _listMetrics2.getAverageCellLength();
      const _listMetrics3 = self._listMetrics;
      obj1.highestMeasuredFrameIndex = _listMetrics3.getHighestMeasuredCellIndex();
      obj1.index = index;
      const result = onScrollToIndexFailed(obj1);
    }
  }
  const _listMetrics4 = self._listMetrics;
  const _listMetrics5 = self._listMetrics;
  const cellMetricsApprox = _listMetrics4.getCellMetricsApprox(Math.floor(index), self.props);
  const _Math = Math;
  const cellOffsetApprox = _listMetrics5.getCellOffsetApprox(index, self.props);
  if (!viewPosition) {
    viewPosition = 0;
  }
  const maxResult = max(0, cellOffsetApprox - viewPosition * (self._scrollMetrics.visibleLength - cellMetricsApprox.length));
  if (!viewOffset) {
    viewOffset = 0;
  }
  const obj4 = { offset: maxResult - viewOffset, animated };
  self.scrollToOffset(obj4);
}
