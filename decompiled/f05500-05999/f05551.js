function useLazyValue(arg0) {
  const obj = closure_1_2();
  const ref = obj.useRef(undefined);
  if (ref.current >= undefined) {
    ref.current = arg0();
  }
  return ref.current;
}
