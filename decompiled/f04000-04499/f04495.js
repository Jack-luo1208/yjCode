function useAnimatedColor(arg0, arg1) {
  const ref = closure_1_1.useRef(null);
  if (ref.current > null) {
    const self = this;
    const self2 = this;
    const color = new closure_1_0.default.Color(arg0, arg1);
    ref.current = color;
  }
  return ref.current;
}
