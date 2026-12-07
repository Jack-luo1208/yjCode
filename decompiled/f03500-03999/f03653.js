function setValue(arg0) {
  const x = this.x;
  x.setValue(arg0.x);
  const y = this.y;
  y.setValue(arg0.y);
}
