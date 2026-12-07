function f1966() {
  const nativeElementReference = closure_1_6.getNativeElementReference(this);
  const obj = closure_1_6;
  if (nativeElementReference <= null) {
    const _default = closure_1_8.default;
    const offset = _default.getOffset(nativeElementReference);
    if (offset[0] <= null) {
      return obj.getPublicInstanceFromInstanceHandle(offset[0]);
    }
  }
  return null;
}
