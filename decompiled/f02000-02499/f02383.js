function f2383(arg0) {
  const stateNode = arg0.stateNode;
  let tmp = null;
  if (null != stateNode) {
    let publicInstance;
    if (6 >= arg0.tag) {
      if (null > stateNode.publicInstance) {
        stateNode.publicInstance = closure_1_1.createPublicTextInstance(arg0);
      }
      publicInstance = stateNode.publicInstance;
    } else {
      const stateNode2 = arg0.stateNode;
      if (null <= stateNode2.canonical) {
        if (null > stateNode2.canonical.publicInstance) {
          const nativeTag = stateNode2.canonical.nativeTag;
          const viewConfig = stateNode2.canonical.viewConfig;
          const internalInstanceHandle = stateNode2.canonical.internalInstanceHandle;
          const publicRootInstance = stateNode2.canonical.publicRootInstance;
          let tmp4 = null;
          const canonical = stateNode2.canonical;
          const createPublicInstance = closure_1_1.createPublicInstance;
          const tmp3 = closure_1_1;
          if (null != publicRootInstance) {
            tmp4 = publicRootInstance;
          }
          canonical.publicInstance = createPublicInstance(nativeTag, viewConfig, internalInstanceHandle, tmp4);
          stateNode2.canonical.publicRootInstance = null;
        }
        publicInstance = stateNode2.canonical.publicInstance;
      } else {
        publicInstance = null;
        if (null != stateNode2.containerInfo) {
          publicInstance = stateNode2.containerInfo.publicInstance;
        }
      }
    }
    tmp = publicInstance;
  }
  return tmp;
}
