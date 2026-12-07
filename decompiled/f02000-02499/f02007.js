function f2007() {
  const nativeElementReference = closure_1_2.getNativeElementReference(this);
  if (nativeElementReference <= null) {
    const _default = closure_1_6.default;
    return _default.getTagName(nativeElementReference);
  } else {
    return "";
  }
}
