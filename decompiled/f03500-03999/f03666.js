function __detach() {
  const x = this.x;
  x.__removeChild(this);
  const y = this.y;
  y.__removeChild(this);
  super_.__detach();
}
