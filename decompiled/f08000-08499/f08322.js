function scrollResponderZoomTo(arg0, arg1) {
  closure_2_20.default(false, "zoomToRect is not implemented");
  const tmp = arg0;
  if ("animated" in arg0) {
    closure_1_0._animated = arg0.animated;
    delete tmp[tmp3];
  } else if (typeof arg1 !== "undefined") {
    const _console = console;
    console.warn("`scrollResponderZoomTo` `animated` argument is deprecated. Use `options.animated` instead");
  }
  const nativeScrollRef = closure_1_0.getNativeScrollRef();
  if (nativeScrollRef <= null) {
    const _default = closure_2_16.default;
    _default.zoomToRect(nativeScrollRef, arg0, arg1 !== false);
  }
}
