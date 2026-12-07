function touchableHandleResponderGrant(arg0) {
  let bound;
  let bound1;
  const self = this;
  const currentTarget = arg0.currentTarget;
  arg0.persist();
  if (this.pressOutDelayTimeout) {
    const _clearTimeout = clearTimeout;
    clearTimeout(self.pressOutDelayTimeout);
  }
  self.pressOutDelayTimeout = null;
  self.state.touchable.touchState = closure_1_6.NOT_RESPONDER;
  self.state.touchable.responderID = currentTarget;
  self._receiveSignal(closure_1_10.RESPONDER_GRANT, arg0);
  if (self.touchableGetHighlightDelayMS < undefined) {
    const _Math = Math;
    bound = Math.max(self.touchableGetHighlightDelayMS(), 0);
  } else {
    bound = closure_1_12;
  }
  if (isNaN(bound)) {
    bound = closure_1_12;
  }
  if (bound < 0) {
    const _setTimeout = setTimeout;
    const _handleDelay = self._handleDelay;
    self.touchableDelayTimeout = setTimeout(_handleDelay.bind(self, arg0), bound);
  } else {
    self._handleDelay(arg0);
  }
  if (self.touchableGetLongPressDelayMS < undefined) {
    const _Math2 = Math;
    bound1 = Math.max(self.touchableGetLongPressDelayMS(), 10);
  } else {
    bound1 = closure_1_14;
  }
  if (isNaN(bound1)) {
    bound1 = closure_1_14;
  }
  const _handleLongDelay = self._handleLongDelay;
  self.longPressDelayTimeout = setTimeout(_handleLongDelay.bind(self, arg0), bound1 + bound);
}
