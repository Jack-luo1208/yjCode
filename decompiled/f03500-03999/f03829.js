function __getNativeConfig() {
  const obj = { type: "multiplication", input: null, debugID: null };
  const _a = this._a;
  const items = [, ];
  items[0] = _a.__getNativeTag();
  const _b = this._b;
  items[1] = _b.__getNativeTag();
  obj.input = items;
  obj.debugID = this.__getDebugID();
  return obj;
}
