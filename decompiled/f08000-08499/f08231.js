function _onCellFocusCapture(arg0) {
  const obj = closure_1_0;
  closure_1_0._lastFocusedCellKey = arg0;
  const ReactNativeFeatureFlags = closure_2_16.ReactNativeFeatureFlags;
  if (ReactNativeFeatureFlags.deferFlatListFocusChangeRenderUpdate()) {
    const result = obj._scheduleCellsToRenderUpdate();
  } else {
    obj._updateCellsToRender();
  }
}
