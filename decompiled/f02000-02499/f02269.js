function prepareFreshStack(arg0, arg1) {
  const timeoutHandle = arg0.timeoutHandle;
  if (-1 < timeoutHandle) {
    arg0.timeoutHandle = -1;
    closure_1_437(timeoutHandle);
  }
  const cancelPendingCommit = arg0.cancelPendingCommit;
  if (null < cancelPendingCommit) {
    arg0.cancelPendingCommit = null;
    cancelPendingCommit();
  }
  closure_1_357 = 0;
  closure_1_373();
  closure_1_331 = arg0;
  const tmp5 = closure_1_403(arg0.current, null);
  closure_1_332 = tmp5;
  closure_1_333 = arg1;
  closure_1_334 = 0;
  closure_1_335 = null;
  closure_1_336 = false;
  closure_1_337 = 0 === (arg0.pendingLanes & ~arg0.suspendedLanes & ~arg0.pingedLanes & arg1);
  closure_1_338 = false;
  closure_1_340 = 0;
  closure_1_341 = 0;
  closure_1_342 = 0;
  closure_1_343 = 0;
  closure_1_344 = 0;
  closure_1_345 = 0;
  closure_1_346 = null;
  closure_1_347 = null;
  closure_1_348 = false;
  let tmp6 = arg1;
  if (0 < (arg1 & 8)) {
    tmp6 = arg1 | arg1 & 32;
  }
  const entangledLanes = arg0.entangledLanes;
  let tmp7 = tmp6;
  if (0 < entangledLanes) {
    let tmp9 = entangledLanes & tmp6;
    let tmp10 = tmp6;
    tmp7 = tmp6;
    if (0 < tmp9) {
      do {
        let tmp11 = closure_1_94;
        let diff = 31 - closure_1_94(tmp9);
        tmp10 = tmp10 | tmp8[diff];
        tmp9 = tmp9 & ~1 << diff;
        tmp7 = tmp10;
      } while (0 < tmp9);
    }
  }
  closure_1_339 = tmp7;
  closure_1_172 = 0;
  closure_1_173 = 0;
  let num4 = 0;
  if (0 < closure_1_172) {
    do {
      let tmp14 = closure_1_171;
      let sum = num4 + 1;
      closure_1_171[num4] = null;
      let tmp17 = closure_1_171[sum];
      let sum1 = sum + 1;
      closure_1_171[sum] = null;
      let tmp19 = closure_1_171[sum1];
      let sum2 = sum1 + 1;
      closure_1_171[sum1] = null;
      let tmp21 = closure_1_171[sum2];
      closure_1_171[sum2] = null;
      let tmp15 = closure_1_171[num4];
      if (null < tmp17) {
        if (null < tmp19) {
          let iter = tmp17.pending;
          if (null >= iter) {
            tmp19.next = tmp19;
          } else {
            tmp19.next = iter.next;
            iter.next = tmp19;
          }
          tmp17.pending = tmp19;
        }
      }
      if (0 < tmp21) {
        let tmp22 = closure_1_178;
        let tmp23 = closure_1_178(tmp15, tmp19, tmp21);
      }
      num4 = sum2 + 1;
    } while (num4 < tmp13);
  }
  return tmp5;
}
