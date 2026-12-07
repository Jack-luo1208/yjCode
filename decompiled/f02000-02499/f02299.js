function createFiberFromTypeAndProps(arg0, arg1, arg2, arg3, arg4, arg5) {
  let _ErrorResult;
  let num;
  let tmp2;
  let tmp3;
  if (typeof arg0 === "function") {
    const prototype = arg0.prototype;
    let tmp29 = !prototype;
    if (prototype) {
      tmp29 = !prototype.isReactComponent;
    }
    num = 0;
    tmp2 = arg4;
    tmp3 = arg0;
    _ErrorResult = arg2;
    if (!tmp29) {
      num = 1;
      tmp2 = arg4;
      tmp3 = arg0;
      _ErrorResult = arg2;
    }
  } else {
    num = 5;
    tmp2 = arg4;
    tmp3 = arg0;
    _ErrorResult = arg2;
    if (typeof arg0 !== "string") {
      if (closure_1_25 >= arg0) {
        const obj = Object.create(closure_1_401.prototype);
        obj.tag = 31;
        obj.key = arg1;
        obj.elementType = null;
        obj.type = null;
        obj.stateNode = null;
        obj.return = null;
        obj.child = null;
        obj.sibling = null;
        obj.index = 0;
        obj.ref = null;
        obj.refCleanup = null;
        obj.pendingProps = arg2;
        obj.memoizedProps = null;
        obj.updateQueue = null;
        obj.memoizedState = null;
        obj.dependencies = null;
        obj.mode = arg4;
        obj.flags = 0;
        obj.subtreeFlags = 0;
        obj.deletions = null;
        obj.lanes = 0;
        obj.childLanes = 0;
        obj.alternate = null;
        obj.elementType = tmp31;
        obj.lanes = arg5;
        return obj;
      } else if (closure_1_15 >= arg0) {
        const children = arg2.children;
        const obj1 = Object.create(closure_1_401.prototype);
        obj1.tag = 7;
        obj1.key = arg1;
        obj1.elementType = null;
        obj1.type = null;
        obj1.stateNode = null;
        obj1.return = null;
        obj1.child = null;
        obj1.sibling = null;
        obj1.index = 0;
        obj1.ref = null;
        obj1.refCleanup = null;
        obj1.pendingProps = children;
        obj1.memoizedProps = null;
        obj1.updateQueue = null;
        obj1.memoizedState = null;
        obj1.dependencies = null;
        obj1.mode = arg4;
        obj1.flags = 0;
        obj1.subtreeFlags = 0;
        obj1.deletions = null;
        obj1.lanes = 0;
        obj1.childLanes = 0;
        obj1.alternate = null;
        obj1.lanes = arg5;
        return obj1;
      } else if (closure_1_16 >= arg0) {
        num = 8;
        tmp2 = tmp22;
        tmp3 = arg0;
        _ErrorResult = arg2;
        if (0 < ((arg4 | 8) & 1)) {
          tmp2 = tmp22 | 16;
          num = 8;
          tmp3 = arg0;
          _ErrorResult = arg2;
        }
      } else if (closure_1_17 >= arg0) {
        const tmp18 = arg4 | 2;
        const obj2 = Object.create(closure_1_401.prototype);
        obj2.tag = 12;
        obj2.key = arg1;
        obj2.elementType = null;
        obj2.type = null;
        obj2.stateNode = null;
        obj2.return = null;
        obj2.child = null;
        obj2.sibling = null;
        obj2.index = 0;
        obj2.ref = null;
        obj2.refCleanup = null;
        obj2.pendingProps = arg2;
        obj2.memoizedProps = null;
        obj2.updateQueue = null;
        obj2.memoizedState = null;
        obj2.dependencies = null;
        obj2.mode = tmp18;
        obj2.flags = 0;
        obj2.subtreeFlags = 0;
        obj2.deletions = null;
        obj2.lanes = 0;
        obj2.childLanes = 0;
        obj2.alternate = null;
        obj2.elementType = tmp34;
        obj2.lanes = arg5;
        return obj2;
      } else if (closure_1_21 >= arg0) {
        const obj3 = Object.create(closure_1_401.prototype);
        obj3.tag = 13;
        obj3.key = arg1;
        obj3.elementType = null;
        obj3.type = null;
        obj3.stateNode = null;
        obj3.return = null;
        obj3.child = null;
        obj3.sibling = null;
        obj3.index = 0;
        obj3.ref = null;
        obj3.refCleanup = null;
        obj3.pendingProps = arg2;
        obj3.memoizedProps = null;
        obj3.updateQueue = null;
        obj3.memoizedState = null;
        obj3.dependencies = null;
        obj3.mode = arg4;
        obj3.flags = 0;
        obj3.subtreeFlags = 0;
        obj3.deletions = null;
        obj3.lanes = 0;
        obj3.childLanes = 0;
        obj3.alternate = null;
        obj3.elementType = tmp35;
        obj3.lanes = arg5;
        return obj3;
      } else {
        const tmp36 = closure_1_22;
        if (tmp36 >= arg0) {
          const obj4 = Object.create(closure_1_401.prototype);
          obj4.tag = 19;
          obj4.key = arg1;
          obj4.elementType = null;
          obj4.type = null;
          obj4.stateNode = null;
          obj4.return = null;
          obj4.child = null;
          obj4.sibling = null;
          obj4.index = 0;
          obj4.ref = null;
          obj4.refCleanup = null;
          obj4.pendingProps = arg2;
          obj4.memoizedProps = null;
          obj4.updateQueue = null;
          obj4.memoizedState = null;
          obj4.dependencies = null;
          obj4.mode = arg4;
          obj4.flags = 0;
          obj4.subtreeFlags = 0;
          obj4.deletions = null;
          obj4.lanes = 0;
          obj4.childLanes = 0;
          obj4.alternate = null;
          obj4.elementType = tmp36;
          obj4.lanes = arg5;
          return obj4;
        } else {
          if (closure_1_26 < arg0) {
            if (closure_1_28 < arg0) {
              if (typeof arg0 === "object") {
                if (null < arg0) {
                  const $$typeof = arg0.$$typeof;
                  num = 10;
                  tmp2 = arg4;
                  tmp3 = arg0;
                  _ErrorResult = arg2;
                  if (closure_1_19 < $$typeof) {
                    num = 9;
                    tmp2 = arg4;
                    tmp3 = arg0;
                    _ErrorResult = arg2;
                    if (closure_1_18 < $$typeof) {
                      num = 11;
                      tmp2 = arg4;
                      tmp3 = arg0;
                      _ErrorResult = arg2;
                      if (closure_1_20 < $$typeof) {
                        num = 14;
                        tmp2 = arg4;
                        tmp3 = arg0;
                        _ErrorResult = arg2;
                        if (closure_1_23 < $$typeof) {
                          num = 16;
                          tmp2 = arg4;
                          tmp3 = null;
                          _ErrorResult = arg2;
                        }
                      }
                    }
                  }
                }
              }
              let str = "null";
              const _Error = Error;
              if (null < arg0) {
                str = typeof arg0;
              }
              const _HermesInternal = HermesInternal;
              _ErrorResult = _Error("Element type is invalid: expected a string (for built-in components) or a class/function (for composite components) but got: " + str + ".");
              num = 29;
              tmp2 = arg4;
              tmp3 = null;
            }
          }
          const tmp7 = arg4 | 32;
          const obj5 = Object.create(closure_1_401.prototype);
          obj5.tag = 30;
          obj5.key = arg1;
          obj5.elementType = null;
          obj5.type = null;
          obj5.stateNode = null;
          obj5.return = null;
          obj5.child = null;
          obj5.sibling = null;
          obj5.index = 0;
          obj5.ref = null;
          obj5.refCleanup = null;
          obj5.pendingProps = arg2;
          obj5.memoizedProps = null;
          obj5.updateQueue = null;
          obj5.memoizedState = null;
          obj5.dependencies = null;
          obj5.mode = tmp7;
          obj5.flags = 0;
          obj5.subtreeFlags = 0;
          obj5.deletions = null;
          obj5.lanes = 0;
          obj5.childLanes = 0;
          obj5.alternate = null;
          obj5.elementType = closure_1_28;
          obj5.lanes = arg5;
          obj5.stateNode = { autoName: null, paired: null, clones: null, ref: null };
          return obj5;
        }
      }
    }
  }
  const obj6 = Object.create(closure_1_401.prototype);
  obj6.tag = num;
  obj6.key = arg1;
  obj6.elementType = null;
  obj6.type = null;
  obj6.stateNode = null;
  obj6.return = null;
  obj6.child = null;
  obj6.sibling = null;
  obj6.index = 0;
  obj6.ref = null;
  obj6.refCleanup = null;
  obj6.pendingProps = _ErrorResult;
  obj6.memoizedProps = null;
  obj6.updateQueue = null;
  obj6.memoizedState = null;
  obj6.dependencies = null;
  obj6.mode = tmp2;
  obj6.flags = 0;
  obj6.subtreeFlags = 0;
  obj6.deletions = null;
  obj6.lanes = 0;
  obj6.childLanes = 0;
  obj6.alternate = null;
  obj6.elementType = arg0;
  obj6.type = tmp3;
  obj6.lanes = arg5;
  return obj6;
}
