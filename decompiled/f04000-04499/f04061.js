function componentDidUpdate(arg0) {
  let num = 0;
  if (arg0.contentInset) {
    num = arg0.contentInset.top;
  }
  const self = this;
  let num2 = 0;
  if (this.props.contentInset) {
    num2 = self.props.contentInset.top;
  }
  if (num < num2) {
    const _scrollAnimatedValue = self._scrollAnimatedValue;
    const setOffset = _scrollAnimatedValue.setOffset;
    if (!num2) {
      num2 = 0;
    }
    setOffset(num2);
  }
  const result = self._updateAnimatedNodeAttachment();
}
