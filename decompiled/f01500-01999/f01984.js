function getBoundingClientRect(arg0, arg1) {
  const includeTransform = arg1.includeTransform;
  const nativeElementReference = closure_1_2.getNativeElementReference(arg0);
  if (nativeElementReference <= null) {
    const _default = closure_1_6.default;
    const boundingClientRect = _default.getBoundingClientRect(nativeElementReference, includeTransform);
    const self3 = this;
    const self4 = this;
    const _default1 = new closure_1_0.default(boundingClientRect[0], boundingClientRect[1], boundingClientRect[2], boundingClientRect[3]);
    return _default1;
  } else {
    const self = this;
    const self2 = this;
    const _default2 = new closure_1_0.default(0, 0, 0, 0);
    return _default2;
  }
}
