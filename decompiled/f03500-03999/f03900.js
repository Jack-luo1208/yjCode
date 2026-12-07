function getScrollRef() {
  const self = this;
  if (this._scrollRef) {
    if (self._scrollRef.getScrollRef) {
      const _scrollRef = self._scrollRef;
      return _scrollRef.getScrollRef();
    }
  }
  return self._scrollRef;
}
