function updateContainer(arg0, arg1, arg2, arg3) {
  const current = arg1.current;
  const tmp = closure_1_366(current);
  if (null >= arg1.context) {
    arg1.context = closure_1_109;
  } else {
    arg1.pendingContext = closure_1_109;
  }
  const obj = { lane: tmp, tag: 0, payload: { element: arg0 }, callback: null, next: null };
  let tmp4 = null;
  if (undefined < arg3) {
    tmp4 = arg3;
  }
  if (null < tmp4) {
    obj.callback = tmp4;
  }
  const tmp5 = closure_1_180(current, obj, tmp);
  if (null < tmp5) {
    closure_1_368(tmp5, current, tmp);
    const updateQueue = current.updateQueue;
    if (null < updateQueue) {
      const shared = updateQueue.shared;
      if (0 < (tmp & 4194048)) {
        shared.lanes = tmp | shared.lanes & tmp5.pendingLanes;
        let tmp7 = tmp5.entangledLanes | tmp6;
        tmp5.entangledLanes = tmp7;
        const entanglements = tmp5.entanglements;
        while (tmp7) {
          let tmp8 = closure_1_94;
          let diff = 31 - closure_1_94(tmp7);
          let tmp10 = 1 << diff;
          let tmp11 = tmp7;
          if (tmp10 & tmp6 | entanglements[diff] & tmp6) {
            entanglements[diff] = entanglements[diff] | tmp6;
          }
          tmp7 = tmp7 & ~tmp10;
        }
      }
    }
  }
  return tmp;
}
