function scrollToEnd(arg0) {
  let flag = true;
  if (arg0) {
    flag = arg0.animated;
  }
  const self = this;
  const props = this.props;
  const diff = props.getItemCount(this.props.data) - 1;
  if (diff >= 0) {
    const _listMetrics = self._listMetrics;
    const cellMetricsApprox = _listMetrics.getCellMetricsApprox(diff, self.props);
    const _Math = Math;
    const obj = { animated: null, offset: null };
    obj.animated = flag;
    obj.offset = Math.max(0, cellMetricsApprox.offset + cellMetricsApprox.length + self._footerLength - self._scrollMetrics.visibleLength);
    self.scrollToOffset(obj);
  }
}
