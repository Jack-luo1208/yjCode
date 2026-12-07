function onResponderEnd(arg0) {
  const tmp2 = closure_1_1;
  closure_1_1.numberActiveTouches = arg0.touchHistory.numberActiveTouches;
  const onPanResponderEnd = closure_1_0.onPanResponderEnd;
  if (onPanResponderEnd <= null) {
    const call = onPanResponderEnd.call;
    if (tmp == call) {
      onPanResponderEnd(arg0, tmp2);
    } else {
      call(undefined, arg0, tmp2);
    }
  }
}
