function _offsetFromScrollEvent(arg0) {
  let contentOffset;
  let contentSize;
  let layoutMeasurement;
  const self = this;
  ({ contentOffset, contentSize, layoutMeasurement } = arg0.nativeEvent);
  const _orientationResult = this._orientation();
  if (_orientationResult.horizontal) {
    if (_orientationResult.rtl) {
      const _selectLengthResult = self._selectLength(contentSize);
      const _selectOffsetResult = self._selectOffset(contentOffset);
      return _selectLengthResult - (_selectOffsetResult + self._selectLength(layoutMeasurement));
    }
  }
  return self._selectOffset(contentOffset);
}
