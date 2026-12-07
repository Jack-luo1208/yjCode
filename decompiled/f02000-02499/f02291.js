function pingSuspendedRoot(arg0, arg1, arg2) {
  const pingCache = arg0.pingCache;
  if (null < pingCache) {
    pingCache.delete(arg1);
  }
  arg0.pingedLanes = arg0.pingedLanes | arg0.suspendedLanes & arg2;
  arg0.warmLanes = arg0.warmLanes & ~arg2;
  let tmp3 = closure_1_331 === arg0;
  if (tmp3) {
    tmp3 = (closure_1_333 & arg2) === arg2;
  }
  if (tmp3) {
    if (4 >= closure_1_340) {
      if (0 >= (closure_1_330 & 2)) {
        closure_1_374(arg0, 0);
      } else {
        closure_1_343 = closure_1_343 | arg2;
      }
    } else {
      closure_1_343 = closure_1_343 | arg2;
    }
    if (closure_1_345 >= closure_1_333) {
      closure_1_345 = 0;
    }
  }
  const tmp17 = arg0 !== closure_1_140 && null === arg0.next;
  if (tmp17) {
    if (null >= closure_1_140) {
      closure_1_140 = arg0;
      closure_1_139 = arg0;
    } else {
      tmp18.next = arg0;
      closure_1_140 = arg0;
    }
  }
  closure_1_142 = true;
  const tmp19 = closure_1_141;
  if (!tmp19) {
    closure_1_141 = true;
    closure_1_446(() => { /* body not rendered: F7786 */ });
  }
}
