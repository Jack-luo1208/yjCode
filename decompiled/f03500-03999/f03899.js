function getScrollableNode() {
  const self = this;
  if (this._scrollRef) {
    if (self._scrollRef.getScrollableNode) {
      const _scrollRef = self._scrollRef;
      return _scrollRef.getScrollableNode();
    }
  }
  return closure_1_15.findNodeHandle(self._scrollRef);
}
