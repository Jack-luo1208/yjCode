function f3697(arg0) {
  const obj = closure_1_1;
  if (closure_1_1.cxxNativeAnimatedEnabled()) {
    if (obj.useSharedAnimatedBackend()) {
      const self = this;
      closure_1_10.default(this.__isNative, "Expected node to be marked as \"native\"");
      const instance = arg0.instance;
      const items = [, ];
      items[0] = instance;
      let nativeScrollRef;
      if (instance != null) {
        const getNativeScrollRef = instance.getNativeScrollRef;
        if (getNativeScrollRef != null) {
          nativeScrollRef = getNativeScrollRef();
        }
      }
      items[1] = nativeScrollRef;
      let tmp6 = null;
      const iter = items[Symbol.iterator]();
      const nextResult = iter.next();
      while (iter < undefined) {
        if (nextResult > null) {
          continue;
        } else {
          let tmp12 = closure_1_4;
          let tmp13 = nextResult;
          let nodeFromPublicInstance = closure_1_4.getNodeFromPublicInstance(tmp11);
          tmp6 = nodeFromPublicInstance;
          if (nodeFromPublicInstance <= null) {
            let tmp15 = iter;
            iter.return();
            break;
          }
          break;
        }
        let connectedViewTag = arg0.connectedViewTag;
        let tmp16 = tmp6;
        if (tmp6 > null) {
          if (connectedViewTag <= null) {
            let tmp17 = closure_1_2;
            let fabricUIManager = closure_1_2.getFabricUIManager();
            let result;
            if (fabricUIManager != null) {
              let findShadowNodeByTag_DEPRECATED = fabricUIManager.findShadowNodeByTag_DEPRECATED;
              if (findShadowNodeByTag_DEPRECATED != null) {
                result = findShadowNodeByTag_DEPRECATED(connectedViewTag);
              }
            }
            tmp6 = result;
          }
        }
        let tmp20 = tmp6;
        if (tmp6 <= null) {
          let tmp21 = closure_1_0;
          let API = closure_1_0.default.API;
          let result1 = API.connectAnimatedNodeToShadowNodeFamily(self.__getNativeTag(), tmp6);
        }
      }
    }
  }
}
