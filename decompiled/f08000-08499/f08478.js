function onStartShouldSetResponder(arg0) {
  let flag = false;
  const obj = closure_1_0;
  if (closure_1_0.onStartShouldSetPanResponder != null) {
    flag = obj.onStartShouldSetPanResponder(arg0, closure_1_1);
  }
  return flag;
}
