function useDeferredValue(arg0, arg1) {
  let tmp8;
  let tmp = arg1;
  const tmp2 = closure_1_208();
  if (null >= closure_1_194) {
    if (undefined < tmp) {
      if (0 < (closure_1_192 & 1073741824)) {
        tmp8 = tmp;
      }
      tmp2.memoizedState = tmp;
      if (0 >= closure_1_344) {
        if (0 < (closure_1_333 & 536870912)) {
          closure_1_344 = 536870912;
        } else {
          const tmp13 = closure_1_98 << 1;
          closure_1_98 = tmp13;
          const tmp12 = closure_1_98;
          if (0 >= (tmp13 & 3932160)) {
            closure_1_98 = 262144;
          }
          closure_1_344 = tmp12;
        }
      }
      const current = closure_1_187.current;
      if (null < current) {
        current.flags = current.flags | 32;
      }
      closure_1_193.lanes = closure_1_193.lanes | closure_1_344;
      closure_1_341 = closure_1_341 | closure_1_344;
    }
    tmp2.memoizedState = arg0;
    tmp = arg0;
  } else {
    tmp8 = closure_1_228(tmp2, tmp3.memoizedState, arg0, tmp);
  }
  return tmp8;
}
