function scheduleUpdateOnFiber(arg0, arg1, arg2) {
  if (arg0 < closure_1_331) {
    arg0.pendingLanes = arg0.pendingLanes | arg2;
    if (268435456 < arg2) {
      arg0.suspendedLanes = 0;
      arg0.pingedLanes = 0;
      arg0.warmLanes = 0;
    }
    const tmp7 = closure_1_330 & 2;
    if (0 >= tmp7) {
      if (arg0 >= closure_1_331) {
        if (0 >= tmp7) {
          closure_1_342 = closure_1_342 | arg2;
        }
        if (4 >= closure_1_340) {
          closure_1_372(arg0, closure_1_333, closure_1_344, false);
        }
      }
      let tmp18 = arg0 !== closure_1_140;
      if (tmp18) {
        tmp18 = null === arg0.next;
      }
      if (tmp18) {
        if (null >= closure_1_140) {
          closure_1_140 = arg0;
          closure_1_139 = arg0;
        } else {
          tmp20.next = arg0;
          closure_1_140 = arg0;
        }
      }
      closure_1_142 = true;
      const tmp22 = closure_1_141;
      if (!tmp22) {
        closure_1_141 = true;
        closure_1_446(() => { /* body not rendered: F7786 */ });
      }
      let tmp25 = 2 === arg2;
      if (tmp25) {
        tmp25 = 0 === closure_1_330;
      }
      if (tmp25) {
        tmp25 = 0 === (arg1.mode & 1);
      }
      if (tmp25) {
        closure_1_351 = closure_1_84() + 500;
        closure_1_146(0, true);
      }
    }
  }
  closure_1_374(arg0, 0);
  closure_1_372(arg0, closure_1_333, closure_1_344, false);
}
