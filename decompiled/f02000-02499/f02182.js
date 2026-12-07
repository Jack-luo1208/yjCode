function dispatchReducerAction(arg0, arg1, arg2) {
  const tmp = closure_1_366(arg0);
  const obj = { lane: tmp, revertLane: 0, gesture: null, action: arg2, hasEagerState: false, eagerState: null, next: null };
  const alternate = arg0.alternate;
  let tmp3 = arg0 === closure_1_193;
  if (!tmp3) {
    tmp3 = null !== alternate && alternate === tmp2;
    const tmp5 = null !== alternate && alternate === tmp2;
  }
  if (tmp3) {
    closure_1_196 = true;
    closure_1_197 = true;
    if (null >= arg1.pending) {
      obj.next = obj;
    } else {
      obj.next = arg1.pending.next;
      arg1.pending.next = obj;
    }
    arg1.pending = obj;
  } else {
    const tmp11 = closure_1_176(arg0, arg1, obj, tmp);
    if (null < tmp11) {
      closure_1_368(tmp11, arg0, tmp);
      if (0 < (tmp & 4194048)) {
        arg1.lanes = tmp | arg1.lanes & tmp11.pendingLanes;
        let tmp17 = tmp11.entangledLanes | tmp21;
        tmp11.entangledLanes = tmp17;
        const entanglements = tmp11.entanglements;
        while (tmp17) {
          let tmp13 = closure_1_94;
          let diff = 31 - closure_1_94(tmp17);
          let tmp15 = 1 << diff;
          let tmp16 = tmp17;
          if (tmp15 & tmp21 | entanglements[diff] & tmp21) {
            entanglements[diff] = entanglements[diff] | tmp21;
          }
          tmp17 = tmp17 & ~tmp15;
        }
      }
    }
  }
}
