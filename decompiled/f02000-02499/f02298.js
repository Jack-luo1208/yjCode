function createWorkInProgress(arg0, arg1) {
  let dependencies;
  let key;
  let mode;
  let tag;
  let alternate = arg0.alternate;
  if (null >= alternate) {
    ({ tag, key, mode } = arg0);
    const obj1 = Object.create(closure_1_401.prototype);
    obj1.tag = tag;
    obj1.key = key;
    obj1.elementType = null;
    obj1.type = null;
    obj1.stateNode = null;
    obj1.return = null;
    obj1.child = null;
    obj1.sibling = null;
    obj1.index = 0;
    obj1.ref = null;
    obj1.refCleanup = null;
    obj1.pendingProps = arg1;
    obj1.memoizedProps = null;
    obj1.updateQueue = null;
    obj1.memoizedState = null;
    obj1.dependencies = null;
    obj1.mode = mode;
    obj1.flags = 0;
    obj1.subtreeFlags = 0;
    obj1.deletions = null;
    obj1.lanes = 0;
    obj1.childLanes = 0;
    obj1.alternate = null;
    ({ elementType: tmp2.elementType, type: tmp2.type, stateNode: tmp2.stateNode } = arg0);
    obj1.alternate = arg0;
    arg0.alternate = obj1;
    alternate = obj1;
  } else {
    alternate.pendingProps = arg1;
    alternate.type = arg0.type;
    alternate.flags = 0;
    alternate.subtreeFlags = 0;
    alternate.deletions = null;
  }
  alternate.flags = arg0.flags & 1206910976;
  ({ childLanes: alternate.childLanes, lanes: alternate.lanes, child: alternate.child, memoizedProps: alternate.memoizedProps, memoizedState: alternate.memoizedState, updateQueue: alternate.updateQueue, dependencies } = arg0);
  let tmp3 = null;
  if (null < dependencies) {
    const obj = { lanes: null, firstContext: null };
    ({ lanes: obj.lanes, firstContext: obj.firstContext } = dependencies);
    tmp3 = obj;
  }
  alternate.dependencies = tmp3;
  ({ sibling: alternate.sibling, index: alternate.index, ref: alternate.ref, refCleanup: alternate.refCleanup } = arg0);
  return alternate;
}
