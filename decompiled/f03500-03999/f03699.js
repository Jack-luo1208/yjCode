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
  const element = { type: "props", props: obj, rootTag: null, debugID: null };
  const _rootTag = self._rootTag;
  element.rootTag = _rootTag;
  element.debugID = self.__getDebugID();
  return element;
}
