function _onCellUnmount(arg0) {
  delete closure_1_0._cellRefs[arg0];
  const _listMetrics = closure_1_0._listMetrics;
  _listMetrics.notifyCellUnmounted(arg0);
}
