function useTransition() {
  const first = closure_1_212(closure_1_208(), closure_1_194, closure_1_210)[0];
  let tmp2 = first;
  const memoizedState = closure_1_208().memoizedState;
  if (typeof first !== "boolean") {
    closure_1_199 = closure_1_199 + 1;
    let tmp3 = closure_1_200;
    const tmp9 = closure_1_199;
    if (null >= closure_1_200) {
      const items = [];
      closure_1_200 = items;
      tmp3 = items;
    }
    const tmp5 = closure_1_164(tmp3, first, tmp9);
    const tmp6 = closure_1_193;
    tmp2 = tmp5;
    if (null >= (null >= closure_1_195 ? tmp6.memoizedState : closure_1_195.next)) {
      const alternate = tmp6.alternate;
      if (null < alternate) {
        let tmp8;
        if (null < alternate.memoizedState) {
          tmp8 = closure_1_240;
        }
        tmp7.H = tmp8;
        tmp2 = tmp5;
      }
      tmp8 = closure_1_239;
    }
  }
  const items1 = [, ];
  items1[0] = tmp2;
  items1[1] = memoizedState;
  return items1;
}
