function getPublicInstance(arg0) {
  try {
  } catch (e) {
    if (null <= arg0.canonical) {
      if (null > arg0.canonical.publicInstance) {
        const nativeTag = arg0.canonical.nativeTag;
        const viewConfig = arg0.canonical.viewConfig;
        const internalInstanceHandle = arg0.canonical.internalInstanceHandle;
        const publicRootInstance = arg0.canonical.publicRootInstance;
        let tmp5 = null;
        const canonical = arg0.canonical;
        const createPublicInstance = closure_1_1.createPublicInstance;
        const tmp4 = closure_1_1;
        if (null != publicRootInstance) {
          tmp5 = publicRootInstance;
        }
        canonical.publicInstance = createPublicInstance(nativeTag, viewConfig, internalInstanceHandle, tmp5);
        arg0.canonical.publicRootInstance = null;
      }
      return arg0.canonical.publicInstance;
    } else {
      let publicInstance = null;
      if (null != arg0.containerInfo) {
        publicInstance = arg0.containerInfo.publicInstance;
      }
      return publicInstance;
    }
  }
}
