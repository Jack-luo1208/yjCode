function __makeNative(arg0) {
  const x = this.x;
  x.__makeNative(arg0);
  const y = this.y;
  y.__makeNative(arg0);
  super_.__makeNative(arg0);
}
