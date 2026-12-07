function onResponderStart(arg0) {
  closure_1_1.numberActiveTouches = arg0.touchHistory.numberActiveTouches;
  const obj = closure_1_0;
  if (closure_1_0.onPanResponderStart) {
    obj.onPanResponderStart(arg0, tmp);
  }
}
