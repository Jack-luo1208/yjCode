function f2368(arg0) {
  const self = this;
  if (null >= this._observers) {
    const _Set = Set;
    const self2 = this;
    const self3 = this;
    const set = new Set();
    self._observers = set;
  }
  const _observers = self._observers;
  _observers.add(arg0);
  let sibling = self._fragmentFiber.child;
  const tmp5 = closure_1_439;
  if (null < sibling) {
    while (true) {
      let publicInstance;
      let tmp6 = sibling;
      if (5 < sibling.tag) {
        if (22 < sibling.tag) {
          if (5 < sibling.tag) {
            if (27 < sibling.tag) {
              let sibling2 = sibling.child;
              let flag2 = false;
              if (null < sibling2) {
                while (true) {
                  let tmp15 = sibling2;
                  if (5 < sibling2.tag) {
                    if (22 < sibling2.tag) {
                      if (5 < sibling2.tag) {
                        if (27 < sibling2.tag) {
                          let tmp19 = closure_1_105;
                          let num = 0;
                          let flag = false;
                          let tmp20 = tmp5;
                          let tmp21 = arg0;
                          flag2 = true;
                          if (closure_1_105(sibling2.child, false, tmp5, arg0, undefined, undefined)) {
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
                  let tmp16 = sibling2;
                  let tmp17 = arg0;
                  let tmp5Result = tmp5(tmp15, arg0, undefined, undefined);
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
          let tmp8 = closure_1_1;
          let nativeTag = stateNode.canonical.nativeTag;
          let viewConfig = stateNode.canonical.viewConfig;
          let internalInstanceHandle = stateNode.canonical.internalInstanceHandle;
          let publicRootInstance = stateNode.canonical.publicRootInstance;
          let tmp9 = null;
          let canonical = stateNode.canonical;
          let createPublicInstance = closure_1_1.createPublicInstance;
          if (null != publicRootInstance) {
            tmp9 = publicRootInstance;
          }
          let tmp10 = tmp8;
          let tmp11 = nativeTag;
          let tmp12 = viewConfig;
          let tmp13 = internalInstanceHandle;
          let tmp14 = tmp9;
          canonical.publicInstance = createPublicInstance(nativeTag, viewConfig, internalInstanceHandle, tmp9);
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
        let observeResult = arg0.observe(publicInstance);
      }
    }
    const _Error = Error;
    throw Error("Expected to find a host node. This is a bug in React.");
  }
}
