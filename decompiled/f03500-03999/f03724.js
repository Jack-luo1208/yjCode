function __getNativeConfig() {
  let num;
  const self = this;
  const obj = {};
  const _nodes = this._nodes;
  const length = _nodes.length;
  for (let num = 0; num < length; num = num + 1) {
    let obj2 = _nodes[num];
    let tmp2 = this._nodeKeys[num];
    let __makeNativeResult = obj2.__makeNative(tmp);
    obj[tmp2] = obj2.__getNativeTag();
  }
  const obj1 = { type: "style", style: obj, debugID: self.__getDebugID() };
  return obj1;
}
