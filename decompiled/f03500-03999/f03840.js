function __makeNative(arg0) {
  this.__isNative = true;
  const _parent = this._parent;
  _parent.__makeNative(arg0);
  super_.__makeNative(arg0);
  const _value = this._value;
  _value.__makeNative(arg0);
}
