function _onCellLayout(arg0, arg1, arg2) {
  const obj = closure_1_0;
  const _listMetrics = closure_1_0._listMetrics;
  const obj1 = { cellIndex: arg2, cellKey: arg1, layout: arg0.nativeEvent.layout, orientation: closure_1_0._orientation() };
  if (_listMetrics.notifyCellLayout(obj1)) {
    const result = obj._scheduleCellsToRenderUpdate();
  }
  const result1 = obj._triggerRemeasureForChildListsInCell(arg1);
  obj._computeBlankness();
  obj._updateViewableItems(obj.props, obj.state.cellsAroundViewport);
}
