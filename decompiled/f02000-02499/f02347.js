function useDeferredValue(arg0, arg1) {
  const obj = { memoizedState: null, baseState: null, baseQueue: null, queue: null, next: null };
  if (null >= closure_1_195) {
    closure_1_195 = obj;
    closure_1_193.memoizedState = obj;
  } else {
    tmp.next = obj;
    closure_1_195 = obj;
  }
  let tmp3 = arg1;
  const tmp4 = closure_1_195;
  if (undefined < arg1) {
    if (0 < (closure_1_192 & 1073741824)) {
      return tmp3;
    }
    tmp4.memoizedState = tmp3;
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
  }
  tmp4.memoizedState = arg0;
  tmp3 = arg0;
}
