function _endHighlight(arg0) {
  const self = this;
  closure_1 = this;
  closure_0 = arg0;
  if (this.touchableHandleActivePressOut) {
    if (self.touchableGetPressOutDelayMS) {
      if (self.touchableGetPressOutDelayMS()) {
        const _setTimeout = setTimeout;
        self.pressOutDelayTimeout = setTimeout(function() { /* body not rendered: F8511 */ }, self.touchableGetPressOutDelayMS());
      }
    }
    const result = self.touchableHandleActivePressOut(arg0);
  }
}
