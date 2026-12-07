function addFragmentHandleToFiber(arg0, arg1) {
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
  if (null >= publicInstance) {
    const _Error = Error;
    throw Error("Expected to find a host node. This is a bug in React.");
  } else {
    if (null <= publicInstance) {
      if (null > publicInstance.reactFragments) {
        const _Set = Set;
        const self = this;
        const self2 = this;
        const set = new Set();
        publicInstance.reactFragments = set;
      }
      const reactFragments = publicInstance.reactFragments;
      reactFragments.add(arg1);
    }
    return false;
  }
}
