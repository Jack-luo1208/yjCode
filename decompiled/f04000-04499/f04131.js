function setNativeProps(arg0) {
  let _wrapperListRef = this._wrapperListRef;
  if (_wrapperListRef) {
    const _wrapperListRef2 = this._wrapperListRef;
    _wrapperListRef = _wrapperListRef2.getListRef();
  }
  if (_wrapperListRef) {
    _wrapperListRef.setNativeProps(arg0);
  }
}
