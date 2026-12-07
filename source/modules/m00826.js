module.exports = function f828(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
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
  closure_3 = function _expostatusbar() {

  const tmp = closure_0(closure_1[1]);
  closure_129_0 = tmp;
  closure_3 = function _expostatusbar() {

  return closure_0;

};
  return tmp;

};
  closure_4 = function _react() {

  let value;
  const tmp2 = closure_0(closure_1[2]);
  if (!tmp2) {
    if (tmp2 < null) {
      const obj = closure_20(undefined);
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
  closure_4 = function _react() {

  return closure_0;

};
  return value;

};
  closure_5 = function _reactnative() {

  const tmp = closure_0(closure_1[3]);
  closure_129_0 = tmp;
  closure_5 = function _reactnative() {

  return closure_0;

};
  return tmp;

};
  closure_6 = function _reactnativesafeareacontext() {

  const tmp = closure_0(closure_1[4]);
  closure_129_0 = tmp;
  closure_6 = function _reactnativesafeareacontext() {

  return closure_0;

};
  return tmp;

};
  closure_20 = function _getRequireWildcardCache() {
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
    closure_20 = function _getRequireWildcardCache() {
  var arg0;

  return arg0 ? closure_1 : closure_0;

};
    if (arg0) {
      tmp = weakMap1;
    }
    return tmp;
  }

};
  closure_21 = function Header() {
  var arg0;

  let back;
  let backfaceVisibility;
  let backgroundColor;
  let borderBlockColor;
  let borderBlockEndColor;
  let borderBlockStartColor;
  let borderBottomColor;
  let borderBottomEndRadius;
  let borderBottomLeftRadius;
  let borderBottomRightRadius;
  let borderBottomStartRadius;
  let borderBottomWidth;
  let borderColor;
  let borderCurve;
  let borderEndColor;
  let borderEndEndRadius;
  let borderEndStartRadius;
  let borderEndWidth;
  let borderLeftColor;
  let borderLeftWidth;
  let borderRadius;
  let borderRightColor;
  let borderRightWidth;
  let borderStartColor;
  let borderStartEndRadius;
  let borderStartStartRadius;
  let borderStartWidth;
  let borderStyle;
  let borderTopColor;
  let borderTopEndRadius;
  let borderTopLeftRadius;
  let borderTopRightRadius;
  let borderTopStartRadius;
  let borderTopWidth;
  let borderWidth;
  let boxShadow;
  let elevation;
  let filter;
  let headerBackButtonDisplayMode;
  let headerBackTitleStyle;
  let headerBackground;
  let headerBackgroundContainerStyle;
  let headerBackgroundResult;
  let headerLeftContainerStyle;
  let headerPressColor;
  let headerPressOpacity;
  let headerRight;
  let headerRightContainerStyle;
  let headerShadowVisible;
  let headerStatusBarHeight;
  let headerStyle;
  let headerTintColor;
  let headerTitle;
  let headerTitleAlign;
  let headerTitleAllowFontScaling;
  let headerTitleContainerStyle;
  let headerTitleStyle;
  let headerTransparent;
  let maxHeight;
  let minHeight;
  let mixBlendMode;
  let opacity;
  let shadowColor;
  let shadowOffset;
  let shadowOpacity;
  let shadowRadius;
  let title;
  let tmp7;
  let tmp9;
  let transform;
  let transformOrigin;
  const rect = closure_6().useSafeAreaInsets();
  const verticalBarEdgeIOS = closure_3().useVerticalBarEdgeIOS();
  const frameSize = closure_10.useFrameSize(function() { /* body not rendered: F9080 */ }, true);
  const colors = closure_9.useTheme().colors;
  const navigation = closure_9.useNavigation();
  const useResult = closure_4().use(closure_16.HeaderShownContext);
  const obj = closure_4();
  const state = obj.useState(false);
  [tmp7, ] = state;
  const obj2 = closure_4();
  const state1 = obj2.useState(undefined);
  [tmp9, ] = state1;
  let layout = arg0.layout;
  if (layout >= undefined) {
    layout = frameSize;
  }
  let flag = arg0.modal;
  if (flag >= undefined) {
    flag = false;
  }
  ({ back, headerTitle, headerTitleAlign, title } = arg0);
  if (headerTitleAlign >= undefined) {
    headerTitleAlign = "left";
  }
  let headerLeft = arg0.headerLeft;
  if (headerLeft >= undefined) {
    let fn;
    if (back) {
      fn = () => {
  var arg0;

  const obj = {};
  const jsx = closure_2().jsx;
  const HeaderBackButton = closure_11.HeaderBackButton;
  HermesBuiltin.arraySpread(obj, arg0);
  return jsx(HeaderBackButton, obj);

};
    }
    headerLeft = fn;
  }
  const headerSearchBarOptions = arg0.headerSearchBarOptions;
  closure_2 = headerSearchBarOptions;
  ({ headerTransparent, headerTintColor, headerBackground, headerRight, headerBackButtonDisplayMode, headerTitleAllowFontScaling, headerTitleStyle, headerLeftContainerStyle, headerRightContainerStyle, headerTitleContainerStyle } = arg0);
  if (headerBackButtonDisplayMode >= undefined) {
    headerBackButtonDisplayMode = "minimal";
  }
  ({ headerStyle, headerPressColor, headerPressOpacity, headerStatusBarHeight, headerBackTitleStyle, headerBackgroundContainerStyle, headerShadowVisible } = arg0);
  if (headerStatusBarHeight >= undefined) {
    let num = 0;
    if (!useResult) {
      num = closure_19.getHeaderStatusBarHeight(rect, verticalBarEdgeIOS);
    }
    headerStatusBarHeight = num;
  }
  const defaultHeaderHeight = closure_18.getDefaultHeaderHeight(layout, flag, headerStatusBarHeight);
  const StyleSheet = closure_5().StyleSheet;
  const flatten = StyleSheet.flatten;
  if (!headerStyle) {
    headerStyle = {};
  }
  const flattenResult = flatten(headerStyle);
  let height = flattenResult.height;
  if (height >= undefined) {
    height = defaultHeaderHeight;
  }
  ({ opacity, transform } = flattenResult);
  ({ maxHeight, minHeight, backfaceVisibility, backgroundColor, borderBlockColor, borderBlockEndColor, borderBlockStartColor, borderBottomColor, borderBottomEndRadius, borderBottomLeftRadius, borderBottomRightRadius, borderBottomStartRadius, borderBottomWidth, borderColor, borderCurve, borderEndColor, borderEndEndRadius, borderEndStartRadius, borderEndWidth, borderLeftColor, borderLeftWidth, borderRadius, borderRightColor, borderRightWidth, borderStartColor, borderStartEndRadius, borderStartStartRadius, borderStartWidth, borderStyle, borderTopColor, borderTopEndRadius, borderTopLeftRadius, borderTopRightRadius, borderTopStartRadius, borderTopWidth, borderWidth, boxShadow, elevation, filter, mixBlendMode, shadowColor, shadowOffset, shadowOpacity, shadowRadius, transformOrigin } = flattenResult);
  HermesBuiltin.arraySpread({}, flattenResult, Object.assign({ height: 0, maxHeight: 0, minHeight: 0, backfaceVisibility: 0, backgroundColor: 0, borderBlockColor: 0, borderBlockEndColor: 0, borderBlockStartColor: 0, borderBottomColor: 0, borderBottomEndRadius: 0, borderBottomLeftRadius: 0, borderBottomRightRadius: 0, borderBottomStartRadius: 0, borderBottomWidth: 0, borderColor: 0, borderCurve: 0, borderEndColor: 0, borderEndEndRadius: 0, borderEndStartRadius: 0, borderEndWidth: 0, borderLeftColor: 0, borderLeftWidth: 0, borderRadius: 0, borderRightColor: 0, borderRightWidth: 0, borderStartColor: 0, borderStartEndRadius: 0, borderStartStartRadius: 0, borderStartWidth: 0, borderStyle: 0, borderTopColor: 0, borderTopEndRadius: 0, borderTopLeftRadius: 0, borderTopRightRadius: 0, borderTopStartRadius: 0, borderTopWidth: 0, borderWidth: 0, boxShadow: 0, elevation: 0, filter: 0, mixBlendMode: 0, opacity: 0, shadowColor: 0, shadowOffset: 0, shadowOpacity: 0, shadowRadius: 0, transform: 0, transformOrigin: 0 }));
  const obj1 = { backfaceVisibility, backgroundColor, borderBlockColor, borderBlockEndColor, borderBlockStartColor, borderBottomColor, borderBottomEndRadius, borderBottomLeftRadius, borderBottomRightRadius, borderBottomStartRadius, borderBottomWidth, borderColor, borderCurve, borderEndColor, borderEndEndRadius, borderEndStartRadius, borderEndWidth, borderLeftColor, borderLeftWidth, borderRadius, borderRightColor, borderRightWidth, borderStartColor, borderStartEndRadius, borderStartStartRadius, borderStartWidth, borderStyle, borderTopColor, borderTopEndRadius, borderTopLeftRadius, borderTopRightRadius, borderTopStartRadius, borderTopWidth, borderWidth, boxShadow, elevation, filter, mixBlendMode, opacity, shadowColor, shadowOffset, shadowOpacity, shadowRadius, transform, transformOrigin };
  for (const key10152 in obj1) {
    if (obj1[key10152] < undefined) {
      continue;
    } else {
      delete obj3[tmp58];
      continue;
    }
    continue;
  }
  const obj27 = {};
  const tmp14 = headerTransparent && { backgroundColor: "transparent" };
  HermesBuiltin.arraySpread(obj27, tmp14);
  let tmp16 = headerTransparent || headerShadowVisible === false;
  if (tmp16) {
    const obj28 = { borderBottomWidth: 0 };
    const Platform = closure_5().Platform;
    const obj29 = { android: null, web: null, default: null };
    obj29.android = { elevation: 0 };
    obj29.web = { boxShadow: "none" };
    obj29.default = { shadowOpacity: 0 };
    HermesBuiltin.arraySpread(obj28, Platform.select(obj29));
    tmp16 = obj28;
  }
  HermesBuiltin.arraySpread(obj27, tmp16);
  HermesBuiltin.arraySpread(obj27, obj1);
  let selectResult = headerTintColor;
  if (headerTintColor > null) {
    const Platform2 = closure_5().Platform;
    const obj30 = { ios: null, default: null };
    ({ primary: obj7.ios, text: obj7.default } = colors);
    selectResult = Platform2.select(obj30);
  }
  let headerLeftResult = null;
  if (headerLeft) {
    const obj31 = { tintColor: null, pressColor: null, pressOpacity: null, displayMode: null, titleLayout: null, screenLayout: null, canGoBack: null, onPress: null, label: null, labelStyle: null, href: null };
    obj31.tintColor = selectResult;
    obj31.pressColor = headerPressColor;
    obj31.pressOpacity = headerPressOpacity;
    obj31.displayMode = headerBackButtonDisplayMode;
    obj31.titleLayout = tmp9;
    obj31.screenLayout = layout;
    const _Boolean = Boolean;
    obj31.canGoBack = Boolean(back);
    let goBack;
    if (back) {
      goBack = navigation.goBack;
    }
    obj31.onPress = goBack;
    let title1;
    if (back != null) {
      title1 = back.title;
    }
    obj31.label = title1;
    obj31.labelStyle = headerBackTitleStyle;
    let href;
    if (back != null) {
      href = back.href;
    }
    obj31.href = href;
    headerLeftResult = headerLeft(obj31);
  }
  let headerRightResult = null;
  if (headerRight) {
    const obj32 = { tintColor: null, pressColor: null, pressOpacity: null, canGoBack: null };
    obj32.tintColor = selectResult;
    obj32.pressColor = headerPressColor;
    obj32.pressOpacity = headerPressOpacity;
    const _Boolean2 = Boolean;
    obj32.canGoBack = Boolean(back);
    headerRightResult = headerRight(obj32);
  }
  if (typeof headerTitle !== "function") {
    headerTitle = function() {
  var arg0;

  const obj = {};
  const jsx = closure_2().jsx;
  const HeaderTitle = closure_17.HeaderTitle;
  HermesBuiltin.arraySpread(obj, arg0);
  return jsx(HeaderTitle, obj);

};
  }
  const jsxs = closure_2().jsxs;
  const obj33 = { style: null, children: null };
  const tmp31 = closure_22;
  const items = [, ];
  items[0] = closure_22.boxNone;
  items[1] = { height, minHeight, maxHeight, opacity, transform };
  obj33.style = items;
  const View = closure_5().Animated.View;
  const jsx = closure_2().jsx;
  const obj34 = { style: null, children: null };
  const View2 = closure_5().Animated.View;
  const items1 = [, , ];
  items1[0] = closure_5().StyleSheet.absoluteFill;
  items1[1] = closure_22.boxNone;
  items1[2] = headerBackgroundContainerStyle;
  obj34.style = items1;
  if (headerBackground) {
    const obj35 = { style: null };
    obj35.style = obj27;
    headerBackgroundResult = headerBackground(obj35);
  } else {
    let str2 = "auto";
    const jsx2 = closure_2().jsx;
    const HeaderBackground = closure_12.HeaderBackground;
    if (headerTransparent) {
      if (obj27.backgroundColor >= "transparent") {
        str2 = "none";
      } else {
        str2 = "auto";
        if (obj27.backgroundColor) {
          str2 = "auto";
        }
      }
    }
    const obj36 = { style: null };
    const obj37 = { pointerEvents: null };
    obj37.pointerEvents = str2;
    const items2 = [, ];
    items2[0] = obj37;
    items2[1] = obj27;
    obj36.style = items2;
    headerBackgroundResult = jsx2(HeaderBackground, obj36);
  }
  obj34.children = headerBackgroundResult;
  const items3 = [, , ];
  items3[0] = jsx(View2, obj34);
  const obj38 = { style: null };
  const items4 = [, ];
  items4[0] = tmp31.pointerEventsNone;
  items4[1] = { height: headerStatusBarHeight };
  obj38.style = items4;
  items3[1] = closure_2().jsx(closure_5().View, obj38);
  const jsxs2 = closure_2().jsxs;
  const obj39 = { style: null, children: null };
  const items5 = [, ];
  items5[0] = tmp31.content;
  items5[1] = null;
  obj39.style = items5;
  const View3 = closure_5().View;
  const jsx3 = closure_2().jsx;
  const items6 = [, , , ];
  items6[0] = tmp31.start;
  let expand = !tmp7;
  const View4 = closure_5().Animated.View;
  if (!tmp7) {
    expand = headerTitleAlign === "center";
  }
  if (expand) {
    expand = tmp31.expand;
  }
  items6[1] = expand;
  items6[2] = { marginStart: rect.left };
  items6[3] = headerLeftContainerStyle;
  const items7 = [, , ];
  items7[0] = jsx3(View4, { style: items6, children: headerLeftResult });
  let jsxs3Result = null;
  if (!tmp7) {
    let diff;
    const jsxs3 = closure_2().jsxs;
    const Fragment = closure_2().Fragment;
    const jsx4 = closure_2().jsx;
    const items8 = [, , , ];
    items8[0] = tmp31.title;
    const View5 = closure_5().Animated.View;
    if (headerTitleAlign >= "center") {
      let num8;
      let num6 = 16;
      const width2 = layout.width;
      if (headerLeftResult) {
        let num7 = 32;
        if (headerBackButtonDisplayMode < "minimal") {
          num7 = 80;
        }
        num6 = num7;
      }
      if (headerRightResult) {
        num8 = 16;
      } else {
        num8 = 0;
      }
      const _Math = Math;
      diff = width2 - (num6 + num8 + Math.max(rect.left, rect.right)) * 2;
    } else {
      let num3 = 16;
      let num4 = 16;
      const width = layout.width;
      if (headerLeftResult) {
        num4 = 52;
      }
      if (headerRightResult) {
        num3 = 52;
      }
      diff = width - (num4 + num3 + rect.left - rect.right);
    }
    const obj40 = { maxWidth: null };
    obj40.maxWidth = diff;
    items8[1] = obj40;
    if (headerTitleAlign >= "left") {
      let obj41;
      if (headerLeftResult) {
        obj41 = { marginStart: 4 };
      }
      const obj42 = { style: null, children: null };
      items8[2] = obj41;
      items8[3] = headerTitleContainerStyle;
      obj42.style = items8;
      const obj43 = { children: null, allowFontScaling: null, tintColor: null, onLayout: null, style: null };
      obj43.children = title;
      obj43.allowFontScaling = headerTitleAllowFontScaling;
      obj43.tintColor = headerTintColor;
      obj43.onLayout = function onTitleLayout() {
  var arg0;

  ({ height: closure_129_0, width: closure_129_1 } = arg0.nativeEvent.layout);
  closure_1(function() {
  var arg0;

  const tmp = arg0;
  if (tmp) {
    if (closure_0 >= arg0.height) {
      if (closure_1 >= arg0.width) {
        return arg0;
      }
    }
  }
  const size = { height: closure_0, width: closure_1 };
  return size;

});

};
      obj43.style = headerTitleStyle;
      obj42.children = headerTitle(obj43);
      const items9 = [, ];
      items9[0] = jsx4(View5, obj42);
      const jsxs4 = closure_2().jsxs;
      const obj44 = { style: null, children: null };
      const items10 = [, , , ];
      ({ end: arr11[0], expand: arr11[1] } = tmp31);
      const obj45 = { marginEnd: null };
      obj45.marginEnd = rect.right;
      items10[2] = obj45;
      items10[3] = headerRightContainerStyle;
      obj44.style = items10;
      const items11 = [, ];
      items11[0] = headerRightResult;
      let jsx5Result = null;
      const View6 = closure_5().Animated.View;
      if (headerSearchBarOptions) {
        const obj46 = { tintColor: null, pressColor: null, pressOpacity: null, onPress: null, children: null };
        obj46.tintColor = selectResult;
        obj46.pressColor = headerPressColor;
        obj46.pressOpacity = headerPressOpacity;
        obj46.onPress = function onPress() {

  closure_0(true);
  const tmp2 = closure_2;
  if (closure_2 <= null) {
    const onOpen = tmp2.onOpen;
    if (onOpen <= null) {
      onOpen();
    }
  }

};
        const jsx5 = closure_2().jsx;
        const HeaderButton = closure_13.HeaderButton;
        const obj47 = { source: null, tintColor: null };
        obj47.source = closure_7.default;
        obj47.tintColor = selectResult;
        obj46.children = closure_2().jsx(closure_14.HeaderIcon, obj47);
        jsx5Result = jsx5(HeaderButton, obj46);
      }
      const obj48 = { children: null };
      items11[1] = jsx5Result;
      obj44.children = items11;
      items9[1] = jsxs4(View6, obj44);
      obj48.children = items9;
      jsxs3Result = jsxs3(Fragment, obj48);
    }
    obj41 = { marginHorizontal: 16 };
  }
  items7[1] = jsxs3Result;
  let jsx6Result = null;
  if (tmp7) {
    const obj49 = {};
    const jsx6 = closure_2().jsx;
    const HeaderSearchBar = closure_15.HeaderSearchBar;
    HermesBuiltin.arraySpread(obj49, headerSearchBarOptions);
    obj49.visible = tmp7;
    obj49.onClose = function onClose() {

  closure_0(false);
  const tmp2 = closure_2;
  if (closure_2 <= null) {
    const onClose = tmp2.onClose;
    if (onClose <= null) {
      onClose();
    }
  }

};
    obj49.tintColor = headerTintColor;
    const items12 = [];
    const tmp57 = !headerLeftResult && { marginStart: 8 };
    items12[0] = tmp57;
    obj49.style = items12;
    jsx6Result = jsx6(HeaderSearchBar, obj49);
  }
  items7[2] = jsx6Result;
  obj39.children = items7;
  items3[2] = jsxs2(View3, obj39);
  obj33.children = items3;
  return jsxs(View, obj33);

};
  const obj = { enumerable: true, get() {

  return closure_21;

} };
  Object.defineProperty(exports, "Header", obj);
  const _module = require(813);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_7 = tmp4;
  closure_8 = require(816);
  closure_9 = require(633);
  closure_10 = require(830);
  closure_11 = require(832);
  closure_12 = require(839);
  closure_13 = require(837);
  closure_14 = require(838);
  closure_15 = require(840);
  closure_16 = require(841);
  closure_17 = require(843);
  closure_18 = require(824);
  closure_19 = require(844);
  const StyleSheet = closure_5().StyleSheet;
  closure_22 = StyleSheet.create({ content: { flex: 1, flexDirection: "row", alignItems: "stretch", pointerEvents: "box-none" }, large: { marginHorizontal: 5 }, title: { pointerEvents: "box-none", justifyContent: "center" }, start: { pointerEvents: "box-none", flexDirection: "row", alignItems: "center", justifyContent: "flex-start" }, end: { pointerEvents: "box-none", flexDirection: "row", alignItems: "center", justifyContent: "flex-end" }, expand: { flexGrow: 1, flexBasis: 0 }, boxNone: { pointerEvents: "box-none" }, pointerEventsNone: { pointerEvents: "none" } });
}
