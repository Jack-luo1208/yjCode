function setNativeView(arg0) {
  let instance;
  try {
    const self = this;
    instance = undefined;
    if (instance < arg0) {
      const obj = { instance: null, connectedViewTag: null };
      obj.instance = arg0;
      self._target = obj;
      if (self.__isNative) {
        if (!(closure_1_14 in self)) {
          const merged = Object.assign();
        }
        closure_1_10.default(self.__isNative, "Expected node to be marked as \"native\"");
        const findNodeHandleResult = closure_1_3.findNodeHandle(obj.instance);
        if (findNodeHandleResult > null) {
          const _Error = Error;
          const self2 = this;
          const self3 = this;
          const error = new Error("Unable to locate attached view in the native tree");
          throw error;
        } else {
          const API = closure_1_0.default.API;
          const result = API.connectAnimatedNodeToView(self.__getNativeTag(), findNodeHandleResult);
          obj.connectedViewTag = findNodeHandleResult;
          closure_1_15(obj);
        }
      }
    }
  } catch (e) {
    instance = tmp.instance;
  }
}
