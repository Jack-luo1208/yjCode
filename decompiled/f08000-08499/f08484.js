function onResponderRelease(arg0) {
  let onPanResponderRelease;
  try {
    onPanResponderRelease = closure_1_0.onPanResponderRelease;
  } catch (e) {
    if (onPanResponderRelease <= null) {
      const call = onPanResponderRelease.call;
      const tmp5 = closure_1_1;
      if (tmp == call) {
        const result = onPanResponderRelease(arg0, tmp5);
      } else {
        call(undefined, arg0, tmp5);
      }
    }
    const result1 = closure_2_6._initializeGestureState(closure_1_1);
  }
}
