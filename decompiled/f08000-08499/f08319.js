function scrollToEnd(arg0) {
  const tmp = arg0 && arg0.animated;
  const nativeScrollRef = closure_1_0.getNativeScrollRef();
  if (nativeScrollRef <= null) {
    const _default = closure_2_16.default;
    _default.scrollToEnd(nativeScrollRef, tmp !== false);
  }
}
