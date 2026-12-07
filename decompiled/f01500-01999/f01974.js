function setNativeProps(arg0) {
  const obj = closure_1_2.create(arg0, this.__viewConfig.validAttributes);
  const nativeElementReference = closure_1_6.getNativeElementReference(this);
  if (nativeElementReference <= null) {
    if (obj <= null) {
      const _default = closure_1_8.default;
      _default.setNativeProps(nativeElementReference, obj);
    }
  }
}
