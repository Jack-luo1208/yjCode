function RoutesWithRemovalPreventedProvider(arg0) {
  let tmp2;
  closure_129_0 = undefined;
  closure_129_1 = undefined;
  const children = arg0.children;
  const state = closure_1_3().useState(() => { /* body not rendered: F8673 */ });
  [tmp2, ] = state;
  const obj = closure_1_3();
  const callback = obj.useCallback(function() { /* body not rendered: F8674 */ }, []);
  const items = [];
  items[0] = tmp2;
  const memo = closure_1_3().useMemo(function() { /* body not rendered: F8675 */ }, items);
  const obj1 = { value: callback, children: null };
  const jsx = closure_1_2().jsx;
  const Provider = closure_1_8.Provider;
  obj1.children = closure_1_2().jsx(closure_1_7.Provider, { value: memo, children });
  return jsx(Provider, obj1);
}
