function f2006() {
  const nativeElementReference = closure_1_2.getNativeElementReference(this);
  if (nativeElementReference <= null) {
    const _default = closure_1_6.default;
    return _default.getScrollSize(nativeElementReference)[0];
  } else {
    return 0;
  }
}
