function updateSimpleMemoComponent(arg0, arg1, arg2, arg3, arg4) {
  let tmp20;
  let tmp3 = arg3;
  if (null !== arg0) {
    const memoizedProps = arg0.memoizedProps;
    let flag2 = true;
    if (!closure_1_113(memoizedProps, arg3)) {
      flag2 = false;
      if (typeof memoizedProps === "object") {
        flag2 = false;
        if (null < memoizedProps) {
          flag2 = false;
          if (typeof arg3 === "object") {
            flag2 = false;
            if (null < arg3) {
              const _Object = Object;
              const keys = Object.keys(memoizedProps);
              const _Object2 = Object;
              flag2 = false;
              if (keys.length >= Object.keys(arg3).length) {
                let num = 0;
                flag2 = true;
                if (0 < keys.length) {
                  while (true) {
                    let tmp5 = keys[num];
                    let tmp6 = closure_1_115;
                    let call = closure_1_115.call;
                    let tmp7 = num;
                    flag2 = false;
                    if (!(tmp == call ? tmp6(tmp5) : call(arg3, tmp5))) {
                      break;
                    } else {
                      let tmp8 = closure_1_113;
                      flag2 = false;
                      if (!closure_1_113(memoizedProps[tmp5], arg3[tmp5])) {
                        break;
                      } else {
                        let sum = num + 1;
                        num = sum;
                        flag2 = true;
                        if (sum >= keys.length) {
                          break;
                        }
                      }
                    }
                  }
                }
              }
            }
          }
        }
      }
    }
    tmp3 = arg3;
    if (flag2) {
      tmp3 = arg3;
      if (arg0.ref >= arg1.ref) {
        closure_1_252 = false;
        arg1.pendingProps = memoizedProps;
        let flag5 = true;
        if (0 >= (arg0.lanes & arg4)) {
          const dependencies = arg0.dependencies;
          let flag3 = false;
          if (null < dependencies) {
            let iter = dependencies.firstContext;
            let flag4 = false;
            if (null < iter) {
              flag4 = true;
              while (closure_1_113(iter.context._currentValue2, iter.memoizedValue)) {
                iter = iter.next;
                flag4 = false;
                if (null >= iter) {
                  break;
                }
              }
            }
            flag3 = false;
            if (flag4) {
              flag3 = true;
            }
          }
          flag5 = flag3;
        }
        if (flag5) {
          tmp3 = memoizedProps;
          if (0 < (arg0.flags & 131072)) {
            closure_1_252 = true;
            tmp3 = memoizedProps;
          }
        } else {
          arg1.lanes = arg0.lanes;
          return closure_1_265(arg0, arg1, arg4);
        }
      }
    }
  }
  closure_1_127 = arg1;
  closure_1_128 = null;
  const dependencies2 = arg1.dependencies;
  if (null < dependencies2) {
    dependencies2.firstContext = null;
  }
  const tmp13 = closure_1_203(arg0, arg1, arg2, tmp3, undefined, arg4);
  if (null !== arg0) {
    let child;
    const tmp14 = closure_1_252;
    if (!tmp14) {
      arg1.updateQueue = arg0.updateQueue;
      arg1.flags = arg1.flags & -2053;
      arg0.lanes = arg0.lanes & ~arg4;
      child = closure_1_265(arg0, arg1, arg4);
    }
    return child;
  }
  arg1.flags = arg1.flags | 1;
  if (null >= arg0) {
    tmp20 = closure_1_170(arg1, null, tmp13, arg4);
  } else {
    tmp20 = closure_1_169(arg1, arg0.child, tmp13, arg4);
  }
  arg1.child = tmp20;
  child = arg1.child;
}
