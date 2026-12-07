function notifyListContentLayout(arg0) {
  const layout = arg0.layout;
  const result = this._invalidateIfOrientationChanged(arg0.orientation);
  this._contentLength = this._selectLength(layout);
}
