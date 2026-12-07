function componentDidMount() {
  const self = this;
  const tmp = closure_1_3;
  const _default = closure_1_3.default;
  if (!_default.isVisible()) {
    self._keyboardEvent = null;
    self._setBottom(0);
  }
  const items = [, ];
  const _default2 = tmp.default;
  items[0] = _default2.addListener("keyboardDidHide", self._onKeyboardHide);
  const _default3 = tmp.default;
  items[1] = _default3.addListener("keyboardDidShow", self._onKeyboardChange);
  self._subscriptions = items;
}
