function getScrollResponder() {
  const self = this;
  if (this._scrollRef) {
    if (self._scrollRef.getScrollResponder) {
      const _scrollRef = self._scrollRef;
      return _scrollRef.getScrollResponder();
    }
  }
}
