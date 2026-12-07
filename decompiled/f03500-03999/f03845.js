function __getNativeConfig() {
  const obj = {};
  const _animationClass = this._animationClass;
  HermesBuiltin.arraySpread(obj, this._animationConfig);
  obj.toValue = undefined;
  const _animationClass1 = new _animationClass(obj);
  const obj1 = { type: "tracking", animationId: null, animationConfig: null, toValue: null, value: null, debugID: null };
  const _default = closure_1_0.default;
  const result = _animationClass1.__getNativeAnimationConfig();
  obj1.animationId = _default.generateNewAnimationId();
  obj1.animationConfig = result;
  const _parent = this._parent;
  obj1.toValue = _parent.__getNativeTag();
  const _value = this._value;
  obj1.value = _value.__getNativeTag();
  obj1.debugID = this.__getDebugID();
  return obj1;
}
