function _handleMomentumScrollBegin(arg0) {
  const _performance = closure_2_0.performance;
  closure_1_0._lastMomentumScrollBeginTime = _performance.now();
  const tmp = closure_1_0;
  if (closure_1_0.props.onMomentumScrollBegin) {
    const props = tmp.props;
    const result = props.onMomentumScrollBegin(arg0);
  }
}
