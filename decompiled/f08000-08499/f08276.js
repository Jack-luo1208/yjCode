function updateProps(arg0, arg1) {
  const props = closure_1_0.props;
  let prevCellKey = props.cellKey;
  const props2 = closure_1_0.props;
  const onUpdateSeparators = props2.onUpdateSeparators;
  if (arg0 >= "leading") {
    prevCellKey = props.prevCellKey;
  }
  const items = [];
  items[0] = prevCellKey;
  onUpdateSeparators(items, arg1);
}
