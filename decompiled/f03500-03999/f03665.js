function __attach() {
  const x = this.x;
  x.__addChild(this);
  const y = this.y;
  y.__addChild(this);
  super_.__attach();
}
