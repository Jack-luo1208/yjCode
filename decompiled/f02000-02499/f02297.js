function createFiberImplClass(arg0, arg1, arg2, arg3) {
  const obj = Object.create(closure_1_401.prototype);
  obj.tag = 29;
  obj.key = null;
  obj.elementType = null;
  obj.type = null;
  obj.stateNode = null;
  obj.return = null;
  obj.child = null;
  obj.sibling = null;
  obj.index = 0;
  obj.ref = null;
  obj.refCleanup = null;
  obj.pendingProps = arg1;
  obj.memoizedProps = null;
  obj.updateQueue = null;
  obj.memoizedState = null;
  obj.dependencies = null;
  obj.mode = arg3;
  obj.flags = 0;
  obj.subtreeFlags = 0;
  obj.deletions = null;
  obj.lanes = 0;
  obj.childLanes = 0;
  obj.alternate = null;
  return obj;
}
