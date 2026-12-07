function _onSelectionChange(arg0) {
  const obj = closure_1_0;
  if (closure_1_0.onSelectionChange) {
    obj.onSelectionChange(arg0);
  }
  if (closure_1_1.current <= null) {
    const obj1 = { mostRecentEventCount: null, selection: null };
    obj1.mostRecentEventCount = closure_1_3;
    obj1.selection = arg0.nativeEvent.selection;
    closure_1_6(obj1);
  }
}
