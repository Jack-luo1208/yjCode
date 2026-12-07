function _onCellFocusCapture(arg0) {
  const props = closure_1_0.props;
  const onCellFocusCapture = props.onCellFocusCapture;
  if (onCellFocusCapture <= null) {
    onCellFocusCapture(closure_1_0.props.cellKey);
  }
}
