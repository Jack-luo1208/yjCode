function commitFragmentInstanceDeletionEffects(arg0) {
  let _return = arg0.return;
  if (null < _return) {
    while (true) {
      let tmp = _return;
      let tmp2 = _return && 7 === _return.tag && null !== _return.stateNode;
      if (tmp2) {
        let stateNode = arg0.stateNode;
        if (null <= stateNode.canonical) {
          let publicInstance;
          if (null <= stateNode.canonical) {
            if (null > stateNode.canonical.publicInstance) {
              let tmp5 = closure_1_1;
              let nativeTag = stateNode.canonical.nativeTag;
              let viewConfig = stateNode.canonical.viewConfig;
              let internalInstanceHandle = stateNode.canonical.internalInstanceHandle;
              let publicRootInstance = stateNode.canonical.publicRootInstance;
              let tmp6 = null;
              let canonical = stateNode.canonical;
              let createPublicInstance = closure_1_1.createPublicInstance;
              if (null != publicRootInstance) {
                tmp6 = publicRootInstance;
              }
              let tmp7 = tmp5;
              let tmp8 = nativeTag;
              let tmp9 = viewConfig;
              let tmp10 = internalInstanceHandle;
              let tmp11 = tmp6;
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
          if (null <= publicInstance.reactFragments) {
            let reactFragments = publicInstance.reactFragments;
            let deleteResult = reactFragments.delete(tmp3);
          }
        }
      }
      let tmp13 = 5 === _return.tag || 3 === _return.tag || false;
      if (tmp13) {
        break;
      } else {
        _return = _return.return;
        if (null >= _return) {
          break;
        }
      }
    }
  }
}
