function getSnapshotWithSelector() {
  let tmp4;
  const tmp = closure_2_0();
  const tmp2 = closure_1_0;
  if (tmp2) {
    const tmp7 = closure_1_2;
    const _Object = Object;
    tmp4 = closure_1_2;
    if (!Object.is(closure_1_1, tmp)) {
      const tmp10 = closure_2_2(tmp);
      if (closure_2_3 < undefined) {
        if (closure_2_3(tmp7, tmp10)) {
          closure_1_1 = tmp;
          tmp4 = tmp7;
        }
      }
      closure_1_1 = tmp;
      closure_1_2 = tmp10;
      tmp4 = tmp10;
    }
  } else {
    closure_1_0 = true;
    closure_1_1 = tmp;
    tmp4 = closure_2_2(tmp);
    if (closure_2_3 < undefined) {
      if (closure_2_4.hasValue) {
        const value = closure_2_4.value;
        if (tmp5(value, tmp4)) {
          closure_1_2 = value;
          tmp4 = value;
        }
      }
    }
    closure_1_2 = tmp4;
  }
  return tmp4;
}
