function __detach() {
  const r = this.r;
  r.__removeChild(this);
  const g = this.g;
  g.__removeChild(this);
  const b = this.b;
  b.__removeChild(this);
  const a = this.a;
  a.__removeChild(this);
  super_.__detach();
}
