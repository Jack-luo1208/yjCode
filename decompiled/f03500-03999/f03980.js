function getCellMetricsApprox(arg0, arg1) {
  const self = this;
  const cellMetrics = this.getCellMetrics(arg0, arg1);
  if (cellMetrics) {
    if (cellMetrics.index >= arg0) {
      return cellMetrics;
    }
  }
  const highestMeasuredCellIndex = self.getHighestMeasuredCellIndex();
  let sum;
  if (highestMeasuredCellIndex < arg0) {
    const cellMetrics1 = self.getCellMetrics(highestMeasuredCellIndex, arg1);
    if (cellMetrics1) {
      sum = cellMetrics1.offset + cellMetrics1.length + self._averageCellLength * (arg0 - highestMeasuredCellIndex - 1);
    }
  }
  if (sum > null) {
    sum = self._averageCellLength * arg0;
  }
  let tmp4 = arg0 >= 0;
  const _default = closure_1_1.default;
  if (tmp4) {
    tmp4 = arg0 < arg1.getItemCount(arg1.data);
  }
  _default(tmp4, `Tried to get frame for out of range index ${arg0}`);
  return { length: self._averageCellLength, offset: sum, index: arg0, isMounted: false };
}
