function NativeToolbarSpacer(arg0) {
  if (arg0.width) {
    const requireExpoUIResult = closure_1_3.requireExpoUI("Stack.Toolbar on Android requires '@expo/ui'. Install it with `npx expo install @expo/ui` and rebuild your app.");
    const Box = requireExpoUIResult.expoUI.Box;
    const width = requireExpoUIResult.modifiers.width;
    const obj = { visible: null, children: null };
    obj.visible = !arg0.hidden;
    const jsx = closure_1_2().jsx;
    const AnimatedItemContainer = closure_1_4.AnimatedItemContainer;
    const obj1 = { modifiers: null };
    const jsx2 = closure_1_2().jsx;
    const items = [];
    items[0] = width(arg0.width);
    obj1.modifiers = items;
    obj.children = jsx2(Box, obj1);
    return jsx(AnimatedItemContainer, obj);
  } else {
    return null;
  }
}
