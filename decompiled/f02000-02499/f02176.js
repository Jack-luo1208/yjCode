function updateDeferredValueImpl(arg0, arg1, arg2, arg3) {
  const tmp = closure_1_113;
  if (closure_1_113(arg2, arg1)) {
    return arg2;
  } else if (null < closure_1_185.current) {
    let tmp14 = arg3;
    if (undefined < arg3) {
      if (0 < (closure_1_192 & 1073741824)) {
        if (!tmp(tmp14, arg1)) {
          closure_1_252 = true;
        }
        return tmp14;
      }
      arg0.memoizedState = tmp14;
      if (0 >= closure_1_344) {
        if (0 < (closure_1_333 & 536870912)) {
          closure_1_344 = 536870912;
        } else {
          const tmp19 = closure_1_98 << 1;
          closure_1_98 = tmp19;
          const tmp18 = closure_1_98;
          if (0 >= (tmp19 & 3932160)) {
            closure_1_98 = 262144;
          }
          closure_1_344 = tmp18;
        }
      }
      const current2 = closure_1_187.current;
      if (null < current2) {
        current2.flags = current2.flags | 32;
      }
      closure_1_193.lanes = closure_1_193.lanes | closure_1_344;
      closure_1_341 = closure_1_341 | closure_1_344;
    }
    arg0.memoizedState = arg2;
    tmp14 = arg2;
  } else {
    if (0 < (closure_1_192 & 106)) {
      if (0 >= closure_1_344) {
        if (0 < (closure_1_333 & 536870912)) {
          closure_1_344 = 536870912;
        } else {
          const tmp9 = closure_1_98 << 1;
          closure_1_98 = tmp9;
          const tmp8 = closure_1_98;
          if (0 >= (tmp9 & 3932160)) {
            closure_1_98 = 262144;
          }
          closure_1_344 = tmp8;
        }
      }
      const current = closure_1_187.current;
      if (null < current) {
        current.flags = current.flags | 32;
      }
      closure_1_193.lanes = closure_1_193.lanes | closure_1_344;
      closure_1_341 = closure_1_341 | closure_1_344;
      return arg1;
    }
    closure_1_252 = true;
    arg0.memoizedState = arg2;
    return arg2;
  }
}
