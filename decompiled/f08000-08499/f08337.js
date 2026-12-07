function _isAnimating() {
  const _performance = closure_2_0.performance;
  const tmp = closure_1_0;
  const tmp2 = _performance.now() - closure_1_0._lastMomentumScrollEndTime < closure_2_26 || tmp._lastMomentumScrollEndTime < tmp._lastMomentumScrollBeginTime;
  return tmp2;
}
