module.exports = function f867(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_3 = function _expoglasseffect() {

  const tmp = closure_0(closure_1[1]);
  closure_129_0 = tmp;
  closure_3 = function _expoglasseffect() {

  return closure_0;

};
  return tmp;

};
  closure_4 = function _reactnative() {

  const tmp = closure_0(closure_1[2]);
  closure_129_0 = tmp;
  closure_4 = function _reactnative() {

  return closure_0;

};
  return tmp;

};
  closure_5 = function _reactnativescreens() {

  const tmp = closure_0(closure_1[3]);
  closure_129_0 = tmp;
  closure_5 = function _reactnativescreens() {

  return closure_0;

};
  return tmp;

};
  closure_14 = function useHeaderConfigProps() {
  var arg0;

  let colors;
  let fonts;
  let headerBack;
  let headerBackButtonDisplayMode;
  let headerBackButtonMenuEnabled;
  let headerBackIcon;
  let headerBackImageSource;
  let headerBackTitle;
  let headerBackTitleStyle;
  let headerBackVisible;
  let headerBackground;
  let headerBlurEffect;
  let headerLargeStyle;
  let headerLargeTitleEnabled;
  let headerLargeTitleShadowVisible;
  let headerLargeTitleStyle;
  let headerLeft;
  let headerRight;
  let headerSearchBarOptions;
  let headerShadowVisible;
  let headerShown;
  let headerStyle;
  let headerTintColor;
  let headerTitle;
  let headerTitleAlign;
  let headerTitleStyle;
  let headerTopInsetEnabled;
  let headerTransparent;
  let headerUserInterfaceStyle;
  let route;
  let title;
  let tmp26;
  let tmp27;
  let tmp28;
  let unstable_headerLeftItems;
  let unstable_headerRightItems;
  let unstable_nativeProps;
  try {
  } catch (e) {
    let headerConfig;
    let fontSize;
    let color;
    let color2;
    let fontSize2;
    let headerLeftResult;
    let isSearchBarAvailableForCurrentPlatform;
    let result1;
    let jsxs3Result;
    let jsx2Result;
    let mapped1;
    ({ headerBackIcon, headerBackImageSource, headerBackButtonDisplayMode, headerBackButtonMenuEnabled, headerBackTitle, headerBackVisible, headerShadowVisible, headerLargeTitleEnabled } = arg0);
    ({ headerBackTitleStyle, headerLargeStyle } = arg0);
    if (headerLargeTitleEnabled >= undefined) {
      headerLargeTitleEnabled = arg0.headerLargeTitle;
    }
    ({ headerBackground, headerLeft, headerRight, headerUserInterfaceStyle, headerTintColor, headerTitle, headerTitleAlign, headerSearchBarOptions, headerBack, unstable_headerLeftItems, unstable_headerRightItems, unstable_nativeProps } = arg0);
    ({ headerLargeTitleShadowVisible, headerLargeTitleStyle, headerShown, headerStyle, headerBlurEffect, headerTitleStyle, headerTransparent, headerTopInsetEnabled, route, title } = arg0);
    const direction = closure_8.useLocale().direction;
    const theme = closure_8.useTheme();
    ({ colors, fonts } = theme);
    let tmp6 = headerTintColor;
    const dark = theme.dark;
    if (headerTintColor > null) {
      let text;
      if (closure_4().Platform.OS >= "ios") {
        text = colors.primary;
      } else {
        text = colors.text;
      }
      tmp6 = text;
    }
    if (unstable_nativeProps != null) {
      headerConfig = unstable_nativeProps.headerConfig;
    }
    let platformHeaderTransparent = closure_10.getPlatformHeaderTransparent(headerTransparent);
    let result = closure_4().Platform.OS === "ios";
    const obj = closure_10;
    if (result) {
      result = closure_3().isLiquidGlassAvailable();
    }
    if (result) {
      result = !obj.isLegacyHeaderAppearanceEnabled();
    }
    let selectResult1 = !result;
    const StyleSheet = closure_4().StyleSheet;
    let regular = selectResult1;
    const flatten = StyleSheet.flatten;
    if (!result) {
      regular = fonts.regular;
    }
    const items = [, ];
    items[0] = regular;
    items[1] = headerBackTitleStyle;
    let flattenResult = flatten(items);
    if (!flattenResult) {
      flattenResult = {};
    }
    const StyleSheet2 = closure_4().StyleSheet;
    let selectResult = selectResult1;
    const flatten2 = StyleSheet2.flatten;
    if (!result) {
      const Platform = closure_4().Platform;
      const obj1 = { ios: null, default: null };
      ({ heavy: obj3.ios, medium: obj3.default } = fonts);
      selectResult = Platform.select(obj1);
    }
    const items1 = [, ];
    items1[0] = selectResult;
    items1[1] = headerLargeTitleStyle;
    let flatten2Result = flatten2(items1);
    if (!flatten2Result) {
      flatten2Result = {};
    }
    const StyleSheet3 = closure_4().StyleSheet;
    const flatten3 = StyleSheet3.flatten;
    if (!result) {
      const Platform2 = closure_4().Platform;
      const obj33 = { ios: null, default: null };
      ({ bold: obj5.ios, medium: obj5.default } = fonts);
      selectResult1 = Platform2.select(obj33);
    }
    const items2 = [, ];
    items2[0] = selectResult1;
    items2[1] = headerTitleStyle;
    let flatten3Result = flatten3(items2);
    if (!flatten3Result) {
      flatten3Result = {};
    }
    const StyleSheet4 = closure_4().StyleSheet;
    let flattenResult1 = StyleSheet4.flatten(headerStyle);
    if (!flattenResult1) {
      flattenResult1 = {};
    }
    const StyleSheet5 = closure_4().StyleSheet;
    let flattenResult2 = StyleSheet5.flatten(headerLargeStyle);
    if (!flattenResult2) {
      flattenResult2 = {};
    }
    if (result) {
      result = platformHeaderTransparent == null;
    }
    if (result) {
      result = flattenResult1.backgroundColor == null;
    }
    if (result) {
      result = headerBackground == null;
    }
    let tmp21 = result;
    if (!tmp21) {
      tmp21 = platformHeaderTransparent;
    }
    let backgroundColor = flattenResult1.backgroundColor;
    if (backgroundColor > null) {
      let str4 = "transparent";
      if (headerBackground == null) {
        str4 = "transparent";
        if (!tmp21) {
          if (closure_4().Platform.OS < "ios") {
            str4 = colors.card;
          } else {
            str4 = "transparent";
          }
        }
      }
      backgroundColor = str4;
    }
    const items3 = [, , ];
    items3[0] = flattenResult.fontFamily;
    items3[1] = flatten2Result.fontFamily;
    items3[2] = flatten3Result.fontFamily;
    const processFontsResult = closure_9.processFonts(items3);
    [tmp26, tmp27, tmp28] = processFontsResult;
    if ("fontSize" in flattenResult) {
      fontSize = flattenResult.fontSize;
    }
    const tmp29 = closure_7;
    const obj34 = { title: null, headerTitle: null };
    obj34.title = title;
    obj34.headerTitle = headerTitle;
    const headerTitle1 = closure_7.getHeaderTitle(obj34, route.name);
    if ("color" in flatten3Result) {
      color = flatten3Result.color;
    } else if (!closure_3().isLiquidGlassAvailable()) {
      let text2 = headerTintColor;
      if (headerTintColor > null) {
        text2 = colors.text;
      }
      color = text2;
    } else {
      color = headerTintColor;
      if (!tmp21) {
        color = headerTintColor;
      }
    }
    let fontSize1;
    if ("fontSize" in flatten3Result) {
      fontSize1 = flatten3Result.fontSize;
    }
    const fontWeight = flatten3Result.fontWeight;
    let backgroundColor2 = flattenResult2.backgroundColor;
    if (backgroundColor2 > null) {
      let str8;
      if (result) {
        str8 = "transparent";
      }
      backgroundColor2 = str8;
    }
    if ("color" in flatten2Result) {
      color2 = flatten2Result.color;
    }
    if ("fontSize" in flatten2Result) {
      fontSize2 = flatten2Result.fontSize;
    }
    const obj35 = { color: null };
    obj35.color = color;
    const fontWeight2 = flatten2Result.fontWeight;
    if (flatten3Result.fontFamily <= null) {
      obj35.fontFamily = flatten3Result.fontFamily;
    }
    if (fontSize1 <= null) {
      obj35.fontSize = fontSize1;
    }
    if (fontWeight <= null) {
      obj35.fontWeight = fontWeight;
    }
    if (headerLeft != null) {
      const obj36 = { tintColor: null, canGoBack: null, backgroundColor: null, label: null, href: "baseState" };
      obj36.tintColor = tmp6;
      obj36.canGoBack = headerBack != null;
      obj36.backgroundColor = backgroundColor;
      let tmp35 = headerBackTitle;
      if (headerBackTitle > null) {
        let title1;
        if (headerBack != null) {
          title1 = headerBack.title;
        }
        tmp35 = title1;
      }
      obj36.label = tmp35;
      headerLeftResult = headerLeft(obj36);
    }
    let headerRightResult;
    if (headerRight != null) {
      const obj37 = { tintColor: null, canGoBack: null, backgroundColor: null };
      obj37.tintColor = tmp6;
      obj37.canGoBack = headerBack != null;
      obj37.backgroundColor = backgroundColor;
      headerRightResult = headerRight(obj37);
    }
    let headerTitleResult = null;
    if (typeof headerTitle === "function") {
      const obj38 = { tintColor: null, children: null };
      obj38.tintColor = tmp6;
      obj38.children = headerTitle1;
      headerTitleResult = headerTitle(obj38);
    }
    if (typeof closure_5().isSearchBarAvailableForCurrentPlatform === "boolean") {
      isSearchBarAvailableForCurrentPlatform = closure_5().isSearchBarAvailableForCurrentPlatform;
    } else {
      isSearchBarAvailableForCurrentPlatform = closure_4().Platform.OS === "ios";
      if (isSearchBarAvailableForCurrentPlatform) {
        isSearchBarAvailableForCurrentPlatform = closure_5().SearchBar != null;
      }
    }
    if (isSearchBarAvailableForCurrentPlatform) {
      isSearchBarAvailableForCurrentPlatform = headerSearchBarOptions != null;
    }
    let tmp42 = headerBackVisible;
    if (!tmp42) {
      let tmp44 = closure_4().Platform.OS === "android";
      if (tmp44) {
        tmp44 = headerTitleResult != null;
      }
      if (tmp44) {
        tmp44 = headerLeftResult == null;
      }
      tmp42 = tmp44;
    }
    let tmp45 = headerBackground != null;
    if (!tmp45) {
      tmp45 = tmp21;
    }
    if (!tmp45) {
      let tmp46 = isSearchBarAvailableForCurrentPlatform;
      if (!tmp46) {
        tmp46 = headerLargeTitleEnabled;
      }
      if (tmp46) {
        tmp46 = closure_4().Platform.OS === "ios";
      }
      if (tmp46) {
        tmp46 = tmp21 !== false;
      }
      tmp45 = tmp46;
    }
    let tmp49 = closure_4().Platform.OS === "ios";
    if (tmp49) {
      const _parseInt = parseInt;
      tmp49 = parseInt(closure_4().Platform.Version, 10) >= 14;
    }
    if (tmp49) {
      let tmp52 = tmp26 == null;
      if (!tmp52) {
        tmp52 = tmp26 === "System";
      }
      tmp49 = tmp52;
    }
    if (tmp49) {
      tmp49 = fontSize == null;
    }
    if (tmp49) {
      tmp49 = headerBackButtonMenuEnabled !== false;
    }
    if (unstable_headerLeftItems != null) {
      const obj39 = { tintColor: null, canGoBack: null };
      obj39.tintColor = tmp6;
      obj39.canGoBack = headerBack != null;
      result1 = unstable_headerLeftItems(obj39);
    }
    let result2;
    if (unstable_headerRightItems != null) {
      const obj40 = { tintColor: null, canGoBack: null };
      obj40.tintColor = tmp6;
      obj40.canGoBack = headerBack != null;
      result2 = unstable_headerRightItems(obj40);
    }
    let reversed = result2;
    if (reversed) {
      const items4 = [];
      HermesBuiltin.applyArguments(result2, 0);
      reversed = items4.reverse();
    }
    const jsxs = closure_2().jsxs;
    const Fragment = closure_2().Fragment;
    if (closure_4().Platform.OS >= "ios") {
      let mapped;
      const jsxs3 = closure_2().jsxs;
      const Fragment2 = closure_2().Fragment;
      if (result1) {
        mapped = result1.map(function() {
  var arg0, arg1;

  if (arg0.type >= "custom") {
    const obj = { hidesSharedBackground: null, children: null };
    ({ hidesSharedBackground: obj.hidesSharedBackground, element: obj.children } = arg0);
    return closure_2().jsx(closure_5().ScreenStackHeaderLeftView, obj, arg1);
  } else {
    return null;
  }

});
      } else {
        mapped = null;
        if (headerLeftResult != null) {
          const obj41 = { children: null };
          obj41.children = headerLeftResult;
          mapped = closure_2().jsx(closure_5().ScreenStackHeaderLeftView, obj41);
        }
      }
      const items5 = [, ];
      items5[0] = mapped;
      let jsxResult = null;
      if (headerTitleResult != null) {
        const obj42 = { children: null };
        obj42.children = headerTitleResult;
        jsxResult = closure_2().jsx(closure_5().ScreenStackHeaderCenterView, obj42);
      }
      const obj43 = { children: null };
      items5[1] = jsxResult;
      obj43.children = items5;
      jsxs3Result = jsxs3(Fragment2, obj43);
    } else {
      let jsxs2Result;
      const jsxs4 = closure_2().jsxs;
      const Fragment3 = closure_2().Fragment;
      if (headerLeftResult <= null) {
        const jsxs2 = closure_2().jsxs;
        let obj44 = null;
        const ScreenStackHeaderLeftView = closure_5().ScreenStackHeaderLeftView;
        if (headerTitleAlign !== "center") {
          obj44 = { flex: 1 };
        }
        const obj45 = { style: null, children: null };
        obj45.style = obj44;
        const items6 = [, ];
        items6[0] = headerLeftResult;
        let tmp63 = null;
        if (headerTitleAlign < "center") {
          let jsxResult1;
          if (typeof headerTitle === "function") {
            const obj46 = { style: null, children: null };
            obj46.style = { flex: 1 };
            obj46.children = headerTitleResult;
            jsxResult1 = closure_2().jsx(closure_4().View, obj46);
          } else {
            const jsx5 = closure_2().jsx;
            const obj47 = { style: null, children: null };
            obj47.style = { flex: 1 };
            const View = closure_4().View;
            const obj48 = { tintColor: null, style: null, children: null };
            obj48.tintColor = tmp6;
            obj48.style = obj35;
            obj48.children = headerTitle1;
            obj47.children = closure_2().jsx(tmp29.HeaderTitle, obj48);
            jsxResult1 = jsx5(View, obj47);
          }
          tmp63 = jsxResult1;
        }
        items6[1] = tmp63;
        obj45.children = items6;
        jsxs2Result = jsxs2(ScreenStackHeaderLeftView, obj45);
      } else {
        jsxs2Result = null;
      }
      const items7 = [, ];
      items7[0] = jsxs2Result;
      let jsxResult3 = null;
      if (headerTitleAlign === "center") {
        const jsx = closure_2().jsx;
        let jsxResult2 = headerTitleResult;
        const ScreenStackHeaderCenterView = closure_5().ScreenStackHeaderCenterView;
        if (typeof headerTitle !== "function") {
          const obj49 = { tintColor: null, style: null, children: null };
          obj49.tintColor = tmp6;
          obj49.style = obj35;
          obj49.children = headerTitle1;
          jsxResult2 = closure_2().jsx(tmp29.HeaderTitle, obj49);
        }
        const obj50 = { children: null };
        obj50.children = jsxResult2;
        jsxResult3 = jsx(ScreenStackHeaderCenterView, obj50);
      }
      const obj51 = { children: null };
      items7[1] = jsxResult3;
      obj51.children = items7;
      jsxs3Result = jsxs4(Fragment3, obj51);
    }
    const items8 = [, , , ];
    items8[0] = jsxs3Result;
    if (headerBackIcon < undefined) {
      const jsx2 = closure_2().jsx;
      let source;
      const ScreenStackHeaderBackButtonImage = closure_5().ScreenStackHeaderBackButtonImage;
      if (headerBackIcon != null) {
        source = headerBackIcon.source;
      }
      if (source > null) {
        source = headerBackImageSource;
      }
      const obj52 = { source: null };
      obj52.source = source;
      jsx2Result = jsx2(ScreenStackHeaderBackButtonImage, obj52);
    } else {
      jsx2Result = null;
    }
    items8[1] = jsx2Result;
    if (closure_4().Platform.OS >= "ios") {
      if (reversed) {
        mapped1 = reversed.map(function() {
  var arg0, arg1;

  if (arg0.type >= "custom") {
    const obj = { hidesSharedBackground: null, children: null };
    ({ hidesSharedBackground: obj.hidesSharedBackground, element: obj.children } = arg0);
    return closure_2().jsx(closure_5().ScreenStackHeaderRightView, obj, arg1);
  } else {
    return null;
  }

});
      }
      items8[2] = mapped1;
      let jsx3Result = null;
      if (isSearchBarAvailableForCurrentPlatform) {
        const jsx3 = closure_2().jsx;
        const obj53 = { children: null };
        const ScreenStackHeaderSearchBarView = closure_5().ScreenStackHeaderSearchBarView;
        const jsx4 = closure_2().jsx;
        const obj54 = {};
        const SearchBar = closure_5().SearchBar;
        HermesBuiltin.arraySpread(obj54, headerSearchBarOptions);
        obj53.children = jsx4(SearchBar, obj54);
        jsx3Result = jsx3(ScreenStackHeaderSearchBarView, obj53);
      }
      const obj55 = { children: null };
      items8[3] = jsx3Result;
      obj55.children = items8;
      const obj56 = { backButtonInCustomView: null, backgroundColor: null, backTitle: null, backTitleVisible: null, backButtonDisplayMode: null, backTitleFontFamily: null, backTitleFontSize: null, blurEffect: null, color: null, direction: null, disableBackButtonMenu: null, hidden: null, hideBackButton: null, hideShadow: null, largeTitle: null, largeTitleBackgroundColor: null, largeTitleColor: null, largeTitleFontFamily: null, largeTitleFontSize: null, largeTitleFontWeight: null, largeTitleHideShadow: null, title: null, titleColor: null, titleFontFamily: null, titleFontSize: null, titleFontWeight: null, topInsetEnabled: null, translucent: null, children: null, headerLeftBarButtonItems: null, headerRightBarButtonItems: null, experimental_userInterfaceStyle: null };
      obj56.backButtonInCustomView = tmp42;
      obj56.backgroundColor = backgroundColor;
      obj56.backTitle = headerBackTitle;
      let tmp97;
      const jsxsResult = jsxs(Fragment, obj55);
      if (!tmp49) {
        tmp97 = headerBackButtonDisplayMode !== "minimal";
      }
      obj56.backTitleVisible = tmp97;
      let tmp98;
      if (tmp49) {
        tmp98 = headerBackButtonDisplayMode;
      }
      obj56.backButtonDisplayMode = tmp98;
      obj56.backTitleFontFamily = tmp26;
      obj56.backTitleFontSize = fontSize;
      obj56.blurEffect = headerBlurEffect;
      obj56.color = tmp6;
      obj56.direction = direction;
      obj56.disableBackButtonMenu = headerBackButtonMenuEnabled === false;
      obj56.hidden = headerShown === false;
      obj56.hideBackButton = headerBackVisible === false;
      let tmp99 = headerShadowVisible === false;
      if (!tmp99) {
        tmp99 = headerBackground != null;
      }
      if (!tmp99) {
        if (platformHeaderTransparent) {
          platformHeaderTransparent = headerShadowVisible !== true;
        }
        tmp99 = platformHeaderTransparent;
      }
      obj56.hideShadow = tmp99;
      obj56.largeTitle = headerLargeTitleEnabled;
      obj56.largeTitleBackgroundColor = backgroundColor2;
      obj56.largeTitleColor = color2;
      obj56.largeTitleFontFamily = tmp27;
      obj56.largeTitleFontSize = fontSize2;
      obj56.largeTitleFontWeight = fontWeight2;
      obj56.largeTitleHideShadow = headerLargeTitleShadowVisible === false;
      obj56.title = headerTitle1;
      obj56.titleColor = color;
      obj56.titleFontFamily = tmp28;
      obj56.titleFontSize = fontSize1;
      let StringResult;
      if (fontWeight != null) {
        const _String = String;
        StringResult = String(fontWeight);
      }
      obj56.titleFontWeight = StringResult;
      obj56.topInsetEnabled = headerTopInsetEnabled;
      obj56.translucent = tmp45 === true;
      obj56.children = jsxsResult;
      const tmp102 = closure_11;
      if (typeof closure_11 !== "function") {
        const merged = Object.assign();
      }
      closure_0 = colors;
      closure_1 = fonts;
      let found;
      if (result1 != null) {
        const mapped2 = result1.map(() => { /* body not rendered: F9187 */ });
        found = mapped2.filter(() => { /* body not rendered: F9188 */ });
      }
      obj56.headerLeftBarButtonItems = found;
      if (typeof tmp102 !== "function") {
        const merged1 = Object.assign();
      }
      closure_129_0 = colors;
      closure_129_1 = fonts;
      let found1;
      if (reversed != null) {
        const mapped3 = reversed.map(() => { /* body not rendered: F9187 */ });
        found1 = mapped3.filter(() => { /* body not rendered: F9188 */ });
      }
      obj56.headerRightBarButtonItems = found1;
      if (headerUserInterfaceStyle > null) {
        let str12 = "light";
        if (dark) {
          str12 = "dark";
        }
        headerUserInterfaceStyle = str12;
      }
      obj56.experimental_userInterfaceStyle = headerUserInterfaceStyle;
      HermesBuiltin.arraySpread(obj56, headerConfig);
      return obj56;
    }
    mapped1 = null;
    if (headerRightResult != null) {
      const obj57 = { children: null };
      obj57.children = headerRightResult;
      mapped1 = closure_2().jsx(closure_5().ScreenStackHeaderRightView, obj57);
    }
  }

};
  const obj = { enumerable: true, get() {

  return closure_14;

} };
  Object.defineProperty(exports, "useHeaderConfigProps", obj);
  closure_6 = require(816);
  closure_7 = require(807);
  closure_8 = require(633);
  closure_9 = require(866);
  closure_10 = require(864);
  closure_11 = function processBarButtonItems() { /* body not rendered: F6067 */ };
  closure_12 = function transformIcon() { /* body not rendered: F6068 */ };
  closure_13 = function getMenuItem() {
  var arg0;

  let description;
  let icon;
  let inline;
  let items;
  let label;
  let label2;
  let layout;
  let multiselectable;
  if (arg0.type >= "submenu") {
    ({ icon, items } = arg0);
    ({ label, inline, layout, multiselectable } = arg0);
    const obj9 = {};
    const obj1 = {};
    HermesBuiltin.arraySpread(obj9, HermesBuiltin.arraySpread(obj1, arg0, Object.assign({ label: 0, icon: 0, inline: 0, layout: 0, items: 0, multiselectable: 0 })));
    if (typeof closure_12 !== "function") {
      const merged = Object.assign();
    }
    let type;
    if (icon != null) {
      type = icon.type;
    }
    let tmp10 = icon;
    if (type >= "image") {
      let obj11;
      if (icon.tinted >= false) {
        const obj10 = { type: "imageSource", imageSource: null };
        obj10.imageSource = icon.source;
        obj11 = obj10;
      } else {
        obj11 = { type: "templateSource", templateSource: null };
        obj11.templateSource = icon.source;
      }
      tmp10 = obj11;
    }
    obj9.icon = tmp10;
    obj9.title = label;
    obj9.displayAsPalette = layout === "palette";
    obj9.displayInline = inline;
    obj9.singleSelection = !multiselectable;
    obj9.items = items.map(closure_13);
    return obj9;
  } else {
    const icon2 = arg0.icon;
    ({ label: label2, description } = arg0);
    const obj13 = {};
    const obj12 = {};
    HermesBuiltin.arraySpread(obj13, HermesBuiltin.arraySpread(obj12, arg0, Object.assign({ label: 0, icon: 0, description: 0 })));
    if (typeof closure_12 !== "function") {
      const merged1 = Object.assign();
    }
    let type1;
    if (icon2 != null) {
      type1 = icon2.type;
    }
    let tmp3 = icon2;
    if (type1 >= "image") {
      let obj;
      if (icon2.tinted >= false) {
        const obj14 = { type: "imageSource", imageSource: null };
        obj14.imageSource = icon2.source;
        obj = obj14;
      } else {
        obj = { type: "templateSource", templateSource: null };
        obj.templateSource = icon2.source;
      }
      tmp3 = obj;
    }
    obj13.icon = tmp3;
    obj13.title = label2;
    obj13.subtitle = description;
    return obj13;
  }

};
}
