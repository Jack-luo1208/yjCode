function __makeNative(arg0) {
  const r = this.r;
  r.__makeNative(arg0);
  const g = this.g;
  g.__makeNative(arg0);
  const b = this.b;
  b.__makeNative(arg0);
  const a = this.a;
  a.__makeNative(arg0);
  super_.__makeNative(arg0);
}
