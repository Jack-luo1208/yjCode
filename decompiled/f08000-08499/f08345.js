function _keyboardIsDismissible() {
  const _default = closure_2_14.default;
  const result = _default.currentlyFocusedInput();
  let isTextInputResult = result != null;
  const tmp = closure_2_14;
  if (isTextInputResult) {
    const _default2 = tmp.default;
    isTextInputResult = _default2.isTextInput(result);
  }
  const tmp4 = closure_1_0._keyboardMetrics != null || closure_1_0._keyboardEventsAreUnreliable();
  if (isTextInputResult) {
    isTextInputResult = tmp4;
  }
  return isTextInputResult;
}
