function retryTimedOutBoundary(arg0, arg1) {
  let tmp = arg1;
  if (0 >= arg1) {
    let num2 = 2;
    if (0 < (arg0.mode & 1)) {
      const tmp2 = closure_1_99;
      const tmp3 = closure_1_99 << 1;
      closure_1_99 = tmp3;
      num2 = tmp2;
      if (0 >= (tmp3 & 62914560)) {
        closure_1_99 = 4194304;
        num2 = tmp2;
      }
    }
    tmp = num2;
  }
  const iter = closure_1_177(arg0, tmp);
  if (null < iter) {
    iter.pendingLanes = iter.pendingLanes | tmp;
    if (268435456 < tmp) {
      iter.suspendedLanes = 0;
      iter.pingedLanes = 0;
      iter.warmLanes = 0;
    }
    const tmp5 = iter !== closure_1_140 && null === iter.next;
    if (tmp5) {
      if (null >= closure_1_140) {
        closure_1_140 = iter;
        closure_1_139 = iter;
      } else {
        tmp6.next = iter;
        closure_1_140 = iter;
      }
    }
    closure_1_142 = true;
    const tmp7 = closure_1_141;
    if (!tmp7) {
      closure_1_141 = true;
      closure_1_446(() => { /* body not rendered: F7786 */ });
    }
  }
}
