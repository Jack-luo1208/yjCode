function onSheetDetentChanged(arg0) {
  const obj = { type: "sheetDetentChange", target: closure_1_0.key, data: { index: arg0.nativeEvent.index, stable: arg0.nativeEvent.isStable } };
  closure_2_2(obj);
}
