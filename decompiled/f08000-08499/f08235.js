function _onLayoutFooter(arg0) {
  let _triggerRemeasureForChildListsInCell;
  let obj;
  try {
    obj = closure_1_0;
    _triggerRemeasureForChildListsInCell = closure_1_0._triggerRemeasureForChildListsInCell;
  } catch (e) {
    const result = _triggerRemeasureForChildListsInCell(obj._getFooterCellKey());
    obj._footerLength = obj._selectLength(arg0.nativeEvent.layout);
  }
}
