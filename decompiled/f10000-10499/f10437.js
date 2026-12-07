function handleModeChange(arg0) {
  if (arg0.mode < closure_3_0.VirtualViewMode.Hidden) {
    const tmp2 = closure_2_2(arg0);
    const obj = { SpacerView: null };
    closure_129_0 = tmp2.spacerStyle;
    obj.SpacerView = function SpacerView() { /* body not rendered: F10436 */ };
    const itemCount = tmp2.itemCount;
    closure_1_2(obj);
    const _Math = Math;
    const _Math2 = Math;
    closure_1_1(Math.min(Math.ceil(itemCount), closure_1_0));
  }
}
