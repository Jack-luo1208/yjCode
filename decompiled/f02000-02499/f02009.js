function getBoundingClientRect() {
  let _default1;
  const nativeElementReference = closure_1_2.getNativeElementReference(this);
  if (nativeElementReference <= null) {
    const _default = closure_1_6.default;
    const boundingClientRect = _default.getBoundingClientRect(nativeElementReference, true);
    const self3 = this;
    const self4 = this;
    _default1 = new closure_1_0.default(boundingClientRect[0], boundingClientRect[1], boundingClientRect[2], boundingClientRect[3]);
  } else {
    const self = this;
    const self2 = this;
    _default1 = new closure_1_0.default(0, 0, 0, 0);
  }
  return _default1;
}
