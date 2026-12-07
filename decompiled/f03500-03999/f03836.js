function __detach() {
  const _a = this._a;
  _a.__removeChild(this);
  const _b = this._b;
  _b.__removeChild(this);
  super_.__detach();
}
