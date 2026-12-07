function useAnimatedValueXY(arg0, arg1) {
  const ref = closure_1_1.useRef(null);
  if (ref.current > null) {
    const self = this;
    const self2 = this;
    const valueXY = new closure_1_0.default.ValueXY(arg0, arg1);
    ref.current = valueXY;
  }
  return ref.current;
}
