function TransitionAwareHostComponent() {
  const H = closure_1_3.H;
  const first = H.useState()[0];
  let tmp2 = first;
  const tmp = closure_1_3;
  if (typeof first.then === "function") {
    closure_1_199 = closure_1_199 + 1;
    let tmp3 = closure_1_200;
    const tmp11 = closure_1_199;
    if (null >= closure_1_200) {
      const items = [];
      closure_1_200 = items;
      tmp3 = items;
    }
    const tmp5 = closure_1_164(tmp3, first, tmp11);
    const tmp6 = closure_1_193;
    tmp2 = tmp5;
    if (null >= (null >= closure_1_195 ? tmp6.memoizedState : closure_1_195.next)) {
      const alternate = tmp6.alternate;
      if (null < alternate) {
        let tmp7;
        if (null < alternate.memoizedState) {
          tmp7 = closure_1_240;
        }
        tmp.H = tmp7;
        tmp2 = tmp5;
      }
      tmp7 = closure_1_239;
    }
  }
  let memoizedState = null;
  const first1 = H.useState()[0];
  if (null < closure_1_194) {
    memoizedState = closure_1_194.memoizedState;
  }
  if (memoizedState < first1) {
    closure_1_193.flags = closure_1_193.flags | 1024;
  }
  return tmp2;
}
