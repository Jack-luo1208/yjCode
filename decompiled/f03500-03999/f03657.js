function __getValue() {
  const point = { x: null, y: null };
  const x = this.x;
  point.x = x.__getValue();
  const y = this.y;
  point.y = y.__getValue();
  return point;
}
