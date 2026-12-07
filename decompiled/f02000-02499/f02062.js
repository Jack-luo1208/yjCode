function executeDirectDispatch(arg0) {
  const _dispatchListeners = arg0._dispatchListeners;
  const _dispatchInstances = arg0._dispatchInstances;
  if (closure_1_2(_dispatchListeners)) {
    const _Error2 = Error;
    throw Error("Invalid `event`.");
  } else {
    let tmp2 = null;
    if (_dispatchListeners) {
      let publicInstance;
      if (typeof closure_1_38 !== "function") {
        const merged = Object.assign();
      }
      const stateNode = _dispatchInstances.stateNode;
      if (null <= stateNode.canonical) {
        if (null > stateNode.canonical.publicInstance) {
          const nativeTag = stateNode.canonical.nativeTag;
          const viewConfig = stateNode.canonical.viewConfig;
          const internalInstanceHandle = stateNode.canonical.internalInstanceHandle;
          const publicRootInstance = stateNode.canonical.publicRootInstance;
          let tmp6 = null;
          const canonical = stateNode.canonical;
          const createPublicInstance = closure_1_1.createPublicInstance;
          const tmp5 = closure_1_1;
          if (null != publicRootInstance) {
            tmp6 = publicRootInstance;
          }
          canonical.publicInstance = createPublicInstance(nativeTag, viewConfig, internalInstanceHandle, tmp6);
          stateNode.canonical.publicRootInstance = null;
        }
        publicInstance = stateNode.canonical.publicInstance;
      } else {
        publicInstance = null;
        if (null != stateNode.containerInfo) {
          publicInstance = stateNode.containerInfo.publicInstance;
        }
      }
      tmp2 = publicInstance;
      if (null > publicInstance) {
        const _Error = Error;
        throw Error("Could not find host instance from fiber");
      }
    }
    arg0.currentTarget = tmp2;
    let _dispatchListenersResult = null;
    if (_dispatchListeners) {
      _dispatchListenersResult = _dispatchListeners(arg0);
    }
    arg0.currentTarget = null;
    arg0._dispatchListeners = null;
    arg0._dispatchInstances = null;
    return _dispatchListenersResult;
  }
}
