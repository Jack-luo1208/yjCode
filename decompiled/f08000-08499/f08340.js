function _handleResponderRelease(arg0) {
  const obj = closure_1_0;
  closure_1_0._isTouching = arg0.nativeEvent.touches.length !== 0;
  if (closure_1_0.props.onResponderRelease) {
    const props = obj.props;
    props.onResponderRelease(arg0);
  }
  if (typeof arg0.target !== "number") {
    const _default2 = closure_2_14.default;
    const result = _default2.currentlyFocusedInput();
    const tmp3 = closure_2_14;
    if (result <= null) {
      if (obj.props.keyboardShouldPersistTaps < "always") {
        if (obj._keyboardIsDismissible()) {
          if (arg0.target < result) {
            if (!obj._observedScrollSinceBecomingResponder) {
              if (!obj._becameResponderWhileAnimating) {
                const _default = tmp3.default;
                _default.blurTextInput(result);
              }
            }
          }
        }
      }
    }
  }
}
