function useCompositionRegistry() {
  let tmp2;
  const reducer = closure_1_2().useReducer(closure_1_6, {});
  [tmp2, ] = reducer;
  const callback = closure_1_2().useCallback(function() { /* body not rendered: F9192 */ }, []);
  closure_129_1 = callback;
  const callback1 = closure_1_2().useCallback(function() { /* body not rendered: F9193 */ }, []);
  closure_129_2 = callback1;
  const items = [, ];
  items[0] = callback;
  items[1] = callback1;
  const obj = { registry: tmp2, contextValue: closure_1_2().useMemo(function() { /* body not rendered: F9194 */ }, items) };
  return obj;
}
