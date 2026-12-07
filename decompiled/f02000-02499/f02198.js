function updateMemoComponent(arg0, arg1, arg2, arg3, arg4) {
  if (null >= arg0) {
    const type = arg2.type;
    if (typeof type === "function") {
      const prototype = type.prototype;
      let tmp6 = !prototype;
      if (prototype) {
        tmp6 = !prototype.isReactComponent;
      }
      if (tmp6) {
        if (undefined >= type.defaultProps) {
          if (null >= arg2.compare) {
            arg1.tag = 15;
            arg1.type = type;
            return closure_1_255(arg0, arg1, type, arg3, arg4);
          }
        }
      }
    }
    const tmp17 = closure_1_404(arg2.type, null, arg3, 0, arg1.mode, arg4);
    tmp17.ref = arg1.ref;
    tmp17.return = arg1;
    arg1.child = tmp17;
    return tmp17;
  } else {
    const child = arg0.child;
    let flag3 = true;
    if (0 >= (arg0.lanes & arg4)) {
      const dependencies = arg0.dependencies;
      let flag = false;
      if (null < dependencies) {
        let iter = dependencies.firstContext;
        let flag2 = false;
        if (null < iter) {
          flag2 = true;
          while (closure_1_113(iter.context._currentValue2, iter.memoizedValue)) {
            iter = iter.next;
            flag2 = false;
            if (null >= iter) {
              break;
            }
          }
        }
        flag = false;
        if (flag2) {
          flag = true;
        }
      }
      flag3 = flag;
    }
    if (!flag3) {
      let compare = arg2.compare;
      const memoizedProps = child.memoizedProps;
      if (null >= compare) {
        compare = closure_1_158;
      }
      if (compare(memoizedProps, arg3)) {
        if (arg0.ref >= arg1.ref) {
          return closure_1_265(arg0, arg1, arg4);
        }
      }
    }
    arg1.flags = arg1.flags | 1;
    const tmp5 = closure_1_403(child, arg3);
    tmp5.ref = arg1.ref;
    tmp5.return = arg1;
    arg1.child = tmp5;
    return tmp5;
  }
}
