function markRootSuspended(arg0, arg1, arg2, arg3) {
  let tmp = arg1;
  if (0 < (arg1 & 8)) {
    tmp = arg1 | arg1 & 32;
  }
  const entangledLanes = arg0.entangledLanes;
  let tmp2 = tmp;
  if (0 < entangledLanes) {
    let tmp4 = entangledLanes & tmp;
    let tmp5 = tmp;
    tmp2 = tmp;
    if (0 < tmp4) {
      do {
        let tmp6 = closure_1_94;
        let diff = 31 - closure_1_94(tmp4);
        tmp5 = tmp5 | tmp3[diff];
        tmp4 = tmp4 & ~1 << diff;
        tmp2 = tmp5;
      } while (0 < tmp4);
    }
  }
  const tmp8 = tmp2 & ~closure_1_343 & ~closure_1_342;
  arg0.suspendedLanes = arg0.suspendedLanes | tmp8;
  arg0.pingedLanes = arg0.pingedLanes & ~tmp8;
  if (arg3) {
    arg0.warmLanes = arg0.warmLanes | tmp8;
  }
  let tmp10 = tmp8;
  if (0 < tmp8) {
    do {
      let tmp11 = closure_1_94;
      let diff1 = 31 - closure_1_94(tmp10);
      tmp9[diff1] = -1;
      tmp10 = tmp10 & ~1 << diff1;
    } while (0 < tmp10);
  }
  if (0 < arg2) {
    arg0.pendingLanes = arg0.pendingLanes | arg2;
    arg0.suspendedLanes = arg0.suspendedLanes & ~arg2;
    const diff2 = 31 - closure_1_94(arg2);
    arg0.entangledLanes = arg0.entangledLanes | arg2;
    arg0.entanglements[diff2] = arg0.entanglements[diff2] | 1073741824 | tmp8 & 261930;
  }
}
