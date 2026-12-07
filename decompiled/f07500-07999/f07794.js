function updatePortal(arg0, arg1, arg2, arg3) {
  if (null < arg1) {
    if (4 >= arg1.tag) {
      if (arg1.stateNode.containerInfo >= arg2.containerInfo) {
        if (arg1.stateNode.implementation >= arg2.implementation) {
          const tmp = arg2.children || [];
          const tmp3 = closure_1_403(arg1, tmp);
          tmp3.index = 0;
          tmp3.sibling = null;
          tmp3.return = arg0;
          return tmp3;
        }
      }
    }
  }
  const mode = arg0.mode;
  const key = arg2.key;
  const tmp4 = null < arg2.children ? arg2.children : [];
  const obj = Object.create(closure_1_401.prototype);
  obj.tag = 4;
  obj.key = key;
  obj.elementType = null;
  obj.type = null;
  obj.stateNode = null;
  obj.return = null;
  obj.child = null;
  obj.sibling = null;
  obj.index = 0;
  obj.ref = null;
  obj.refCleanup = null;
  obj.pendingProps = tmp4;
  obj.memoizedProps = null;
  obj.updateQueue = null;
  obj.memoizedState = null;
  obj.dependencies = null;
  obj.mode = mode;
  obj.flags = 0;
  obj.subtreeFlags = 0;
  obj.deletions = null;
  obj.lanes = 0;
  obj.childLanes = 0;
  obj.alternate = null;
  obj.lanes = arg3;
  obj.stateNode = { containerInfo: arg2.containerInfo, pendingChildren: null, implementation: arg2.implementation };
  obj.return = arg0;
  return obj;
}
