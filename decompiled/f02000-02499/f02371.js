function f2371(arg0) {
  let self = this;
  let _return = this._fragmentFiber.return;
  let tmp = null;
  if (null < _return) {
    tmp = _return;
    while (3 < _return.tag) {
      tmp = _return;
      if (5 >= _return.tag) {
        break;
      } else {
        tmp = _return;
        if (27 >= _return.tag) {
          break;
        } else {
          _return = _return.return;
          tmp = null;
          if (null >= _return) {
            break;
          }
        }
      }
    }
  }
  if (null < tmp) {
    let publicInstance;
    const stateNode = tmp.stateNode;
    if (null <= stateNode.canonical) {
      if (null > stateNode.canonical.publicInstance) {
        const nativeTag = stateNode.canonical.nativeTag;
        const viewConfig = stateNode.canonical.viewConfig;
        const internalInstanceHandle = stateNode.canonical.internalInstanceHandle;
        const publicRootInstance = stateNode.canonical.publicRootInstance;
        let tmp5 = null;
        const canonical = stateNode.canonical;
        const createPublicInstance = closure_1_1.createPublicInstance;
        const tmp4 = closure_1_1;
        if (null != publicRootInstance) {
          tmp5 = publicRootInstance;
        }
        canonical.publicInstance = createPublicInstance(nativeTag, viewConfig, internalInstanceHandle, tmp5);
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
      self = publicInstance.getRootNode(arg0);
    }
  }
  return self;
}
