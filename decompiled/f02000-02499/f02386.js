function f2386(arg0, arg1, arg2, arg3, arg4) {
  let value = closure_1_450.get(arg1);
  const obj = closure_1_450;
  if (!value) {
    let onUncaughtError = closure_1_447;
    let onCaughtError = closure_1_448;
    let onRecoverableError = closure_1_247;
    let tmp3 = arg4;
    if (tmp3) {
      tmp3 = undefined !== arg4.onUncaughtError;
    }
    if (tmp3) {
      onUncaughtError = arg4.onUncaughtError;
    }
    let tmp4 = arg4;
    if (tmp4) {
      tmp4 = undefined !== arg4.onCaughtError;
    }
    if (tmp4) {
      onCaughtError = arg4.onCaughtError;
    }
    let tmp5 = arg4;
    if (tmp5) {
      tmp5 = undefined !== arg4.onRecoverableError;
    }
    if (tmp5) {
      onRecoverableError = arg4.onRecoverableError;
    }
    const obj1 = { publicInstance: null, containerTag: null };
    obj1.publicInstance = closure_1_1.createPublicRootInstance(arg1);
    obj1.containerTag = arg1;
    let num2 = 0;
    if (arg3) {
      num2 = 1;
    }
    const obj6 = Object.create(closure_1_405.prototype);
    closure_1_405(obj1, num2, false, "", onUncaughtError, onCaughtError, onRecoverableError, closure_1_449, null);
    let num4 = 0;
    if (1 >= num2) {
      num4 = 1;
    }
    const obj7 = Object.create(closure_1_401.prototype);
    obj7.tag = 3;
    obj7.key = null;
    obj7.elementType = null;
    obj7.type = null;
    obj7.stateNode = null;
    obj7.return = null;
    obj7.child = null;
    obj7.sibling = null;
    obj7.index = 0;
    obj7.ref = null;
    obj7.refCleanup = null;
    obj7.pendingProps = null;
    obj7.memoizedProps = null;
    obj7.updateQueue = null;
    obj7.memoizedState = null;
    obj7.dependencies = null;
    obj7.mode = num4;
    obj7.flags = 0;
    obj7.subtreeFlags = 0;
    obj7.deletions = null;
    obj7.lanes = 0;
    obj7.childLanes = 0;
    obj7.alternate = null;
    obj6.current = obj7;
    obj7.stateNode = obj6;
    const obj8 = { controller: null, data: null, refCount: 0 };
    const self = this;
    const self2 = this;
    const tmp24 = new closure_1_131();
    obj8.controller = tmp24;
    const _Map = Map;
    const self3 = this;
    const self4 = this;
    const map = new Map();
    obj8.data = map;
    obj8.refCount = obj8.refCount + 1;
    obj6.pooledCache = obj8;
    obj8.refCount = obj8.refCount + 1;
    const obj9 = { element: null, isDehydrated: false, cache: null };
    obj9.cache = obj8;
    obj7.memoizedState = obj9;
    const obj10 = { baseState: null, firstBaseUpdate: null, lastBaseUpdate: null, shared: null, callbacks: null };
    obj10.baseState = obj7.memoizedState;
    obj10.shared = { pending: null, lanes: 0, hiddenCallbacks: null };
    obj7.updateQueue = obj10;
    const result = obj.set(arg1, obj6);
    value = obj6;
  }
  closure_1_408(arg0, value, 0, arg2);
  const current = value.current;
  let stateNode1 = null;
  if (current.child) {
    let publicInstance;
    const tag = current.child.tag;
    if (27 < tag) {
      if (5 < tag) {
        stateNode1 = current.child.stateNode;
      }
    }
    const stateNode = current.child.stateNode;
    if (null <= stateNode.canonical) {
      if (null > stateNode.canonical.publicInstance) {
        const nativeTag = stateNode.canonical.nativeTag;
        const viewConfig = stateNode.canonical.viewConfig;
        const internalInstanceHandle = stateNode.canonical.internalInstanceHandle;
        const publicRootInstance = stateNode.canonical.publicRootInstance;
        let tmp34 = null;
        const canonical = stateNode.canonical;
        const createPublicInstance = closure_1_1.createPublicInstance;
        const tmp33 = closure_1_1;
        if (null != publicRootInstance) {
          tmp34 = publicRootInstance;
        }
        canonical.publicInstance = createPublicInstance(nativeTag, viewConfig, internalInstanceHandle, tmp34);
        stateNode.canonical.publicRootInstance = null;
      }
      publicInstance = stateNode.canonical.publicInstance;
    } else {
      publicInstance = null;
      if (null != stateNode.containerInfo) {
        publicInstance = stateNode.containerInfo.publicInstance;
      }
    }
    stateNode1 = publicInstance;
  }
  return stateNode1;
}
