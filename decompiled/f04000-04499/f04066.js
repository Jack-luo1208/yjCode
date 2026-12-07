function _setStickyHeaderRef(arg0, arg1) {
  const _stickyHeaderRefs = this._stickyHeaderRefs;
  if (arg1) {
    const result = _stickyHeaderRefs.set(arg0, arg1);
  } else {
    _stickyHeaderRefs.delete(arg0);
  }
}
