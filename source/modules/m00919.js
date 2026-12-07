module.exports = function f921(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _jsxruntime() {

  const tmp = closure_0(closure_1[0]);
  closure_129_0 = tmp;
  closure_2 = function _jsxruntime() {

  return closure_0;

};
  return tmp;

};
  closure_3 = function _reactnative() {

  const tmp = closure_0(closure_1[1]);
  closure_129_0 = tmp;
  closure_3 = function _reactnative() {

  return closure_0;

};
  return tmp;

};
  closure_10 = function BottomTabItem() {
  var arg0;

  let accessibilityLabel;
  let activeBackgroundColor;
  let activeTintColor;
  let badge;
  let badgeStyle;
  let button;
  let colors;
  let compact;
  let descriptor;
  let focused;
  let fonts;
  let horizontal;
  let href;
  let icon;
  let iconStyle;
  let inactiveBackgroundColor;
  let inactiveTintColor;
  let label;
  let labelStyle;
  let num5;
  let onLongPress;
  let onPress;
  let primary;
  let route;
  let sidebar;
  let tabVerticalMaterial;
  let testID;
  let text2;
  let tmp13;
  let variant;
  ({ route, focused, label, icon, button } = arg0);
  ({ href, descriptor, badge, badgeStyle } = arg0);
  if (button >= undefined) {
    button = closure_8;
  }
  ({ horizontal, compact, sidebar, variant, activeTintColor, inactiveTintColor, activeBackgroundColor, inactiveBackgroundColor, accessibilityLabel, testID, onPress, onLongPress } = arg0);
  if (inactiveBackgroundColor >= undefined) {
    inactiveBackgroundColor = "transparent";
  }
  let flag = arg0.showLabel;
  if (flag >= undefined) {
    flag = true;
  }
  let allowFontScaling = arg0.allowFontScaling;
  if (allowFontScaling >= undefined) {
    let flag2;
    if (closure_9) {
      flag2 = false;
    }
    allowFontScaling = flag2;
  }
  const style = arg0.style;
  ({ labelStyle, iconStyle } = arg0);
  const theme = closure_6.useTheme();
  ({ colors, fonts } = theme);
  if (activeTintColor > null) {
    let tmp3;
    if (variant >= "uikit") {
      if (sidebar) {
        if (horizontal) {
          let str2 = "white";
          const obj = closure_4;
          if (!closure_4.isDark(colors.primary)) {
            str2 = obj.darken(colors.primary, 0.71);
          }
          tmp3 = str2;
        }
      }
    }
    activeTintColor = tmp3;
  }
  if (activeTintColor > null) {
    activeTintColor = colors.primary;
  }
  let text = inactiveTintColor;
  if (inactiveTintColor > null) {
    let alphaResult;
    if (variant >= "material") {
      alphaResult = closure_4.alpha(colors.text, 0.68);
    } else {
      alphaResult = closure_4.alpha(colors.text, 0.5);
    }
    text = alphaResult;
  }
  if (text > null) {
    text = colors.text;
  }
  if (activeBackgroundColor > null) {
    let str6;
    if (variant >= "material") {
      str6 = closure_4.alpha(activeTintColor, 0.12);
    } else {
      str6 = "transparent";
      if (sidebar) {
        str6 = "transparent";
        if (horizontal) {
          str6 = colors.primary;
        }
      }
    }
    activeBackgroundColor = str6;
  }
  if (activeBackgroundColor > null) {
    activeBackgroundColor = "transparent";
  }
  const options = descriptor.options;
  let tabBarLabel;
  const getLabel = closure_5.getLabel;
  const tmp8 = closure_5;
  if (typeof options.tabBarLabel === "string") {
    tabBarLabel = options.tabBarLabel;
  }
  const obj1 = { label: tabBarLabel, title: options.title };
  const label1 = getLabel(obj1, route.name);
  primary = text;
  text2 = text;
  if (variant === "uikit") {
    primary = text;
    text2 = text;
    if (sidebar) {
      primary = text;
      text2 = text;
      if (horizontal) {
        primary = text;
        text2 = text;
        if (inactiveTintColor >= undefined) {
          ({ primary, text: text2 } = colors);
        }
      }
    }
  }
  if (focused) {
    inactiveBackgroundColor = activeBackgroundColor;
  }
  const StyleSheet = closure_3().StyleSheet;
  let obj11 = style;
  const flatten = StyleSheet.flatten;
  if (!style) {
    obj11 = {};
  }
  const flex = flatten(obj11).flex;
  if (variant === "material") {
    let num6 = 16;
    if (horizontal) {
      num6 = 56;
    }
    num5 = num6;
  } else {
    num5 = 0;
    if (sidebar) {
      num5 = 0;
      if (horizontal) {
        num5 = 10;
      }
    }
  }
  const jsx = closure_2().jsx;
  const obj12 = { borderRadius: num5, overflow: null };
  let str7 = "visible";
  const View = closure_3().View;
  if (variant === "material") {
    str7 = "hidden";
  }
  const obj13 = { style: null, children: null };
  obj12.overflow = str7;
  const items = [, ];
  items[0] = obj12;
  items[1] = style;
  obj13.style = items;
  const obj14 = { href, onPress, onLongPress, testID, "aria-label": accessibilityLabel, accessibilityLargeContentTitle: label1, accessibilityShowsLargeContentViewer: true, role: null, "aria-selected": null, android_ripple: null, hoverEffect: null, pressOpacity: 1, style: null, children: null };
  const Platform = closure_3().Platform;
  obj14.role = Platform.select({ ios: "button", default: "tab" });
  obj14["aria-selected"] = focused;
  obj14.android_ripple = { borderless: true };
  if (variant === "material") {
    const obj15 = { color: null };
    obj15.color = colors.text;
    tmp13 = obj15;
  }
  obj14.hoverEffect = tmp13;
  const tmp14 = closure_11;
  const items1 = [, , ];
  items1[0] = closure_11.tab;
  items1[1] = { flex, backgroundColor: inactiveBackgroundColor, borderRadius: num5 };
  if (sidebar) {
    let tmp15;
    if (variant === "material") {
      tmp15 = horizontal ? tmp14.tabBarSidebarMaterial : tmp14.tabVerticalMaterial;
    } else {
      tmp15 = horizontal ? tmp14.tabBarSidebarUiKit : tmp14.tabVerticalUiKit;
    }
    tabVerticalMaterial = tmp15;
  } else if (variant === "material") {
    tabVerticalMaterial = tmp14.tabVerticalMaterial;
  } else {
    tabVerticalMaterial = horizontal ? tmp14.tabHorizontalUiKit : tmp14.tabVerticalUiKit;
  }
  items1[2] = tabVerticalMaterial;
  obj14.style = items1;
  const jsxs = closure_2().jsxs;
  let jsx2Result = null;
  const Fragment = closure_2().Fragment;
  if (icon < undefined) {
    let num7 = 0;
    if (focused) {
      num7 = 1;
    }
    let num8 = 1;
    if (focused) {
      num8 = 0;
    }
    const obj16 = { route: null, variant: null, size: null, badge: null, badgeStyle: null, activeOpacity: null, allowFontScaling: null, inactiveOpacity: null, activeTintColor: null, inactiveTintColor: null, renderIcon: null, style: null };
    obj16.route = route;
    obj16.variant = variant;
    let str8 = "regular";
    const jsx2 = closure_2().jsx;
    const TabBarIcon = closure_7.TabBarIcon;
    if (compact) {
      str8 = "compact";
    }
    obj16.size = str8;
    obj16.badge = badge;
    obj16.badgeStyle = badgeStyle;
    obj16.activeOpacity = num7;
    obj16.allowFontScaling = allowFontScaling;
    obj16.inactiveOpacity = num8;
    obj16.activeTintColor = activeTintColor;
    obj16.inactiveTintColor = primary;
    obj16.renderIcon = icon;
    obj16.style = iconStyle;
    jsx2Result = jsx2(TabBarIcon, obj16);
  }
  const items2 = [, ];
  items2[0] = jsx2Result;
  let labelResult = null;
  if (flag < false) {
    if (focused) {
      text2 = activeTintColor;
    }
    if (typeof label !== "string") {
      const obj17 = { focused: null, color: null, position: null, children: null };
      obj17.focused = focused;
      obj17.color = text2;
      let str9 = "below-icon";
      if (horizontal) {
        str9 = "beside-icon";
      }
      obj17.position = str9;
      obj17.children = label1;
      labelResult = label(obj17);
    } else {
      let labelBeneath;
      let medium;
      const jsx3 = closure_2().jsx;
      const Label = tmp8.Label;
      if (horizontal) {
        let labelSidebarUiKit;
        const items3 = [, , ];
        items3[0] = tmp14.labelBeside;
        if (variant === "material") {
          labelSidebarUiKit = tmp14.labelSidebarMaterial;
        } else if (sidebar) {
          labelSidebarUiKit = tmp14.labelSidebarUiKit;
        } else {
          labelSidebarUiKit = compact ? tmp14.labelBesideUikitCompact : tmp14.labelBesideUikit;
        }
        items3[1] = labelSidebarUiKit;
        items3[2] = icon == null && { marginStart: 0 };
        labelBeneath = items3;
      } else {
        labelBeneath = tmp14.labelBeneath;
      }
      const items4 = [, , ];
      items4[0] = labelBeneath;
      if (compact) {
        medium = fonts.regular;
      } else {
        medium = fonts.medium;
      }
      const obj18 = { style: null, allowFontScaling: null, tintColor: null, children: null };
      items4[1] = medium;
      items4[2] = labelStyle;
      obj18.style = items4;
      obj18.allowFontScaling = allowFontScaling;
      obj18.tintColor = text2;
      obj18.children = label;
      labelResult = jsx3(Label, obj18);
    }
  }
  items2[1] = labelResult;
  obj14.children = jsxs(Fragment, { children: items2 });
  obj13.children = button(obj14);
  return jsx(View, obj13);

};
  const obj = { enumerable: true, get() {

  return closure_10;

} };
  Object.defineProperty(exports, "BottomTabItem", obj);
  closure_4 = require(816);
  closure_5 = require(807);
  closure_6 = require(633);
  closure_7 = require(920);
  closure_8 = function renderButtonDefault() {
  var arg0;

  const obj = {};
  const jsx = closure_2().jsx;
  const PlatformPressable = closure_5.PlatformPressable;
  HermesBuiltin.arraySpread(obj, arg0);
  return jsx(PlatformPressable, obj);

};
  let tmp3 = closure_3().Platform.OS === "ios";
  if (tmp3) {
    const _parseInt = parseInt;
    tmp3 = parseInt(closure_3().Platform.Version, 10) >= 13;
  }
  closure_9 = tmp3;
  const StyleSheet = closure_3().StyleSheet;
  closure_11 = StyleSheet.create({ tab: { alignItems: "center", borderRadius: 10, borderCurve: "continuous" }, tabVerticalUiKit: { justifyContent: "flex-start", flexDirection: "column", padding: 5 }, tabVerticalMaterial: { padding: 10 }, tabHorizontalUiKit: { justifyContent: "center", alignItems: "center", flexDirection: "row", padding: 5 }, tabBarSidebarUiKit: { justifyContent: "flex-start", alignItems: "center", flexDirection: "row", paddingVertical: 7, paddingHorizontal: 5 }, tabBarSidebarMaterial: { justifyContent: "flex-start", alignItems: "center", flexDirection: "row", paddingVertical: 15, paddingStart: 16, paddingEnd: 24 }, labelSidebarMaterial: { marginStart: 12 }, labelSidebarUiKit: { fontSize: 17, marginStart: 10 }, labelBeneath: { fontSize: 10 }, labelBeside: { marginEnd: 12, lineHeight: 24 }, labelBesideUikit: { fontSize: 13, marginStart: 5 }, labelBesideUikitCompact: { fontSize: 12, marginStart: 5 } });
}
