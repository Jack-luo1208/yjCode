function __attach() {
  const r = this.r;
  r.__addChild(this);
  const g = this.g;
  g.__addChild(this);
  const b = this.b;
  b.__addChild(this);
  const a = this.a;
  a.__addChild(this);
  super_.__attach();
}
