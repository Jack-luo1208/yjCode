function __getValue() {
  const _parent = this._parent;
  const __getValueResult = _parent.__getValue();
  closure_1_4.default(typeof __getValueResult === "number", "Cannot interpolate an input which is not a number.");
  return this._getInterpolation()(__getValueResult);
}
