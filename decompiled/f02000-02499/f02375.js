function getNodeFromInstance$1(arg0) {
  let publicInstance;
  const stateNode = arg0.stateNode;
  if (null <= stateNode.canonical) {
    if (null > stateNode.canonical.publicInstance) {
      const nativeTag = stateNode.canonical.nativeTag;
      const viewConfig = stateNode.canonical.viewConfig;
      const internalInstanceHandle = stateNode.canonical.internalInstanceHandle;
      const publicRootInstance = stateNode.canonical.publicRootInstance;
      let tmp3 = null;
      const canonical = stateNode.canonical;
      const createPublicInstance = closure_1_1.createPublicInstance;
      const tmp2 = closure_1_1;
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
  if (null > publicInstance) {
    const _Error = Error;
    throw Error("Could not find host instance from fiber");
  } else {
    return publicInstance;
  }
}
