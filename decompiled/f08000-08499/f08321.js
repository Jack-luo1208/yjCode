function scrollResponderScrollNativeHandleToKeyboard(arg0, arg1, arg2) {
  let num = arg1;
  const tmp = closure_1_0;
  if (!num) {
    num = 0;
  }
  tmp._additionalScrollOffset = num;
  tmp._preventNegativeScrollOffset = arg2;
  if (tmp._innerView.nativeInstance <= null) {
    if (typeof arg0 === "number") {
      const _default = closure_2_6.default;
      _default.measureLayout(arg0, closure_2_22.default(closure_2_5.findNodeHandle(tmp)), tmp._textInputFocusError, tmp._inputMeasureAndScrollToKeyboard);
    } else {
      arg0.measureLayout(tmp._innerView.nativeInstance, tmp._inputMeasureAndScrollToKeyboard, tmp._textInputFocusError);
    }
  }
}
