function _selectLength(arg0) {
  try {
  } catch (e) {
    let width = arg0.height;
    const self = this;
    if (this._orientation.horizontal) {
      width = arg0.width;
    }
    return width;
  }
}
