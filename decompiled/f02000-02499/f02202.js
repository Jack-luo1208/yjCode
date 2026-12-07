function retryActivityComponentWithoutHydrating(arg0, arg1, arg2) {
  closure_1_169(arg1, arg0.child, null, arg2);
  const pendingProps = arg1.pendingProps;
  const mode = arg1.mode;
  const obj = { mode: pendingProps.mode, children: pendingProps.children };
  const obj1 = Object.create(closure_1_401.prototype);
  obj1.tag = 22;
  obj1.key = null;
  obj1.elementType = null;
  obj1.type = null;
  obj1.stateNode = null;
  obj1.return = null;
  obj1.child = null;
  obj1.sibling = null;
  obj1.index = 0;
  obj1.ref = null;
  obj1.refCleanup = null;
  obj1.pendingProps = obj;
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
  obj1.lanes = 0;
  obj1.ref = arg1.ref;
  arg1.child = obj1;
  obj1.return = arg1;
  obj1.flags = obj1.flags | 2;
  let tmp5 = closure_1_108;
  if (0 <= closure_1_108) {
    tmp3.current = closure_1_107[tmp4];
    closure_1_107[closure_1_108] = null;
    const diff = closure_1_108 - 1;
    closure_1_108 = diff;
    tmp5 = diff;
  }
  if (closure_1_188 >= arg1) {
    closure_1_188 = null;
  }
  if (0 <= tmp5) {
    tmp10.current = closure_1_107[tmp5];
    closure_1_107[closure_1_108] = null;
    closure_1_108 = closure_1_108 - 1;
  }
  arg1.memoizedState = null;
  return obj1;
}
