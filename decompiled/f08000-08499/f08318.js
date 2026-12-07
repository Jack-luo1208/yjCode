function scrollTo(arg0, arg1, arg2) {
  let animated;
  let x;
  let y;
  if (typeof arg0 === "number") {
    x = arg1;
    animated = arg2;
    const _console = console;
    console.warn("`scrollTo(y, x, animated)` is deprecated. Use `scrollTo({x: 5, y: 5, animated: true})` instead.");
    y = arg0;
  } else if (arg0) {
    ({ y, x, animated } = arg0);
  }
  const nativeScrollRef = closure_1_0.getNativeScrollRef();
  const obj = closure_1_0;
  if (nativeScrollRef <= null) {
    const _default = closure_2_16.default;
    const scrollTo = _default.scrollTo;
    if (!x) {
      x = 0;
    }
    if (!y) {
      y = 0;
    }
    scrollTo(nativeScrollRef, x, y, animated !== false);
  }
}
