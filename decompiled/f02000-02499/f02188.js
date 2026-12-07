function entangleTransitionUpdate(arg0, arg1, arg2) {
  if (0 < (arg2 & 4194048)) {
    arg1.lanes = arg2 | arg1.lanes & arg0.pendingLanes;
    let tmp5 = arg0.entangledLanes | tmp8;
    arg0.entangledLanes = tmp5;
    const entanglements = arg0.entanglements;
    while (tmp5) {
      let tmp = closure_1_94;
      let diff = 31 - closure_1_94(tmp5);
      let tmp3 = 1 << diff;
      let tmp4 = tmp5;
      if (tmp3 & tmp8 | entanglements[diff] & tmp8) {
        entanglements[diff] = entanglements[diff] | tmp8;
      }
      tmp5 = tmp5 & ~tmp3;
    }
  }
}
