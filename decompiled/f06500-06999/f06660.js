function HeaderToolbarHostBase(arg0) {
  let Host;
  let Row;
  let children;
  let placement;
  const colors = arg0.colors;
  closure_129_0 = colors;
  const headerProps = arg0.headerProps;
  closure_129_1 = headerProps;
  ({ children, placement } = arg0);
  ({ Host, Row } = closure_1_5.requireExpoUI("Stack.Toolbar on Android requires '@expo/ui'. Install it with `npx expo install @expo/ui` and rebuild your app.").expoUI);
  let backgroundColor;
  const useMemo = closure_1_3().useMemo;
  if (colors != null) {
    backgroundColor = colors.backgroundColor;
  }
  const items = [, , , , ];
  items[0] = backgroundColor;
  let buttonContainerColor;
  if (colors != null) {
    buttonContainerColor = colors.buttonContainerColor;
  }
  items[1] = buttonContainerColor;
  let tintColor;
  if (colors != null) {
    tintColor = colors.tintColor;
  }
  items[2] = tintColor;
  let tintColor1;
  if (headerProps != null) {
    tintColor1 = headerProps.tintColor;
  }
  items[3] = tintColor1;
  let backgroundColor1;
  if (headerProps != null) {
    backgroundColor1 = headerProps.backgroundColor;
  }
  items[4] = backgroundColor1;
  const memo = useMemo(() => { /* body not rendered: F9467 */ }, items);
  const obj = { value: placement, children: null };
  const jsx = closure_1_2().jsx;
  const Provider = closure_1_6.ToolbarPlacementContext.Provider;
  const obj1 = { value: memo, children: null };
  const jsx2 = closure_1_2().jsx;
  const Provider2 = closure_1_6.ToolbarColorContext.Provider;
  const obj5 = { value: true, children: null };
  const jsx3 = closure_1_2().jsx;
  const NativeMenuContext = closure_1_4.NativeMenuContext;
  const obj6 = { matchContents: true, children: null };
  const jsx4 = closure_1_2().jsx;
  obj6.children = closure_1_2().jsx(Row, { verticalAlignment: "center", children });
  obj5.children = jsx4(Host, obj6);
  obj1.children = jsx3(NativeMenuContext, obj5);
  obj.children = jsx2(Provider2, obj1);
  return jsx(Provider, obj);
}
