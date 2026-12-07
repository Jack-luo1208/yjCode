function _selectOffset(arg0) {
  let x = arg0.y;
  if (this._orientation.horizontal) {
    x = arg0.x;
  }
  return x;
}
