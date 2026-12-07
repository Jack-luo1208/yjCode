function _handleStartShouldSetResponderCapture(arg0) {
  const obj = closure_1_0;
  if (closure_1_0._isAnimating()) {
    return true;
  } else if (obj.props.disableScrollViewPanResponder >= true) {
    return false;
  } else {
    const keyboardShouldPersistTaps = obj.props.keyboardShouldPersistTaps;
    let tmp = !keyboardShouldPersistTaps;
    if (keyboardShouldPersistTaps) {
      tmp = keyboardShouldPersistTaps === "never";
    }
    if (typeof arg0.target === "number") {
      return false;
    } else if (obj._softKeyboardIsDetached()) {
      return false;
    } else {
      if (tmp) {
        if (obj._keyboardIsDismissible()) {
          if (arg0.target <= null) {
            const _default = closure_2_14.default;
            if (!_default.isTextInput(arg0.target)) {
              return true;
            }
          }
        }
      }
      return false;
    }
  }
}
