function update() {
  const _value = this._value;
  const obj = {};
  const animate = _value.animate;
  const _animationClass = this._animationClass;
  HermesBuiltin.arraySpread(obj, this._animationConfig);
  const toValue = this._animationConfig.toValue;
  obj.toValue = toValue.__getValue();
  const _animationClass1 = new _animationClass(obj);
  animate(_animationClass1, this._callback);
}
