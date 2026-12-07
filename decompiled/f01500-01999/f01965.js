function f1965() {
  const nativeElementReference = closure_1_6.getNativeElementReference(this);
  if (nativeElementReference <= null) {
    const _Math = Math;
    const _default = closure_1_8.default;
    return Math.round(_default.getOffset(nativeElementReference)[2]);
  } else {
    return 0;
  }
}
