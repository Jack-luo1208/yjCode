function getScrollableNode() {
  if (this._listRef) {
    const _listRef = this._listRef;
    return _listRef.getScrollableNode();
  }
}
