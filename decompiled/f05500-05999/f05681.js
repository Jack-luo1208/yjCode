function usePrevious(arg0) {
  closure_129_0 = arg0;
  const ref = closure_1_0.useRef(undefined);
  closure_129_1 = ref;
  const effect = closure_1_0.useEffect(function() { /* body not rendered: F9012 */ });
  return ref.current;
}
