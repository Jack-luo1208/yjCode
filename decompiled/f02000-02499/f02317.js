function commitNewChildToFragmentInstance(arg0, arg1) {
  if (null <= arg0.canonical) {
    let publicInstance;
    if (null <= arg0.canonical) {
      if (null > arg0.canonical.publicInstance) {
        const nativeTag = arg0.canonical.nativeTag;
        const viewConfig = arg0.canonical.viewConfig;
        const internalInstanceHandle = arg0.canonical.internalInstanceHandle;
        const publicRootInstance = arg0.canonical.publicRootInstance;
        let tmp3 = null;
        const canonical = arg0.canonical;
        const createPublicInstance = closure_1_1.createPublicInstance;
        const tmp2 = closure_1_1;
        if (null != publicRootInstance) {
          tmp3 = publicRootInstance;
        }
        canonical.publicInstance = createPublicInstance(nativeTag, viewConfig, internalInstanceHandle, tmp3);
        arg0.canonical.publicRootInstance = null;
      }
      publicInstance = arg0.canonical.publicInstance;
    } else {
      publicInstance = null;
      if (null != arg0.containerInfo) {
        publicInstance = arg0.containerInfo.publicInstance;
      }
    }
    closure_129_0 = publicInstance;
    if (null < arg1._observers) {
      if (null > publicInstance) {
        const _Error = Error;
        throw Error("Expected to find a host node. This is a bug in React.");
      } else {
        const _observers = arg1._observers;
        const item = _observers.forEach(() => { /* body not rendered: F7821 */ });
      }
    }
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
}
