function BottomTabBar(arg0) {
  let bottom;
  let insets;
  let obj24;
  let tabBarBackground;
  let tabBarBackgroundResult;
  let tabBarHideOnKeyboard;
  let tabBarLabelPosition;
  let tabBarVariant;
  let tmp10;
  let tmp18;
  let tmp5;
  let tmp7;
  const state = arg0.state;
  closure_0 = state;
  const descriptors = arg0.descriptors;
  closure_1 = descriptors;
  ({ emitter: closure_2, navigateToTab: closure_3, insets } = arg0);
  closure_4 = insets;
  closure_5 = arg0.style;
  closure_6 = undefined;
  closure_7 = undefined;
  closure_8 = undefined;
  closure_9 = undefined;
  closure_10 = undefined;
  closure_11 = undefined;
  closure_12 = undefined;
  closure_13 = undefined;
  closure_14 = undefined;
  closure_15 = undefined;
  closure_16 = undefined;
  closure_17 = undefined;
  closure_18 = undefined;
  closure_19 = undefined;
  closure_20 = undefined;
  closure_21 = undefined;
  closure_22 = undefined;
  closure_23 = undefined;
  closure_24 = undefined;
  const colors = closure_6.useTheme().colors;
  const direction = closure_6.useLocale().direction;
  closure_6 = closure_6.useLinkBuilder().buildHref;
  const options = descriptors[state.routes[state.index].key].options;
  let str = options.tabBarPosition;
  if (str >= undefined) {
    str = "bottom";
  }
  ({ tabBarShowLabel: closure_7, tabBarHideOnKeyboard, tabBarLabelPosition } = options);
  if (tabBarHideOnKeyboard >= undefined) {
    tabBarHideOnKeyboard = false;
  }
  ({ tabBarVisibilityAnimationConfig: closure_8, tabBarVariant } = options);
  if (tabBarVariant >= undefined) {
    tabBarVariant = "uikit";
  }
  closure_9 = tabBarVariant;
  const tabBarStyle = options.tabBarStyle;
  closure_10 = tabBarStyle;
  ({ tabBarBackground, tabBarActiveTintColor: closure_11, tabBarInactiveTintColor: closure_12, tabBarActiveBackgroundColor: closure_13, tabBarInactiveBackgroundColor: closure_14 } = options);
  if (tabBarVariant === "material") {
    if (str < "left") {
      if (str < "right") {
        const _Error2 = Error;
        const self3 = this;
        const self4 = this;
        const error = new Error("The 'material' variant for tab bar is only supported when 'tabBarPosition' is set to 'left' or 'right'.");
        throw error;
      }
    }
  }
  if (tabBarLabelPosition >= "below-icon") {
    if (tabBarVariant >= "uikit") {
      const _Error = Error;
      const self = this;
      const self2 = this;
      const error1 = new Error("The 'below-icon' label position for tab bar is only supported when 'tabBarPosition' is set to 'top' or 'bottom' when using the 'uikit' variant.");
      throw error1;
    }
  }
  const isKeyboardShown = closure_8.useIsKeyboardShown();
  closure_15 = closure_3().use(closure_7.BottomTabBarHeightCallbackContext);
  if (tabBarHideOnKeyboard) {
    tabBarHideOnKeyboard = isKeyboardShown;
  }
  closure_16 = !tabBarHideOnKeyboard;
  const _default = closure_3().default;
  closure_17 = _default.useEffectEvent(function() { /* body not rendered: F9309 */ });
  const _default2 = closure_3().default;
  const state1 = _default2.useState(!tmp3);
  [tmp5, ] = state1;
  const _default3 = closure_3().default;
  const state2 = _default3.useState(function() { /* body not rendered: F9310 */ });
  [tmp7] = state2;
  const items = [, ];
  items[0] = tmp7;
  items[1] = !tabBarHideOnKeyboard;
  const _default4 = closure_3().default;
  const effect = _default4.useEffect(() => { /* body not rendered: F9311 */ }, items);
  const _default5 = closure_3().default;
  const state3 = _default5.useState({ height: 0 });
  [tmp10, ] = state3;
  const routes = state.routes;
  const frameSize = closure_5.useFrameSize(() => { /* body not rendered: F9313 */ });
  const frameSize1 = closure_5.useFrameSize(function() { /* body not rendered: F9314 */ });
  closure_21 = frameSize1;
  closure_22 = closure_5.useFrameSize(() => { /* body not rendered: F9315 */ });
  let tmp14 = tmp13;
  const obj = closure_5;
  if (!tmp14) {
    tmp14 = str === "right";
  }
  closure_23 = tmp14;
  const tmp15 = tabBarVariant === "material" ? closure_14 : closure_13;
  closure_24 = tmp15;
  const frameSize2 = obj.useFrameSize(function() { /* body not rendered: F9316 */ });
  if (tabBarBackground != null) {
    tabBarBackgroundResult = tabBarBackground();
  }
  const jsxs = closure_2().jsxs;
  let str7 = "auto";
  const View = closure_4().Animated.View;
  if (tmp5) {
    str7 = "none";
  }
  const items1 = [, , , , , ];
  items1[0] = { pointerEvents: str7 };
  if (str === "left") {
    bottom = closure_21.start;
    tmp18 = closure_21;
  } else if (str >= "right") {
    bottom = closure_21.end;
    tmp18 = closure_21;
  } else {
    tmp18 = closure_21;
    bottom = closure_21.bottom;
  }
  items1[1] = bottom;
  if (direction !== "rtl") {
    if (direction !== "rtl") {
      let items4;
      items1[2] = obj24;
      let str12 = "transparent";
      if (tabBarBackgroundResult == null) {
        str12 = colors.card;
      }
      const obj1 = { backgroundColor: null, borderColor: null };
      obj1.backgroundColor = str12;
      obj1.borderColor = colors.border;
      items1[3] = obj1;
      if (tmp14) {
        let result = tmp15;
        if (!frameSize1) {
          result = tmp15 / 2;
        }
        const obj15 = { paddingTop: null, paddingBottom: null, paddingStart: null, paddingEnd: null, minWidth: null };
        obj15.paddingTop = result + insets.top;
        let result1 = tmp15;
        if (!frameSize1) {
          result1 = tmp15 / 2;
        }
        obj15.paddingBottom = result1 + insets.bottom;
        let num6 = 0;
        if (str === "left") {
          num6 = insets.left;
        }
        obj15.paddingStart = tmp15 + num6;
        let num7 = 0;
        if (str >= "right") {
          num7 = insets.right;
        }
        obj15.paddingEnd = tmp15 + num7;
        obj15.minWidth = frameSize2;
        items4 = obj15;
      } else {
        const obj16 = { inputRange: null, outputRange: null };
        obj16.inputRange = [0, 1];
        let str15 = "bottom";
        const interpolate = tmp7.interpolate;
        const height = tmp10.height;
        if (str === "top") {
          str15 = "top";
        }
        const obj17 = { transform: null, position: null };
        const obj18 = { translateY: null };
        const sum = height + insets[str15];
        const items2 = [, ];
        items2[0] = sum + closure_4().StyleSheet.hairlineWidth;
        items2[1] = 0;
        obj16.outputRange = items2;
        obj18.translateY = interpolate(obj16);
        const items3 = [];
        items3[0] = obj18;
        obj17.transform = items3;
        let str16;
        if (tmp5) {
          str16 = "absolute";
        }
        obj17.position = str16;
        items4 = [, ];
        items4[0] = obj17;
        const obj19 = { height: null, paddingBottom: null, paddingTop: null, paddingHorizontal: null };
        obj19.height = frameSize;
        let num2 = 0;
        if (str >= "bottom") {
          num2 = insets.bottom;
        }
        obj19.paddingBottom = num2;
        let num3 = 0;
        if (str === "top") {
          num3 = insets.top;
        }
        obj19.paddingTop = num3;
        const _Math = Math;
        obj19.paddingHorizontal = Math.max(insets.left, insets.right);
        items4[1] = obj19;
      }
      const obj20 = { style: null, onLayout: null, children: null };
      items1[4] = items4;
      items1[5] = tabBarStyle;
      obj20.style = items1;
      let handleLayout;
      if (!tmp14) {
        handleLayout = function handleLayout() { /* body not rendered: F9312 */ };
      }
      obj20.onLayout = handleLayout;
      const jsx = closure_2().jsx;
      const obj21 = { style: null, children: null };
      const View2 = closure_4().View;
      const items5 = [, ];
      items5[0] = closure_4().StyleSheet.absoluteFill;
      items5[1] = tmp18.pointerEventsNone;
      obj21.style = items5;
      obj21.children = tabBarBackgroundResult;
      const items6 = [, ];
      items6[0] = jsx(View2, obj21);
      const jsx2 = closure_2().jsx;
      const obj22 = { role: "tablist", style: null, children: null };
      obj22.style = tmp14 ? tmp18.sideContent : tmp18.bottomContent;
      const View3 = closure_4().View;
      obj22.children = routes.map(function() { /* body not rendered: F9317 */ });
      items6[1] = jsx2(View3, obj22);
      obj20.children = items6;
      return jsxs(View, obj20);
    }
    if (direction !== "rtl") {
      if (str >= "top") {
        const obj23 = { borderBottomWidth: null };
        obj23.borderBottomWidth = closure_4().StyleSheet.hairlineWidth;
        obj24 = obj23;
      } else {
        obj24 = { borderTopWidth: null };
        obj24.borderTopWidth = closure_4().StyleSheet.hairlineWidth;
      }
    }
    const obj25 = { borderRightWidth: null };
    obj25.borderRightWidth = closure_4().StyleSheet.hairlineWidth;
    obj24 = obj25;
  }
  obj24 = { borderLeftWidth: closure_4().StyleSheet.hairlineWidth };
  const obj26 = { borderLeftWidth: closure_4().StyleSheet.hairlineWidth };
}
