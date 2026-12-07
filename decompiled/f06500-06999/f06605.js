function StackToolbarBottom(arg0) {
  let children;
  let disableImePadding;
  const tintColor = arg0.tintColor;
  closure_129_0 = tintColor;
  const backgroundColor = arg0.backgroundColor;
  closure_129_1 = backgroundColor;
  ({ children, disableImePadding } = arg0);
  const items = [, ];
  items[0] = tintColor;
  items[1] = backgroundColor;
  const memo = closure_1_3().useMemo(() => { /* body not rendered: F9429 */ }, items);
  const obj = { value: "bottom", children: null };
  const jsx = closure_1_2().jsx;
  const Provider = closure_1_7.ToolbarPlacementContext.Provider;
  const obj1 = { value: memo, children: null };
  const jsx2 = closure_1_2().jsx;
  const Provider2 = closure_1_7.ToolbarColorContext.Provider;
  const obj5 = { value: true, children: null };
  const jsx3 = closure_1_2().jsx;
  const NativeMenuContext = closure_1_5.NativeMenuContext;
  const obj6 = { withImePadding: !disableImePadding, backgroundColor, children };
  obj5.children = closure_1_2().jsx(closure_1_6.RouterToolbarHost, obj6);
  obj1.children = jsx3(NativeMenuContext, obj5);
  obj.children = jsx2(Provider2, obj1);
  return jsx(Provider, obj);
}
