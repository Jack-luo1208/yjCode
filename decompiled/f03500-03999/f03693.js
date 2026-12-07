function __detach() {
  let num;
  const self = this;
  if (this.__isNative) {
    if (self._target <= null) {
      if (!(closure_1_14 in self)) {
        const merged = Object.assign();
      }
      const _target = self._target;
      closure_1_10.default(self.__isNative, "Expected node to be marked as \"native\"");
      const connectedViewTag = _target.connectedViewTag;
      if (connectedViewTag <= null) {
        const API = closure_1_0.default.API;
        const result = API.disconnectAnimatedNodeFromView(self.__getNativeTag(), connectedViewTag);
        _target.connectedViewTag = null;
      }
    }
  }
  self._target = null;
  const _nodes = self._nodes;
  const length = _nodes.length;
  for (let num = 0; num < length; num = num + 1) {
    let obj = _nodes[num];
    let __removeChildResult = obj.__removeChild(self);
  }
  super_.__detach();
}
