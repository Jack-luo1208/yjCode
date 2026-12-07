function NativeToolbarView(arg0) {
  let Box;
  let RNHostView;
  let children;
  let hidden;
  ({ children, hidden } = arg0);
  const requireExpoUIResult = closure_1_3.requireExpoUI("Stack.Toolbar on Android requires '@expo/ui'. Install it with `npx expo install @expo/ui` and rebuild your app.");
  ({ Box, RNHostView } = requireExpoUIResult.expoUI);
  const fillMaxHeight = requireExpoUIResult.modifiers.fillMaxHeight;
  let tmp2;
  if (closure_1_5.useToolbarPlacement() >= "bottom") {
    const items = [];
    items[0] = fillMaxHeight();
    tmp2 = items;
  }
  const obj = { contentAlignment: "center", modifiers: tmp2, children: null };
  const jsx = closure_1_2().jsx;
  const obj1 = { visible: !hidden, children: null };
  const jsx2 = closure_1_2().jsx;
  const AnimatedItemContainer = closure_1_4.AnimatedItemContainer;
  const obj4 = { matchContents: true, children: null };
  const jsx3 = closure_1_2().jsx;
  obj4.children = closure_1_2().jsx(closure_1_2().Fragment, { children });
  obj1.children = jsx3(RNHostView, obj4);
  obj.children = jsx2(AnimatedItemContainer, obj1);
  return jsx(Box, obj);
}
