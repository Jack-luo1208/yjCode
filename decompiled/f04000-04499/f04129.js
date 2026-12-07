function getScrollResponder() {
  let _wrapperListRef = this._wrapperListRef;
  if (_wrapperListRef) {
    const _wrapperListRef2 = this._wrapperListRef;
    _wrapperListRef = _wrapperListRef2.getListRef();
  }
  return _wrapperListRef ? _wrapperListRef.getScrollResponder() : undefined;
}
