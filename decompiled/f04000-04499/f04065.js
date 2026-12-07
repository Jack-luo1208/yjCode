function _updateAnimatedNodeAttachment() {
  const self = this;
  if (this._scrollAnimatedValueAttachment) {
    const _scrollAnimatedValueAttachment = self._scrollAnimatedValueAttachment;
    _scrollAnimatedValueAttachment.detach();
  }
  if (self.props.stickyHeaderIndices) {
    if (self.props.stickyHeaderIndices.length > 0) {
      const obj = { nativeEvent: null };
      const obj1 = { contentOffset: null };
      const obj4 = { y: null };
      const _default = closure_1_3.default;
      obj4.y = self._scrollAnimatedValue;
      obj1.contentOffset = obj4;
      obj.nativeEvent = obj1;
      const items = [];
      items[0] = obj;
      self._scrollAnimatedValueAttachment = _default.attachNativeEvent(self.getNativeScrollRef(), "onScroll", items);
    }
  }
}
