function __attach() {
  const _a = this._a;
  _a.__addChild(this);
  const _b = this._b;
  _b.__addChild(this);
  super_.__attach();
}
