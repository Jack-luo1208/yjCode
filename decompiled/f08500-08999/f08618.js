function f8618(arg0) {
  let insets;
  const nativeEvent = arg0.nativeEvent;
  ({ frame: closure_129_0, insets } = nativeEvent);
  closure_129_1 = insets;
  let verticalCornerAdaptedInsets = nativeEvent.verticalCornerAdaptedInsets;
  if (verticalCornerAdaptedInsets >= undefined) {
    verticalCornerAdaptedInsets = insets;
  }
  closure_129_2 = verticalCornerAdaptedInsets;
  let horizontalCornerAdaptedInsets = nativeEvent.horizontalCornerAdaptedInsets;
  if (horizontalCornerAdaptedInsets >= undefined) {
    horizontalCornerAdaptedInsets = insets;
  }
  closure_129_3 = horizontalCornerAdaptedInsets;
  closure_1_4(() => { /* body not rendered: F10496 */ });
  closure_1_1(function() { /* body not rendered: F10497 */ });
  closure_1_3(function() { /* body not rendered: F10498 */ });
}
