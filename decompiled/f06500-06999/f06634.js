function NativeToolbarMenu(arg0) {
  let Box;
  let DropdownMenuItem;
  let DropdownMenuPopup;
  let Icon;
  let IconButton;
  let Text;
  let tmp3;
  let tmp4;
  closure_129_0 = arg0;
  const requireExpoUIResult = closure_1_4.requireExpoUI(closure_1_16);
  const expoUI = requireExpoUIResult.expoUI;
  ({ Box, DropdownMenuItem, DropdownMenuPopup, Icon } = expoUI);
  const modifiers = requireExpoUIResult.modifiers;
  const verticalScroll = modifiers.verticalScroll;
  ({ IconButton, Text } = expoUI);
  const background = modifiers.background;
  const state = closure_1_3().useState(false);
  [tmp3, tmp4] = state;
  const useResult = closure_1_3().use(closure_1_19);
  closure_129_2 = useResult;
  let useResult1 = closure_1_3().use(closure_1_20);
  const toolbarColors = closure_1_10.useToolbarColors();
  let tintColor = arg0.tintColor;
  const tmp5 = closure_1_19;
  if (tintColor > null) {
    tintColor = toolbarColors.tintColor;
  }
  if (tintColor > null) {
    tintColor = closure_1_11.DEFAULT_TOOLBAR_TINT_COLOR();
  }
  let tmp9 = null;
  if (arg0.imageRenderingMode < "original") {
    tmp9 = tintColor;
  }
  let backgroundColor = toolbarColors.backgroundColor;
  if (backgroundColor > null) {
    backgroundColor = closure_1_11.DEFAULT_TOOLBAR_BACKGROUND_COLOR();
  }
  const items = [, ];
  items[0] = useResult;
  items[1] = tmp4;
  const callback = closure_1_3().useCallback(() => { /* body not rendered: F9453 */ }, items);
  const warnOnce = closure_1_7.useWarnOnce("Stack.Toolbar.Menu `cornerRadius` is deprecated and has no effect on Android. The Material 3 Expressive menu sets the corner shape of each group. Remove the `cornerRadius` prop.", arg0.cornerRadius !== undefined);
  const obj1 = { value: callback, children: null };
  const jsx = closure_1_2().jsx;
  const obj20 = { containerColor: backgroundColor, children: arg0.children };
  obj1.children = closure_1_2().jsx(closure_1_24, obj20);
  const jsxResult = jsx(tmp5, obj1);
  if (useResult < null) {
    const jsxs2 = closure_1_2().jsxs;
    const obj21 = { onClick: null, enabled: null, shape: null, elementColors: null, children: null };
    obj21.onClick = function onClick() { /* body not rendered: F9454 */ };
    obj21.enabled = !arg0.disabled;
    const jsxs3 = closure_1_2().jsxs;
    if (useResult1 > null) {
      useResult1 = { index: 0, count: 1 };
    }
    obj21.shape = useResult1;
    const obj22 = { textColor: null, leadingIconColor: null, trailingIconColor: null };
    obj22.textColor = tintColor;
    obj22.leadingIconColor = tintColor;
    obj22.trailingIconColor = tintColor;
    obj21.elementColors = obj22;
    let source = arg0.source;
    if (source) {
      const obj23 = { children: null };
      const jsx6 = closure_1_2().jsx;
      const LeadingIcon = DropdownMenuItem.LeadingIcon;
      const obj24 = { source: null, tint: null, size: null };
      obj24.source = arg0.source;
      obj24.tint = tmp9;
      obj24.size = closure_1_18;
      obj23.children = closure_1_2().jsx(Icon, obj24);
      source = jsx6(LeadingIcon, obj23);
    }
    const obj25 = { children: null };
    const items1 = [, , ];
    items1[0] = source;
    const obj26 = { children: null };
    const jsx7 = closure_1_2().jsx;
    const Text2 = DropdownMenuItem.Text;
    const obj27 = { children: null };
    obj27.children = arg0.label;
    obj26.children = closure_1_2().jsx(Text, obj27);
    items1[1] = jsx7(Text2, obj26);
    const obj28 = { children: null };
    const jsx8 = closure_1_2().jsx;
    const TrailingIcon = DropdownMenuItem.TrailingIcon;
    const obj29 = { source: null, tint: null, size: null };
    obj29.source = closure_1_14;
    obj29.tint = tintColor;
    obj29.size = closure_1_18;
    obj28.children = closure_1_2().jsx(Icon, obj29);
    items1[2] = jsx8(TrailingIcon, obj28);
    obj21.children = items1;
    const items2 = [, ];
    items2[0] = jsxs3(DropdownMenuItem, obj21);
    const obj30 = { expanded: null, onDismissRequest: null, anchorPosition: "end", modifiers: null, children: null };
    obj30.expanded = tmp3;
    obj30.onDismissRequest = function onDismissRequest() { /* body not rendered: F9455 */ };
    const jsx9 = closure_1_2().jsx;
    const items3 = [];
    items3[0] = verticalScroll();
    obj30.modifiers = items3;
    obj30.children = jsxResult;
    items2[1] = jsx9(DropdownMenuPopup, obj30);
    obj25.children = items2;
    return jsxs2(Box, obj25);
  } else if (arg0.source) {
    let items4;
    const obj31 = { onClick: null, enabled: null, colors: null, modifiers: null, children: null };
    obj31.onClick = function onClick() { /* body not rendered: F9456 */ };
    obj31.enabled = !arg0.disabled;
    const jsx2 = closure_1_2().jsx;
    obj31.colors = closure_1_12.getIconButtonContainerColors(toolbarColors.buttonContainerColor);
    if (toolbarColors.buttonContainerColor) {
      items4 = [];
    } else {
      items4 = [];
      items4[0] = background(backgroundColor);
    }
    obj31.modifiers = items4;
    const obj32 = { source: null, tint: null, size: 24, contentDescription: null };
    obj32.source = arg0.source;
    obj32.tint = tmp9;
    const jsx3 = closure_1_2().jsx;
    obj32.contentDescription = closure_1_9.getBadgeContentDescription(arg0.accessibilityLabel, arg0.badge);
    obj31.children = jsx3(Icon, obj32);
    const obj33 = { visible: null, children: null };
    obj33.visible = !arg0.hidden;
    const jsx2Result = jsx2(IconButton, obj31);
    const jsx4 = closure_1_2().jsx;
    const AnimatedItemContainer = closure_1_6.AnimatedItemContainer;
    const obj34 = { children: null };
    const jsxs = closure_1_2().jsxs;
    const obj35 = { badge: null, disabled: null, children: null };
    ({ badge: obj8.badge, disabled: obj8.disabled } = arg0);
    obj35.children = jsx2Result;
    const items5 = [, ];
    items5[0] = closure_1_2().jsx(closure_1_9.ToolbarItemBadge, obj35);
    const obj36 = { expanded: null, onDismissRequest: null, modifiers: null, children: null };
    obj36.expanded = tmp3;
    obj36.onDismissRequest = function onDismissRequest() { /* body not rendered: F9457 */ };
    const jsx5 = closure_1_2().jsx;
    const items6 = [];
    items6[0] = verticalScroll();
    obj36.modifiers = items6;
    obj36.children = jsxResult;
    items5[1] = jsx5(DropdownMenuPopup, obj36);
    obj34.children = items5;
    obj33.children = jsxs(Box, obj34);
    return jsx4(AnimatedItemContainer, obj33);
  } else {
    return null;
  }
}
