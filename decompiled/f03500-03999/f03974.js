function ListMetricsAggregator() {
  const merged = Object.assign({ _averageCellLength: 0, _cellMetrics: null, _highestMeasuredCellIndex: 0, _measuredCellsLength: 0, _measuredCellsCount: 0, _orientation: null });
  merged[1] = new Map();
  merged[5] = { horizontal: false, rtl: false };
  const map = new Map();
  return merged;
}
