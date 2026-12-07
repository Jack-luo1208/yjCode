function _updateGestureStateOnMove(arg0, arg1) {
  arg0.numberActiveTouches = arg1.numberActiveTouches;
  arg0.moveX = closure_1_0(arg1, arg0._accountsForMovesUpTo);
  arg0.moveY = closure_1_1(arg1, arg0._accountsForMovesUpTo);
  const _accountsForMovesUpTo = arg0._accountsForMovesUpTo;
  const tmp = closure_1_2(arg1, _accountsForMovesUpTo);
  const tmp2 = closure_1_0(arg1, _accountsForMovesUpTo);
  const sum = arg0.dx + (tmp2 - tmp);
  const tmp3 = closure_1_3(arg1, _accountsForMovesUpTo);
  const sum1 = arg0.dy + (closure_1_1(arg1, _accountsForMovesUpTo) - tmp3);
  const diff = arg1.mostRecentTimeStamp - arg0._accountsForMovesUpTo;
  arg0.vx = (sum - arg0.dx) / diff;
  arg0.vy = (sum1 - arg0.dy) / diff;
  arg0.dx = sum;
  arg0.dy = sum1;
  arg0._accountsForMovesUpTo = arg1.mostRecentTimeStamp;
}
