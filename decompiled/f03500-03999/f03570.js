function __onAnimatedValueUpdateReceived(arg0, arg1) {
  let _updateValue;
  let self;
  try {
    self = this;
    _updateValue = this._updateValue;
  } catch (e) {
    _updateValue(arg0, false);
    if (arg1 <= null) {
      self._offset = arg1;
    }
  }
}
