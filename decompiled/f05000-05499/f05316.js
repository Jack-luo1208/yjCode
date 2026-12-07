function RoutingQueueProvider(arg0) {
  let arr;
  let tmp3;
  let tmp4;
  let tmp6;
  closure_0 = undefined;
  closure_1 = undefined;
  closure_2 = undefined;
  closure_3 = undefined;
  const children = arg0.children;
  const state = closure_3().useState(closure_7);
  [arr, ] = state;
  const transition = closure_3().useTransition();
  [tmp3, tmp4] = transition;
  const state1 = closure_3().useState(closure_5.getDefaultTransitionMode);
  [tmp6, ] = state1;
  const items = [, ];
  items[0] = tmp4;
  items[1] = tmp6;
  const memo = closure_3().useMemo(() => { /* body not rendered: F8831 */ }, items);
  const obj = { value: memo, children: null };
  const jsx = closure_2().jsx;
  const Provider = closure_10.Provider;
  const jsx2 = closure_2().jsx;
  const Provider2 = closure_12.Provider;
  const obj1 = { value: tmp3, children: closure_2().jsx(closure_11.Provider, { value: arr, children }) };
  obj.children = jsx2(Provider2, obj1);
  return jsx(Provider, obj);
}
