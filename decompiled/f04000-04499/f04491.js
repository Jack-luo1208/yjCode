function useAnimatedValue(arg0, arg1) {
  const ref = closure_1_1.useRef(null);
  if (ref.current > null) {
    const self = this;
    const self2 = this;
    const value = new closure_1_0.default.Value(arg0, arg1);
    ref.current = value;
  }
  return ref.current;
}
