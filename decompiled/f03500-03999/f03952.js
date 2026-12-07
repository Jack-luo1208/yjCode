function equals(arg0) {
  const self = this;
  closure_0 = arg0;
  let everyResult = this._numCells === arg0._numCells && self._regions.length === arg0._regions.length;
  if (everyResult) {
    const _regions = self._regions;
    everyResult = _regions.every(() => { /* body not rendered: F8260 */ });
  }
  return everyResult;
}
