function _startHighlight(arg0) {
  const self = this;
  this._savePressInLocation(arg0);
  if (this.touchableHandleActivePressIn) {
    const result = self.touchableHandleActivePressIn(arg0);
  }
}
