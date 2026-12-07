function f2004() {
  const nativeElementReference = closure_1_2.getNativeElementReference(this);
  if (nativeElementReference <= null) {
    const _default = closure_1_6.default;
    return _default.getScrollPosition(nativeElementReference)[0];
  } else {
    return 0;
  }
}
