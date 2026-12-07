function cartesianOffset(arg0) {
  const self = this;
  const _orientation = this._orientation;
  if (_orientation.horizontal) {
    if (_orientation.rtl) {
      closure_1_1.default(self._contentLength != null, "ListMetricsAggregator must be notified of list content layout before resolving offsets");
      return self._contentLength - arg0;
    }
  }
  return arg0;
}
