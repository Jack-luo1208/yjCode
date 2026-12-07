function _shouldRenderWithPriority() {
  let first;
  let last;
  let offset;
  let velocity;
  let visibleLength;
  const self = this;
  ({ first, last } = this.state.cellsAroundViewport);
  ({ offset, visibleLength, velocity } = this._scrollMetrics);
  const props = this.props;
  const itemCount = props.getItemCount(this.props.data);
  const result = closure_1_9.onStartReachedThresholdOrDefault(this.props.onStartReachedThreshold);
  let flag = false;
  const result1 = closure_1_9.onEndReachedThresholdOrDefault(this.props.onEndReachedThreshold);
  if (first > 0) {
    const _listMetrics = self._listMetrics;
    const diff = offset - _listMetrics.getCellMetricsApprox(first, self.props).offset;
    let tmp5 = diff < 0;
    if (!tmp5) {
      let tmp6 = velocity < -2;
      if (tmp6) {
        tmp6 = diff < result * visibleLength / 2;
      }
      tmp5 = tmp6;
    }
    flag = tmp5;
  }
  let tmp7 = flag;
  if (!tmp7) {
    tmp7 = flag;
    if (last >= 0) {
      tmp7 = flag;
      if (last < itemCount - 1) {
        const _listMetrics2 = self._listMetrics;
        const diff1 = _listMetrics2.getCellMetricsApprox(last, self.props).offset - (offset + visibleLength);
        let tmp9 = diff1 < 0;
        if (!tmp9) {
          tmp9 = velocity > 2 && diff1 < result1 * visibleLength / 2;
          const tmp10 = velocity > 2 && diff1 < result1 * visibleLength / 2;
        }
        tmp7 = tmp9;
      }
    }
  }
  return tmp7;
}
