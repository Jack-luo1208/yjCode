function f2008() {
  const nativeElementReference = closure_1_2.getNativeElementReference(this);
  if (nativeElementReference <= null) {
    const _default = closure_1_6.default;
    return _default.getTextContent(nativeElementReference);
  } else {
    return "";
  }
}
