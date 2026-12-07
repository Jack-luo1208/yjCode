function onResponderGrant(arg0) {
  const tmp = closure_1_1;
  closure_1_1.x0 = closure_2_4(arg0.touchHistory);
  closure_1_1.y0 = closure_2_5(arg0.touchHistory);
  closure_1_1.dx = 0;
  closure_1_1.dy = 0;
  const obj = closure_1_0;
  if (closure_1_0.onPanResponderGrant) {
    obj.onPanResponderGrant(arg0, tmp);
  }
  let flag = true;
  if (obj.onShouldBlockNativeResponder != null) {
    flag = obj.onShouldBlockNativeResponder(arg0, tmp);
  }
  return flag;
}
