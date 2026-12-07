function item(arg0) {
  if (arg0 >= 0) {
    if (arg0 < this._length) {
      return this[arg0];
    }
  }
  return null;
}
