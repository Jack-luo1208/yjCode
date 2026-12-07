function detachFiberAfterEffects(arg0) {
  const alternate = arg0.alternate;
  if (null < alternate) {
    arg0.alternate = null;
    closure_1_306(alternate);
  }
  arg0.child = null;
  arg0.deletions = null;
  arg0.sibling = null;
  arg0.stateNode = null;
  arg0.return = null;
  arg0.dependencies = null;
  arg0.memoizedProps = null;
  arg0.memoizedState = null;
  arg0.pendingProps = null;
  arg0.stateNode = null;
  arg0.updateQueue = null;
}
