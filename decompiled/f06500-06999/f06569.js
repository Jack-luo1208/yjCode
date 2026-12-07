function ToolbarItemBadge(arg0) {
  let Badge;
  let Box;
  let Text;
  let badge;
  let children;
  ({ badge, children } = arg0);
  if (badge) {
    const requireExpoUIResult = closure_1_3.requireExpoUI("Stack.Toolbar on Android requires '@expo/ui'. Install it with `npx expo install @expo/ui` and rebuild your app.");
    ({ Badge, Box, Text } = requireExpoUIResult.expoUI);
    const alpha = requireExpoUIResult.modifiers.alpha;
    const items = [, ];
    items[0] = children;
    const jsxs = closure_1_2().jsxs;
    const style = badge.style;
    let backgroundColor;
    const jsx = closure_1_2().jsx;
    if (style != null) {
      backgroundColor = style.backgroundColor;
    }
    const obj1 = { containerColor: null, contentColor: null, modifiers: null, children: null };
    obj1.containerColor = backgroundColor;
    const style2 = badge.style;
    let color;
    if (style2 != null) {
      color = style2.color;
    }
    obj1.contentColor = color;
    let tmp11;
    if (tmp) {
      const items1 = [];
      items1[0] = alpha(0.38);
      tmp11 = items1;
    }
    obj1.modifiers = tmp11;
    let value;
    if (badge != null) {
      value = badge.value;
    }
    let tmp13 = value != null;
    if (tmp13) {
      tmp13 = badge.value !== "";
    }
    let jsx2Result = null;
    if (tmp13) {
      const style3 = badge.style;
      let fontWeight;
      const jsx2 = closure_1_2().jsx;
      const convertFontWeightToComposeFontWeight = closure_1_4.convertFontWeightToComposeFontWeight;
      if (style3 != null) {
        fontWeight = style3.fontWeight;
      }
      const obj6 = { typography: "labelSmall", fontWeight: null, fontSize: null, fontFamily: null };
      obj6.fontWeight = convertFontWeightToComposeFontWeight(fontWeight);
      const style4 = badge.style;
      let fontSize;
      if (style4 != null) {
        fontSize = style4.fontSize;
      }
      obj6.fontSize = fontSize;
      const style5 = badge.style;
      let fontFamily;
      if (style5 != null) {
        fontFamily = style5.fontFamily;
      }
      const obj7 = { style: null, children: null };
      obj6.fontFamily = fontFamily;
      obj7.style = obj6;
      const _String = String;
      obj7.children = String(badge.value);
      jsx2Result = jsx2(Text, obj7);
    }
    const obj8 = { contentAlignment: "topEnd", children: null };
    obj1.children = jsx2Result;
    items[1] = jsx(Badge, obj1);
    obj8.children = items;
    return jsxs(Box, obj8);
  } else {
    const obj = { children: null };
    obj.children = children;
    return closure_1_2().jsx(closure_1_2().Fragment, obj);
  }
}
