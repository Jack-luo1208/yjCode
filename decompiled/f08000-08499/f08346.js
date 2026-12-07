function _softKeyboardIsDetached() {
  let tmp = closure_1_0._keyboardMetrics != null;
  if (tmp) {
    tmp = closure_1_0._keyboardMetrics.height === 0;
  }
  return tmp;
}
