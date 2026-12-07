function onResponderMove(arg0) {
  let tmp2;
  let touchHistory;
  try {
    touchHistory = arg0.touchHistory;
    tmp2 = closure_1_1;
  } catch (e) {
    if (tmp2._accountsForMovesUpTo < touchHistory.mostRecentTimeStamp) {
      const result = closure_2_6._updateGestureStateOnMove(tmp2, touchHistory);
      const obj = closure_1_0;
      if (closure_1_0.onPanResponderMove) {
        obj.onPanResponderMove(arg0, tmp2);
      }
    }
  }
}
