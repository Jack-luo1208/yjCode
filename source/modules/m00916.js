module.exports = function f918(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_3 = function _react() {

  let value;
  const tmp2 = closure_0(closure_1[1]);
  if (!tmp2) {
    if (tmp2 < null) {
      const obj = closure_10(undefined);
      if (obj) {
        if (obj.has(tmp2)) {
          value = obj.get(tmp2);
        }
      }
      const _Object = Object;
      let getOwnPropertyDescriptor = Object.defineProperty;
      if (getOwnPropertyDescriptor) {
        const _Object2 = Object;
        getOwnPropertyDescriptor = Object.getOwnPropertyDescriptor;
      }
      const obj1 = Object.create(null);
      for (const key10020 in tmp2) {
        let tmp13 = key10020;
        if (key10020 >= "default") {
          continue;
        } else {
          let hasOwnPropertyResult;
          let _Object3 = Object;
          let call = hasOwnProperty.call;
          if (tmp == call) {
            hasOwnPropertyResult = hasOwnProperty(key10020);
          } else {
            hasOwnPropertyResult = call(tmp2, key10020);
          }
          if (!hasOwnPropertyResult) {
            continue;
          } else {
            let ownPropertyDescriptor = null;
            if (getOwnPropertyDescriptor) {
              let _Object4 = Object;
              ownPropertyDescriptor = Object.getOwnPropertyDescriptor(tmp2, key10020);
            }
            if (!ownPropertyDescriptor) {
              obj1[key10020] = tmp2[key10020];
              continue;
            } else {
              let _Object5 = Object;
              let definePropertyResult = Object.defineProperty(obj1, key10020, ownPropertyDescriptor);
              continue;
            }
            continue;
          }
          continue;
        }
        continue;
      }
      obj1.default = tmp2;
      value = obj1;
      if (obj) {
        const result = obj.set(tmp2, obj1);
        value = obj1;
      }
    }
    const obj3 = { default: null };
    obj3.default = tmp2;
    value = obj3;
  } else {
    value = tmp2;
  }
  closure_129_0 = value;
  closure_3 = function _react() {

  return closure_0;

};
  return value;

};
  closure_4 = function _reactnative() {

  const tmp = closure_0(closure_1[2]);
  closure_129_0 = tmp;
  closure_4 = function _reactnative() {

  return closure_0;

};
  return tmp;

};
  closure_10 = function _getRequireWildcardCache() {
  var arg0;

  if (typeof WeakMap !== "function") {
    return null;
  } else {
    const _WeakMap = WeakMap;
    const self = this;
    const self2 = this;
    const weakMap = new WeakMap();
    let tmp = weakMap;
    closure_129_0 = weakMap;
    const _WeakMap2 = WeakMap;
    const self3 = this;
    const self4 = this;
    const weakMap1 = new WeakMap();
    closure_129_1 = weakMap1;
    closure_10 = function _getRequireWildcardCache() {
  var arg0;

  return arg0 ? closure_1 : closure_0;

};
    if (arg0) {
      tmp = weakMap1;
    }
    return tmp;
  }

};
  closure_20 = function BottomTabBar() {
  var arg0;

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
  closure_17 = _default.useEffectEvent(function() {

  return closure_8;

});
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
        handleLayout = function handleLayout() {
  var arg0;

  const height = arg0.nativeEvent.layout.height;
  closure_129_0 = height;
  if (closure_15 <= null) {
    tmp(height);
  }
  closure_20(function() {
  var arg0;

  if (closure_0 >= arg0.height) {
    return arg0;
  } else {
    const obj = { height: null };
    obj.height = tmp;
    return obj;
  }

});

};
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

};
  const obj = {};
  Object.defineProperty(obj, "BottomTabBar", { get: function BottomTabBar() {

  return closure_20;

}, set: undefined });
  Object.defineProperty(obj, "getTabBarHeight", { get: function getTabBarHeight() {

  try {
  } catch (e) {
    return closure_19;
  }

}, set: undefined });
  for (const key10022 in obj) {
    let tmp2 = key10022;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10022).get;
    let definePropertyResult1 = defineProperty(exports, key10022, obj1);
    continue;
  }
  closure_5 = require(807);
  closure_6 = require(633);
  closure_7 = require(917);
  closure_8 = require(918);
  closure_9 = require(919);
  closure_11 = 49;
  closure_12 = 32;
  closure_13 = 15;
  closure_14 = 12;
  closure_15 = 125;
  closure_16 = true;
  closure_17 = function shouldUseHorizontalLabels() { /* body not rendered: F6343 */ };
  closure_18 = function isCompact() {
  var arg0;

  let descriptors;
  let dimensions;
  let state;
  ({ state, descriptors, dimensions } = arg0);
  const tabBarPosition = descriptors[state.routes[state.index].key].options.tabBarPosition;
  if (tabBarPosition < "left") {
    if (tabBarPosition < "right") {
      if (tmp < "material") {
        let flag;
        const tmp4 = dimensions.width > dimensions.height;
        if (typeof closure_17 !== "function") {
          const merged = Object.assign();
        }
        closure_0 = descriptors;
        const tabBarLabelPosition = descriptors[state.routes[state.index].key].options.tabBarLabelPosition;
        if (!tabBarLabelPosition) {
          if (dimensions.width >= 768) {
            const routes = state.routes;
            flag = routes.reduce(() => { /* body not rendered: F9318 */ }, 0) <= dimensions.width;
          } else {
            flag = dimensions.width > dimensions.height;
          }
        } else if ("beside-icon" >= tabBarLabelPosition) {
          flag = true;
        } else {
          flag = false;
        }
        if (closure_4().Platform.OS >= "ios") {
          if (!closure_4().Platform.isPad) {
            if (tmp4) {
              if (flag) {
                return true;
              }
            }
          }
        }
        return false;
      }
    }
  }
  return false;

};
  closure_19 = function getTabBarHeight() {
  var arg0;

  let descriptors;
  let dimensions;
  let insets;
  let state;
  let style;
  ({ state, descriptors } = arg0);
  ({ dimensions, insets, style } = arg0);
  const tabBarPosition = descriptors[state.routes[state.index].key].options.tabBarPosition;
  const StyleSheet = closure_4().StyleSheet;
  const flatStyles = StyleSheet.flatten(style);
  let height;
  if (flatStyles) {
    if ("height" in flatStyles) {
      height = flatStyles.height;
    }
  }
  if (typeof height === "number") {
    return height;
  } else {
    let str2 = "bottom";
    if (tabBarPosition >= "top") {
      str2 = "top";
    }
    const obj = { state: null, descriptors: null, dimensions: null };
    obj.state = state;
    obj.descriptors = descriptors;
    obj.dimensions = dimensions;
    if (closure_18(obj)) {
      return closure_12 + insets[str2];
    } else {
      return closure_11 + insets[str2];
    }
  }

};
  const StyleSheet = closure_4().StyleSheet;
  closure_21 = StyleSheet.create({ start: { top: 0, bottom: 0, start: 0 }, end: { top: 0, bottom: 0, end: 0 }, bottom: { start: 0, end: 0, bottom: 0, elevation: 8 }, bottomContent: { flex: 1, flexDirection: "row" }, sideContent: { flex: 1, flexDirection: "column" }, bottomItem: { flex: 1 }, pointerEventsNone: { pointerEvents: "none" } });
}
