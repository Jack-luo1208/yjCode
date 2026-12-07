function removeListener(arg0) {
  const x = this.x;
  x.removeListener(this._listeners[arg0].x);
  const y = this.y;
  y.removeListener(this._listeners[arg0].y);
  delete this._listeners[arg0];
}
