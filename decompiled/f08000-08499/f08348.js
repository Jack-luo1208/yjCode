function _handleTouchEnd(arg0) {
  const obj = closure_1_0;
  closure_1_0._isTouching = arg0.nativeEvent.touches.length !== 0;
  const keyboardShouldPersistTaps = closure_1_0.props.keyboardShouldPersistTaps;
  let tmp = !keyboardShouldPersistTaps;
  if (keyboardShouldPersistTaps) {
    tmp = keyboardShouldPersistTaps === "never";
  }
  const _default = closure_2_14.default;
  const result = _default.currentlyFocusedInput();
  const tmp2 = closure_2_14;
  if (result <= null) {
    if (arg0.target < result) {
      if (obj._softKeyboardIsDetached()) {
        if (obj._keyboardIsDismissible()) {
          if (tmp) {
            const _default2 = tmp2.default;
            _default2.blurTextInput(result);
          }
        }
      }
    }
  }
  if (obj.props.onTouchEnd) {
    const props = obj.props;
    props.onTouchEnd(arg0);
  }
}
