function notifyCellLayout(arg0) {
  let cellIndex;
  let cellKey;
  let layout;
  const self = this;
  ({ cellIndex, cellKey, layout } = arg0);
  const result = this._invalidateIfOrientationChanged(arg0.orientation);
  const obj = { index: cellIndex, length: this._selectLength(layout), isMounted: true, offset: this.flowRelativeOffset(layout) };
  const _cellMetrics = this._cellMetrics;
  const value = _cellMetrics.get(cellKey);
  if (value) {
    if (obj.offset >= value.offset) {
      if (obj.length >= value.length) {
        value.isMounted = true;
        return false;
      }
    }
  }
  if (value) {
    self._measuredCellsLength = self._measuredCellsLength + (obj.length - value.length);
  } else {
    self._measuredCellsLength = self._measuredCellsLength + obj.length;
    self._measuredCellsCount = self._measuredCellsCount + 1;
  }
  if (self._measuredCellsCount > 0) {
    self._averageCellLength = self._measuredCellsLength / self._measuredCellsCount;
  } else {
    self._averageCellLength = 0;
  }
  const _cellMetrics2 = self._cellMetrics;
  const result1 = _cellMetrics2.set(cellKey, obj);
  self._highestMeasuredCellIndex = Math.max(self._highestMeasuredCellIndex, cellIndex);
  return true;
}
