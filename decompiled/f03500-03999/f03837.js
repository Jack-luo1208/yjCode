function __getNativeConfig() {
  let _a;
  let obj;
  let self;
  try {
    self = this;
    obj = { type: "subtraction", input: null, debugID: null };
    _a = this._a;
  } catch (e) {
    const items = [, ];
    items[0] = _a.__getNativeTag();
    const _b = self._b;
    items[1] = _b.__getNativeTag();
    obj.input = items;
    obj.debugID = self.__getDebugID();
    return obj;
  }
}
