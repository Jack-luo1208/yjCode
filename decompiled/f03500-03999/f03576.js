function __getNativeConfig() {
  const obj = { type: "value", value: this._value, offset: this._offset, debugID: this.__getDebugID() };
  return obj;
}
