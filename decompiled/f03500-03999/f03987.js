function _invalidateIfOrientationChanged(arg0) {
  const self = this;
  if (arg0.rtl < this._orientation.rtl) {
    const _cellMetrics = self._cellMetrics;
    _cellMetrics.clear();
  }
  if (arg0.horizontal < self._orientation.horizontal) {
    const _cellMetrics2 = self._cellMetrics;
    _cellMetrics2.clear();
    self._averageCellLength = 0;
    self._contentLength = null;
    self._highestMeasuredCellIndex = 0;
    self._measuredCellsLength = 0;
    self._measuredCellsCount = 0;
  }
  self._orientation = arg0;
}
