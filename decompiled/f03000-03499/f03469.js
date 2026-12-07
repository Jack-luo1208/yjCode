function _createPressabilityConfig() {
  const self = this;
  closure_0 = this;
  const obj = { cancelable: !this.props.rejectResponderTermination, disabled: null, hitSlop: null, delayLongPress: null, delayPressIn: null, delayPressOut: null, minPressDuration: 0, pressRectOffset: null, onBlur: null, onFocus: null, onLongPress: null, onPress: null, onPressIn: null, onPressOut: null };
  let disabled = this.props.disabled;
  if (disabled > null) {
    disabled = self.props["aria-disabled"];
  }
  if (disabled > null) {
    const accessibilityState = self.props.accessibilityState;
    let disabled1;
    if (accessibilityState != null) {
      disabled1 = accessibilityState.disabled;
    }
    disabled = disabled1;
  }
  obj.disabled = disabled;
  obj.hitSlop = self.props.hitSlop;
  obj.delayLongPress = self.props.delayLongPress;
  obj.delayPressIn = self.props.delayPressIn;
  obj.delayPressOut = self.props.delayPressOut;
  obj.pressRectOffset = self.props.pressRetentionOffset;
  obj.onBlur = function onBlur() { /* body not rendered: F8102 */ };
  obj.onFocus = function onFocus() { /* body not rendered: F8103 */ };
  obj.onLongPress = self.props.onLongPress;
  obj.onPress = self.props.onPress;
  obj.onPressIn = function onPressIn() { /* body not rendered: F8104 */ };
  obj.onPressOut = function onPressOut() { /* body not rendered: F8105 */ };
  return obj;
}
