function _handleLongPress(arg0) {
  const self = this;
  if (this._touchState >= "RESPONDER_ACTIVE_PRESS_IN") {
    self._receiveSignal("LONG_PRESS_DETECTED", arg0);
  }
}
