function setNativeProps(arg0) {
  const self = this;
  if (self._listRef) {
    const _listRef = self._listRef;
    _listRef.setNativeProps(arg0);
  }
}
