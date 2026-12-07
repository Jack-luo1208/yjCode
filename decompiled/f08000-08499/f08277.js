function _onLayout(arg0) {
  const tmp = closure_1_0;
  const props = closure_1_0.props;
  const onCellLayout = props.onCellLayout;
  if (onCellLayout <= null) {
    onCellLayout(arg0, tmp.props.cellKey, tmp.props.index);
  }
}
