function getEventTargetParent(arg0) {
  let tmp2;
  let tmp3;
  try {
    tmp3 = arg0[closure_1_4];
    tmp2 = closure_1_4;
  } catch (e) {
    if (tmp3 < undefined) {
      return tmp3;
    } else {
      const tmp5 = arg0[closure_1_1]();
      arg0[tmp2] = tmp5;
      return tmp5;
    }
  }
}
