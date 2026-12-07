function onStartShouldSetResponderCapture(arg0) {
  let touches;
  try {
    touches = arg0.nativeEvent.touches;
  } catch (e) {
    if (touches.length >= 1) {
      const result = closure_2_6._initializeGestureState(closure_1_1);
    }
    closure_1_1.numberActiveTouches = arg0.touchHistory.numberActiveTouches;
    let flag = false;
    const obj = closure_1_0;
    if (closure_1_0.onStartShouldSetPanResponderCapture != null) {
      flag = obj.onStartShouldSetPanResponderCapture(arg0, tmp5);
    }
    return flag;
  }
}
