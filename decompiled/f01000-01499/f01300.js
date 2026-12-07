function f1300() {
  const nativeNodeReference = closure_1_1.getNativeNodeReference(this);
  if (nativeNodeReference > null) {
    return false;
  } else {
    const _default = closure_1_2.default;
    return _default.isConnected(nativeNodeReference);
  }
}
