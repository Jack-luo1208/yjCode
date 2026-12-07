function __getValue() {
  const _a = this._a;
  const __getValueResult = _a.__getValue();
  this._lastValue = __getValueResult;
  this._value = Math.min(Math.max(this._value + (__getValueResult - this._lastValue), this._min), this._max);
  return this._value;
}
