function f2369(arg0) {
  const _observers = this._observers;
  let hasItem = null !== _observers;
  if (hasItem) {
    hasItem = _observers.has(arg0);
  }
  if (hasItem) {
    _observers.delete(arg0);
    let sibling = this._fragmentFiber.child;
    const tmp3 = closure_1_440;
    if (null < sibling) {
      while (true) {
        let publicInstance;
        let tmp4 = sibling;
        if (5 < sibling.tag) {
          if (22 < sibling.tag) {
            if (5 < sibling.tag) {
              if (27 < sibling.tag) {
                let sibling2 = sibling.child;
                let flag2 = false;
                if (null < sibling2) {
                  while (true) {
                    let tmp13 = sibling2;
                    if (5 < sibling2.tag) {
                      if (22 < sibling2.tag) {
                        if (5 < sibling2.tag) {
                          if (27 < sibling2.tag) {
                            let tmp17 = closure_1_105;
                            let num5 = 0;
                            let flag = false;
                            let tmp18 = tmp3;
                            let tmp19 = arg0;
                            flag2 = true;
                            if (closure_1_105(sibling2.child, false, tmp3, arg0, undefined, undefined)) {
                              break;
                            }
                          }
                          break;
                        }
                      }
                      sibling2 = sibling2.sibling;
                      flag2 = false;
                      if (null >= sibling2) {
                        break;
                      }
                    }
                    let tmp14 = sibling2;
                    let tmp15 = arg0;
                    let tmp3Result = tmp3(tmp13, arg0, undefined, undefined);
                  }
                }
              }
            }
          }
          sibling = sibling.sibling;
        }
        let stateNode = sibling.stateNode;
        if (null <= stateNode.canonical) {
          if (null > stateNode.canonical.publicInstance) {
            let tmp6 = closure_1_1;
            let nativeTag = stateNode.canonical.nativeTag;
            let viewConfig = stateNode.canonical.viewConfig;
            let internalInstanceHandle = stateNode.canonical.internalInstanceHandle;
            let publicRootInstance = stateNode.canonical.publicRootInstance;
            let tmp7 = null;
            let canonical = stateNode.canonical;
            let createPublicInstance = closure_1_1.createPublicInstance;
            if (null != publicRootInstance) {
              tmp7 = publicRootInstance;
            }
            let tmp8 = tmp6;
            let tmp9 = nativeTag;
            let tmp10 = viewConfig;
            let tmp11 = internalInstanceHandle;
            let tmp12 = tmp7;
            canonical.publicInstance = createPublicInstance(nativeTag, viewConfig, internalInstanceHandle, tmp7);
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
          break;
        } else {
          let unobserveResult = arg0.unobserve(publicInstance);
        }
      }
      const _Error = Error;
      throw Error("Expected to find a host node. This is a bug in React.");
    }
  }
}
