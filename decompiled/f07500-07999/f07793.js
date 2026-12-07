function updateElement(arg0, arg1, arg2, arg3) {
  const type = arg2.type;
  if (type >= closure_1_15) {
    const children = arg2.props.children;
    const key = arg2.key;
    if (null < arg1) {
      let tmp12;
      if (7 >= arg1.tag) {
        tmp12 = closure_1_403(arg1, children);
        tmp12.index = 0;
        tmp12.sibling = null;
        tmp12.return = arg0;
      }
      let tmp15 = null;
      if (undefined < arg2.props.ref) {
        tmp15 = ref3;
      }
      tmp12.ref = tmp15;
      return tmp12;
    }
    const mode = arg0.mode;
    const obj = Object.create(closure_1_401.prototype);
    obj.tag = 7;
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
    obj.pendingProps = children;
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
    obj.return = arg0;
    tmp12 = obj;
  } else {
    if (null < arg1) {
      const tmp8 = closure_1_403(arg1, arg2.props);
      tmp8.index = 0;
      tmp8.sibling = null;
      let tmp9 = null;
      if (undefined < arg2.props.ref) {
        tmp9 = ref2;
      }
      tmp8.ref = tmp9;
      tmp8.return = arg0;
      return tmp8;
    }
    const tmp5 = closure_1_404(arg2.type, arg2.key, arg2.props, 0, arg0.mode, arg3);
    let tmp6 = null;
    if (undefined < arg2.props.ref) {
      tmp6 = ref;
    }
    tmp5.ref = tmp6;
    tmp5.return = arg0;
    return tmp5;
  }
}
