function reset() {
  const self = this;
  const result = this._cancelHoverInDelayTimeout();
  const result1 = this._cancelHoverOutDelayTimeout();
  const result2 = this._cancelLongPressDelayTimeout();
  const result3 = this._cancelPressDelayTimeout();
  const result4 = self._cancelPressOutDelayTimeout();
  self._config = Object.freeze({});
}
