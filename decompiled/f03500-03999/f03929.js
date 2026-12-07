function _selectOffset(arg0) {
  let x;
  let y;
  ({ y, x } = arg0);
  if (this._orientation().horizontal) {
    y = x;
  }
  return y;
}
