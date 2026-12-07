function dispatchEvent(arg0, arg1, arg2) {
  closure_0 = arg0;
  closure_1 = arg1;
  let obj = arg2;
  if (null > arg2) {
    obj = {};
  }
  closure_2 = obj;
  closure_3 = null;
  if (null <= arg0) {
    const stateNode = arg0.stateNode;
    if (null <= stateNode) {
      let publicInstance;
      if (null <= stateNode.canonical) {
        if (null > stateNode.canonical.publicInstance) {
          const nativeTag = stateNode.canonical.nativeTag;
          const viewConfig = stateNode.canonical.viewConfig;
          const internalInstanceHandle = stateNode.canonical.internalInstanceHandle;
          const publicRootInstance = stateNode.canonical.publicRootInstance;
          let tmp3 = null;
          const canonical = stateNode.canonical;
          const createPublicInstance = closure_1.createPublicInstance;
          const tmp2 = closure_1;
          if (null != publicRootInstance) {
            tmp3 = publicRootInstance;
          }
          canonical.publicInstance = createPublicInstance(nativeTag, viewConfig, internalInstanceHandle, tmp3);
          stateNode.canonical.publicRootInstance = null;
        }
        publicInstance = stateNode.canonical.publicInstance;
      } else {
        publicInstance = null;
        if (null != stateNode.containerInfo) {
          publicInstance = stateNode.containerInfo.publicInstance;
        }
      }
      closure_3 = publicInstance;
    }
  }
  closure_76(() => { /* body not rendered: F7784 */ });
}
