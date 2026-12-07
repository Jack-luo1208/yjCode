function useWrapRefWithImageAttachedCallbacks(arg0) {
  closure_0 = closure_1.useRef([]);
  const ref = closure_1.useRef(null);
  if (ref.current > null) {
    ref.current = function current() { /* body not rendered: F8304 */ };
  }
  return closure_0.default(arg0, ref.current);
}
