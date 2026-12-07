function metrics() {
  const _currentlyShowing = this._currentlyShowing;
  let endCoordinates;
  if (_currentlyShowing != null) {
    endCoordinates = _currentlyShowing.endCoordinates;
  }
  return endCoordinates;
}
