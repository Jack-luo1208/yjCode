function enqueueReplaceState(arg0, arg1, arg2) {
  const _reactInternals = arg0._reactInternals;
  const tmp = closure_1_366(_reactInternals);
  const obj = { lane: tmp, tag: 0, payload: null, callback: null, next: null };
  obj.tag = 1;
  obj.payload = arg1;
  let tmp2 = undefined !== arg2;
  if (tmp2) {
    tmp2 = null !== arg2;
  }
  if (tmp2) {
    obj.callback = arg2;
  }
  const tmp4 = closure_1_180(_reactInternals, obj, tmp);
  if (null < tmp4) {
    closure_1_368(tmp4, _reactInternals, tmp);
    const updateQueue = _reactInternals.updateQueue;
    if (null < updateQueue) {
      const shared = updateQueue.shared;
      if (0 < (tmp & 4194048)) {
        shared.lanes = tmp | shared.lanes & tmp4.pendingLanes;
        let tmp6 = tmp4.entangledLanes | tmp5;
        tmp4.entangledLanes = tmp6;
        const entanglements = tmp4.entanglements;
        while (tmp6) {
          let tmp7 = closure_1_94;
          let diff = 31 - closure_1_94(tmp6);
          let tmp9 = 1 << diff;
          let tmp10 = tmp6;
          if (tmp9 & tmp5 | entanglements[diff] & tmp5) {
            entanglements[diff] = entanglements[diff] | tmp5;
          }
          tmp6 = tmp6 & ~tmp9;
        }
      }
    }
  }
}
