function recordInteraction() {
  if (this._listRef) {
    const _listRef = this._listRef;
    _listRef.recordInteraction();
  }
}
