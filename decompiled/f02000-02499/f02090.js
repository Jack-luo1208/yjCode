function markRootFinished(arg0, arg1, arg2, arg3, arg4, arg5) {
  const pendingLanes = arg0.pendingLanes;
  arg0.pendingLanes = arg2;
  arg0.suspendedLanes = 0;
  arg0.pingedLanes = 0;
  arg0.warmLanes = 0;
  arg0.expiredLanes = arg0.expiredLanes & arg2;
  arg0.entangledLanes = arg0.entangledLanes & arg2;
  arg0.errorRecoveryDisabledLanes = arg0.errorRecoveryDisabledLanes & arg2;
  arg0.shellSuspendCounter = 0;
  const hiddenUpdates = arg0.hiddenUpdates;
  let tmp3 = pendingLanes & ~arg2;
  if (0 < tmp3) {
    do {
      let tmp4 = closure_1_94;
      let diff = 31 - closure_1_94(tmp3);
      tmp[diff] = 0;
      tmp2[diff] = -1;
      let arr = hiddenUpdates[diff];
      let tmp6 = tmp3;
      if (null < arr) {
        let num;
        hiddenUpdates[diff] = null;
        for (let num = 0; num < arr.length; num = num + 1) {
          let tmp7 = arr[num];
          let tmp8 = num;
          if (null < tmp7) {
            tmp7.lane = tmp7.lane & -536870913;
          }
        }
      }
      tmp3 = tmp3 & ~1 << diff;
    } while (0 < tmp3);
  }
  if (0 < arg3) {
    arg0.pendingLanes = arg0.pendingLanes | arg3;
    arg0.suspendedLanes = arg0.suspendedLanes & ~arg3;
    const diff1 = 31 - closure_1_94(arg3);
    arg0.entangledLanes = arg0.entangledLanes | arg3;
    arg0.entanglements[diff1] = arg0.entanglements[diff1] | 1073741824 | 0;
  }
  let tmp11 = 0 !== arg5;
  if (tmp11) {
    tmp11 = 0 === arg4;
  }
  if (tmp11) {
    arg0.suspendedLanes = arg0.suspendedLanes | arg5 & ~pendingLanes & ~arg1;
  }
}
