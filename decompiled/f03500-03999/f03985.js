function flowRelativeOffset(arg0, arg1) {
  const self = this;
  const _orientation = this._orientation;
  if (_orientation.horizontal) {
    if (_orientation.rtl) {
      let _contentLength = arg1;
      if (arg1 > null) {
        _contentLength = self._contentLength;
      }
      closure_1_1.default(_contentLength != null, "ListMetricsAggregator must be notified of list content layout before resolving offsets");
      const _selectOffsetResult = self._selectOffset(arg0);
      return _contentLength - (_selectOffsetResult + self._selectLength(arg0));
    }
  }
  return self._selectOffset(arg0);
}
