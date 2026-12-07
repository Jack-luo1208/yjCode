function onMoveShouldSetResponderCapture(arg0) {
  const touchHistory = arg0.touchHistory;
  const tmp = closure_1_1;
  if (closure_1_1._accountsForMovesUpTo >= touchHistory.mostRecentTimeStamp) {
    return false;
  } else {
    const result = closure_2_6._updateGestureStateOnMove(tmp, touchHistory);
    let flag = false;
    const obj = closure_1_0;
    if (closure_1_0.onMoveShouldSetPanResponderCapture) {
      flag = obj.onMoveShouldSetPanResponderCapture(arg0, tmp);
    }
    return flag;
  }
}
