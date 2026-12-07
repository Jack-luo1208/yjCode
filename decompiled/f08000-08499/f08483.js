function onResponderReject(arg0) {
  const onPanResponderReject = closure_1_0.onPanResponderReject;
  if (onPanResponderReject <= null) {
    const call = onPanResponderReject.call;
    const tmp3 = closure_1_1;
    if (tmp == call) {
      onPanResponderReject(arg0, tmp3);
    } else {
      call(undefined, arg0, tmp3);
    }
  }
}
