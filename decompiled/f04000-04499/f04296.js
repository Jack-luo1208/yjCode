function _createPressabilityConfig() {
  let disabled;
  const self = this;
  closure_0 = this;
  const obj = { cancelable: !this.props.rejectResponderTermination, disabled: null, hitSlop: null, delayLongPress: null, delayPressIn: null, delayPressOut: null, minPressDuration: 0, pressRectOffset: null, android_disableSound: null, onBlur: null, onFocus: null, onLongPress: null, onPress: null, onPressIn: null, onPressOut: null };
  if (this.props.disabled <= null) {
    disabled = self.props.disabled;
  } else {
    const accessibilityState = self.props.accessibilityState;
    if (accessibilityState != null) {
      disabled = accessibilityState.disabled;
    }
  }
  obj.disabled = disabled;
  obj.hitSlop = self.props.hitSlop;
  obj.delayLongPress = self.props.delayLongPress;
  obj.delayPressIn = self.props.delayPressIn;
  obj.delayPressOut = self.props.delayPressOut;
  obj.pressRectOffset = self.props.pressRetentionOffset;
  obj.android_disableSound = self.props.touchSoundDisabled;
  obj.onBlur = function onBlur() { /* body not rendered: F8445 */ };
  obj.onFocus = function onFocus() { /* body not rendered: F8446 */ };
  obj.onLongPress = self.props.onLongPress;
  obj.onPress = function onPress() { /* body not rendered: F8447 */ };
  obj.onPressIn = function onPressIn() { /* body not rendered: F8448 */ };
  obj.onPressOut = function onPressOut() { /* body not rendered: F8449 */ };
  return obj;
}
