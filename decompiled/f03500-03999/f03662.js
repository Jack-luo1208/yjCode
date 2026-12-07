function removeAllListeners() {
  const x = this.x;
  x.removeAllListeners();
  const y = this.y;
  y.removeAllListeners();
  this._listeners = {};
}
