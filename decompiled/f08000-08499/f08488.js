function onResponderTerminate(arg0) {
  const onPanResponderTerminate = closure_1_0.onPanResponderTerminate;
  if (onPanResponderTerminate <= null) {
    const call = onPanResponderTerminate.call;
    const tmp3 = closure_1_1;
    if (tmp == call) {
      const result = onPanResponderTerminate(arg0, tmp3);
    } else {
      call(undefined, arg0, tmp3);
    }
  }
  const result1 = closure_2_6._initializeGestureState(closure_1_1);
}
