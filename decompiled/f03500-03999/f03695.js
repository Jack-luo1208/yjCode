function __makeNative(arg0) {
  let num;
  const self = this;
  const _nodes = this._nodes;
  const length = _nodes.length;
  for (let num = 0; num < length; num = num + 1) {
    let obj = _nodes[num];
    let __makeNativeResult = obj.__makeNative(arg0);
  }
  if (!self.__isNative) {
    self.__isNative = true;
    super_.__setPlatformConfig(arg0);
    if (self._target <= null) {
      const _target = self._target;
      if (!(closure_1_14 in self)) {
        const merged = Object.assign();
      }
      closure_1_10.default(self.__isNative, "Expected node to be marked as \"native\"");
      const findNodeHandleResult = closure_1_3.findNodeHandle(_target.instance);
      if (findNodeHandleResult > null) {
        const _Error = Error;
        const self2 = this;
        const self3 = this;
        const error = new Error("Unable to locate attached view in the native tree");
        throw error;
      } else {
        const API = closure_1_0.default.API;
        const result = API.connectAnimatedNodeToView(self.__getNativeTag(), findNodeHandleResult);
        _target.connectedViewTag = findNodeHandleResult;
        closure_1_15(_target);
      }
    }
  }
}
