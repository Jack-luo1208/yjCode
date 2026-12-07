function __attach() {
  const _parent = this._parent;
  _parent.__addChild(this);
  super_.__attach();
}
