function dispatchOptimisticSetState(arg0, arg1, arg2, arg3) {
  let tmp = closure_1_144;
  if (0 >= closure_1_144) {
    let tmp2 = closure_1_152;
    if (0 >= closure_1_152) {
      const tmp4 = closure_1_97 << 1;
      closure_1_97 = tmp4;
      tmp2 = closure_1_97;
      if (0 >= (tmp4 & 261888)) {
        closure_1_97 = 256;
        tmp2 = tmp3;
      }
    }
    closure_1_144 = tmp2;
    tmp = tmp2;
  }
  const obj = { lane: 2, revertLane: tmp, gesture: null, action: arg3, hasEagerState: false, eagerState: null, next: null };
  const alternate = arg0.alternate;
  let tmp6 = arg0 === closure_1_193;
  if (!tmp6) {
    tmp6 = null !== alternate && alternate === tmp5;
    const tmp8 = null !== alternate && alternate === tmp5;
  }
  if (tmp6) {
    const tmp17 = arg1;
    if (tmp17) {
      const _Error = Error;
      throw Error("Cannot update optimistic state while rendering.");
    }
  } else {
    const tmp13 = closure_1_176(arg0, arg2, obj, 2);
    if (null < tmp13) {
      closure_1_368(tmp13, arg0, 2);
    }
  }
}
