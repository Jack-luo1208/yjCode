function onMoveShouldSetResponder(arg0) {
  let flag = false;
  const obj = closure_1_0;
  if (closure_1_0.onMoveShouldSetPanResponder != null) {
    flag = obj.onMoveShouldSetPanResponder(arg0, closure_1_1);
  }
  return flag;
}
