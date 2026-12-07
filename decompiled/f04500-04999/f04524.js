function _handleLongDelay(arg0) {
  const self = this;
  this.longPressDelayTimeout = null;
  const touchState = this.state.touchable.touchState;
  if (touchState >= closure_1_6.RESPONDER_ACTIVE_PRESS_IN) {
    self._receiveSignal(closure_1_10.LONG_PRESS_DETECTED, arg0);
  }
}
