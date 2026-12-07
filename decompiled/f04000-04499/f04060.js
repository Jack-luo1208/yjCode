function componentDidMount() {
  const _default = closure_1_13.default;
  this._keyboardMetrics = _default.metrics();
  this._additionalScrollOffset = 0;
  const _default2 = closure_1_13.default;
  this._subscriptionKeyboardWillShow = _default2.addListener("keyboardWillShow", this.scrollResponderKeyboardWillShow);
  const _default3 = closure_1_13.default;
  this._subscriptionKeyboardWillHide = _default3.addListener("keyboardWillHide", this.scrollResponderKeyboardWillHide);
  const _default4 = closure_1_13.default;
  this._subscriptionKeyboardDidShow = _default4.addListener("keyboardDidShow", this.scrollResponderKeyboardDidShow);
  const _default5 = closure_1_13.default;
  this._subscriptionKeyboardDidHide = _default5.addListener("keyboardDidHide", this.scrollResponderKeyboardDidHide);
  const result = this._updateAnimatedNodeAttachment();
}
