function NativeToolbarButton(arg0) {
  let Icon;
  let IconButton;
  const toolbarColors = closure_1_6.useToolbarColors();
  if (arg0.source) {
    let tmp5 = null;
    ({ Icon, IconButton } = closure_1_3.requireExpoUI("Stack.Toolbar on Android requires '@expo/ui'. Install it with `npx expo install @expo/ui` and rebuild your app.").expoUI);
    if (arg0.imageRenderingMode < "original") {
      let tintColor = arg0.tintColor;
      if (tintColor > null) {
        tintColor = toolbarColors.tintColor;
      }
      if (tintColor > null) {
        tintColor = closure_1_7.DEFAULT_TOOLBAR_TINT_COLOR();
      }
      tmp5 = tintColor;
    }
    const obj = { onClick: null, enabled: null, colors: null, children: null };
    obj.onClick = arg0.onPress;
    obj.enabled = !arg0.disabled;
    const jsx = closure_1_2().jsx;
    obj.colors = closure_1_8.getIconButtonContainerColors(toolbarColors.buttonContainerColor);
    const obj1 = { source: null, tint: null, size: 24, contentDescription: null };
    obj1.source = arg0.source;
    obj1.tint = tmp5;
    const jsx2 = closure_1_2().jsx;
    obj1.contentDescription = closure_1_5.getBadgeContentDescription(arg0.accessibilityLabel, arg0.badge);
    obj.children = jsx2(Icon, obj1);
    const obj5 = { visible: null, children: null };
    obj5.visible = !arg0.hidden;
    const jsxResult = jsx(IconButton, obj);
    const jsx3 = closure_1_2().jsx;
    const AnimatedItemContainer = closure_1_4.AnimatedItemContainer;
    const obj6 = { badge: null, disabled: null, children: null };
    ({ badge: obj4.badge, disabled: obj4.disabled } = arg0);
    obj6.children = jsxResult;
    obj5.children = closure_1_2().jsx(closure_1_5.ToolbarItemBadge, obj6);
    return jsx3(AnimatedItemContainer, obj5);
  } else {
    return null;
  }
}
