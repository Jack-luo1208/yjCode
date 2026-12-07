function __getNativeConfig() {
  const obj = { type: "modulus", input: null, modulus: this._modulus, debugID: this.__getDebugID() };
  const _a = this._a;
  obj.input = _a.__getNativeTag();
  return obj;
}
