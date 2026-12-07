function __detach() {
  const _parent = this._parent;
  _parent.__removeChild(this);
  super_.__detach();
}
