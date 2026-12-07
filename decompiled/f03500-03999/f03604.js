function ease(arg0) {
  let tmp = closure_1_2;
  if (!tmp) {
    const bezierResult = closure_1_3.bezier(0.42, 0, 1, 1);
    closure_1_2 = bezierResult;
    tmp = bezierResult;
  }
  return tmp(arg0);
}
