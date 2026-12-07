function __getNativeConfig() {
  const range = { type: "diffclamp", input: null, min: this._min, max: this._max, debugID: this.__getDebugID() };
  const _a = this._a;
  range.input = _a.__getNativeTag();
  return range;
}
