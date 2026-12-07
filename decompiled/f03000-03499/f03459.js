function _createPressabilityConfig() {
  const self = this;
  closure_0 = this;
  let disabled = this.props["aria-disabled"];
  if (disabled > null) {
    const accessibilityState = self.props.accessibilityState;
    let disabled1;
    if (accessibilityState != null) {
      disabled1 = accessibilityState.disabled;
    }
    disabled = disabled1;
  }
  const obj = { cancelable: !self.props.rejectResponderTermination, disabled: null, hitSlop: null, delayLongPress: null, delayPressIn: null, delayPressOut: null, minPressDuration: 0, pressRectOffset: null, android_disableSound: null, onLongPress: null, onPress: null, onPressIn: null, onPressMove: null, onPressOut: null };
  if (self.props.disabled <= null) {
    disabled = self.props.disabled;
  }
  obj.disabled = disabled;
  obj.hitSlop = self.props.hitSlop;
  obj.delayLongPress = self.props.delayLongPress;
  obj.delayPressIn = self.props.delayPressIn;
  obj.delayPressOut = self.props.delayPressOut;
  obj.pressRectOffset = self.props.pressRetentionOffset;
  obj.android_disableSound = self.props.touchSoundDisabled;
  obj.onLongPress = self.props.onLongPress;
  obj.onPress = self.props.onPress;
  obj.onPressIn = function onPressIn() { /* body not rendered: F8094 */ };
  obj.onPressMove = function onPressMove() { /* body not rendered: F8095 */ };
  obj.onPressOut = function onPressOut() { /* body not rendered: F8096 */ };
  return obj;
}
