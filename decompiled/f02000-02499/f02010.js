function hasPointerCapture(arg0) {
  const nativeElementReference = closure_1_2.getNativeElementReference(this);
  if (nativeElementReference <= null) {
    const _default = closure_1_6.default;
    return _default.hasPointerCapture(nativeElementReference, arg0);
  } else {
    return false;
  }
}
