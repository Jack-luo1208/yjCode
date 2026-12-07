function RouterToolbarHost(arg0) {
  let Box;
  let HorizontalFloatingToolbar;
  let Host;
  let expoUI;
  let modifiers;
  let obj10;
  closure_129_0 = arg0;
  ({ expoUI, modifiers } = closure_1_6.requireExpoUI("Stack.Toolbar on Android requires '@expo/ui'. Install it with `npx expo install @expo/ui` and rebuild your app."));
  ({ fillMaxWidth: closure_129_1, padding: closure_129_2, imePadding: closure_129_3 } = modifiers);
  ({ Host, HorizontalFloatingToolbar, Box } = expoUI);
  const height = modifiers.height;
  const requireExpoUIResult = closure_1_6.requireExpoUI("Stack.Toolbar on Android requires '@expo/ui'. Install it with `npx expo install @expo/ui` and rebuild your app.");
  const safeAreaInsets = closure_1_5().useSafeAreaInsets();
  closure_129_4 = safeAreaInsets;
  const items = [, ];
  items[0] = safeAreaInsets.bottom;
  items[1] = arg0.withImePadding;
  const memo = closure_1_3().useMemo(() => { /* body not rendered: F9436 */ }, items);
  const jsx = closure_1_2().jsx;
  const obj = { testID: "RouterToolbarWrapper", style: closure_1_8.container, pointerEvents: "box-none", children: null };
  const View = closure_1_4().View;
  const obj1 = { matchContents: { vertical: true }, style: closure_1_8.host, children: null };
  const jsx2 = closure_1_2().jsx;
  const obj8 = { modifiers: memo, contentAlignment: "center", children: null };
  const jsx3 = closure_1_2().jsx;
  const jsx4 = closure_1_2().jsx;
  if (arg0.backgroundColor) {
    const obj9 = { toolbarContainerColor: null };
    obj9.toolbarContainerColor = arg0.backgroundColor;
    obj10 = obj9;
  } else {
    obj10 = {};
  }
  const obj11 = { colors: null, modifiers: null, children: null };
  const obj12 = {};
  HermesBuiltin.arraySpread(obj12, obj10);
  obj11.colors = obj12;
  const items1 = [];
  items1[0] = height(64);
  obj11.modifiers = items1;
  obj11.children = arg0.children;
  obj8.children = jsx4(HorizontalFloatingToolbar, obj11);
  obj1.children = jsx3(Box, obj8);
  obj.children = jsx2(Host, obj1);
  return jsx(View, obj);
}
