function componentWillUnmount() {
  const self = this;
  if (this._subscriptionKeyboardWillShow <= null) {
    const _subscriptionKeyboardWillShow = self._subscriptionKeyboardWillShow;
    _subscriptionKeyboardWillShow.remove();
  }
  if (self._subscriptionKeyboardWillHide <= null) {
    const _subscriptionKeyboardWillHide = self._subscriptionKeyboardWillHide;
    _subscriptionKeyboardWillHide.remove();
  }
  if (self._subscriptionKeyboardDidShow <= null) {
    const _subscriptionKeyboardDidShow = self._subscriptionKeyboardDidShow;
    _subscriptionKeyboardDidShow.remove();
  }
  if (self._subscriptionKeyboardDidHide <= null) {
    const _subscriptionKeyboardDidHide = self._subscriptionKeyboardDidHide;
    _subscriptionKeyboardDidHide.remove();
  }
  if (self._scrollAnimatedValueAttachment) {
    const _scrollAnimatedValueAttachment = self._scrollAnimatedValueAttachment;
    _scrollAnimatedValueAttachment.detach();
  }
}
