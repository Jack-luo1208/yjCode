function f842(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  try {
    closure_0 = require;
    closure_1 = dependencyMap;
  } catch (e) {
    let tmp9;
    let tmp11;
    let tmp13;
    closure_2 = function _jsxruntime() { /* body not rendered: F5974 */ };
    closure_3 = function _react() { /* body not rendered: F5975 */ };
    closure_4 = function _reactnative() { /* body not rendered: F5976 */ };
    closure_14 = function _getRequireWildcardCache() { /* body not rendered: F5977 */ };
    const _Object = Object;
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() { /* body not rendered: F5979 */ };
    Object.defineProperty(exports, "HeaderSearchBar", obj);
    const _module = require(dependencyMap[3]);
    if (!_module) {
      const obj1 = { default: null };
      obj1.default = _module;
      tmp9 = obj1;
    } else {
      tmp9 = _module;
    }
    closure_5 = tmp9;
    const _module1 = require(dependencyMap[4]);
    if (!_module1) {
      const obj10 = { default: null };
      obj10.default = _module1;
      tmp11 = obj10;
    } else {
      tmp11 = _module1;
    }
    closure_6 = tmp11;
    const _module2 = require(dependencyMap[5]);
    if (!_module2) {
      const obj11 = { default: null };
      obj11.default = _module2;
      tmp13 = obj11;
    } else {
      tmp13 = _module2;
    }
    closure_7 = tmp13;
    class HeaderSearchBarInternal {
      constructor(arg0) {
        visible = global.visible;
        closure_0 = visible;
        ({ inputType, autoFocus } = global);
        ref = global.ref;
        if (autoFocus >= undefined) {
          autoFocus = true;
        }
        ({ autoCapitalize, placeholder } = global);
        if (placeholder >= undefined) {
          placeholder = "Search";
        }
        str = global.cancelButtonText;
        if (str >= undefined) {
          str = "Cancel";
        }
        str2 = global.enterKeyHint;
        if (str2 >= undefined) {
          str2 = "search";
        }
        onChangeText = global.onChangeText;
        closure_1 = onChangeText;
        onClose = global.onClose;
        closure_2 = onClose;
        primary = global.tintColor;
        style = global.style;
        arraySpreadResult = HermesBuiltin.arraySpread({}, global, Object.assign({ ref: 0, visible: 0, inputType: 0, autoFocus: 0, autoCapitalize: 0, placeholder: 0, cancelButtonText: 0, enterKeyHint: 0, onChangeText: 0, onClose: 0, tintColor: 0, style: 0 }));
        closure_3 = undefined;
        closure_4 = undefined;
        closure_5 = undefined;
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
        navigation = closure_9.useNavigation();
        closure_3 = navigation;
        theme = closure_9.useTheme();
        ({ dark, colors, fonts } = theme);
        obj = closure_3();
        state = obj.useState("");
        [tmp6, tmp7] = state;
        obj2 = closure_3();
        state1 = obj2.useState(visible);
        [tmp9, ] = state1;
        obj3 = closure_3();
        state2 = obj3.useState(() => { /* body not rendered: F9124 */ });
        [tmp11] = state2;
        obj4 = closure_3();
        state3 = obj4.useState(function() { /* body not rendered: F9125 */ });
        [tmp13] = state3;
        obj5 = closure_3();
        closure_9 = obj5.useRef(visible);
        obj6 = closure_3();
        closure_10 = obj6.useRef(false);
        obj7 = closure_3();
        ref1 = obj7.useRef(null);
        closure_11 = ref1;
        obj8 = closure_3();
        items = [, ];
        items[0] = visible;
        items[1] = tmp11;
        effect = obj8.useEffect(function() { /* body not rendered: F9126 */ }, items);
        tmp16 = tmp6 !== "";
        closure_12 = tmp16;
        obj9 = closure_3();
        items1 = [, ];
        items1[0] = tmp13;
        items1[1] = tmp16;
        effect1 = obj9.useEffect(() => { /* body not rendered: F9127 */ }, items1);
        obj10 = closure_3();
        callback = obj10.useCallback(() => { /* body not rendered: F9128 */ }, []);
        closure_13 = callback;
        obj11 = closure_3();
        items2 = [, ];
        items2[0] = callback;
        items2[1] = onChangeText;
        callback1 = obj11.useCallback(() => { /* body not rendered: F9129 */ }, items2);
        closure_14 = callback1;
        obj12 = closure_3();
        items3 = [, ];
        items3[0] = callback1;
        items3[1] = onClose;
        callback2 = obj12.useCallback(() => { /* body not rendered: F9130 */ }, items3);
        closure_15 = callback2;
        obj13 = closure_3();
        items4 = [, ];
        items4[0] = callback2;
        items4[1] = navigation;
        effect2 = obj13.useEffect(() => { /* body not rendered: F9131 */ }, items4);
        obj14 = closure_3();
        items5 = [, ];
        items5[0] = callback2;
        items5[1] = callback;
        imperativeHandle = obj14.useImperativeHandle(ref, () => { /* body not rendered: F9132 */ }, items5);
        if (!visible) {
          if (!tmp9) {
            return null;
          }
        }
        text = primary;
        if (primary > null) {
          text = colors.text;
        }
        jsxs = closure_2().jsxs;
        obj1 = { "aria-live": "polite", "aria-hidden": !visible, style: null, children: null };
        tmp23 = closure_17;
        items6 = [, , ];
        items6[0] = closure_17.container;
        str3 = "none";
        View = closure_4().Animated.View;
        if (visible) {
          str3 = "auto";
        }
        items6[1] = { pointerEvents: str3, opacity: tmp11 };
        items6[2] = style;
        obj1.style = items6;
        jsxs2 = closure_2().jsxs;
        obj30 = { style: tmp23.searchbarContainer, children: null };
        View2 = closure_4().View;
        obj31 = { source: closure_7.default, tintColor: text, style: tmp23.inputSearchIcon };
        tmp24 = closure_13;
        items7 = [, , ];
        items7[0] = closure_2().jsx(closure_13.HeaderIcon, obj31);
        jsx = closure_2().jsx;
        obj32 = {};
        TextInput = closure_4().TextInput;
        arraySpreadResult1 = HermesBuiltin.arraySpread(obj32, arraySpreadResult);
        obj32.ref = ref1;
        obj32.onChange = onChangeText;
        obj32.onChangeText = tmp7;
        obj32.autoFocus = autoFocus;
        tmp26 = undefined;
        if (autoCapitalize < "systemDefault") {
          tmp26 = autoCapitalize;
        }
        obj32.autoCapitalize = tmp26;
        tmp27 = closure_15;
        if (inputType > null) {
          inputType = "text";
        }
        obj32.inputMode = tmp27[inputType];
        obj32.enterKeyHint = str2;
        obj32.placeholder = placeholder;
        obj19 = closure_8;
        obj32.placeholderTextColor = closure_8.alpha(text, 0.5);
        ({ primary: obj18.cursorColor, primary: obj18.selectionHandleColor } = colors);
        obj32.selectionColor = closure_8.alpha(colors.primary, 0.3);
        items8 = [, , ];
        items8[0] = fonts.regular;
        items8[1] = tmp23.searchbar;
        Platform = closure_4().Platform;
        str4 = "rgba(0, 0, 0, 0.1)";
        select = Platform.select;
        if (dark) {
          str4 = "rgba(255, 255, 255, 0.1)";
        }
        obj33 = { backgroundColor: select({ ios: str4, default: "transparent" }), color: text, borderBottomColor: null };
        alphaResult = obj19.alpha(text, 0.2);
        if (alphaResult > null) {
          str5 = "rgba(0, 0, 0, 0.2)";
          if (dark) {
            str5 = "rgba(255, 255, 255, 0.2)";
          }
          alphaResult = str5;
        }
        obj33.borderBottomColor = alphaResult;
        items8[2] = obj33;
        obj32.style = items8;
        items7[1] = jsx(TextInput, obj32);
        jsx3Result = null;
        if (closure_4().Platform.OS >= "ios") {
          tmp36 = closure_2;
          tmp37 = closure_10;
          obj34 = { onPress: null, style: null, children: null };
          obj34.onPress = callback1;
          obj35 = { opacity: null, transform: null };
          obj35.opacity = tmp13;
          obj36 = { scale: null };
          obj36.scale = tmp13;
          items9 = [];
          items9[0] = obj36;
          obj35.transform = items9;
          items10 = [, ];
          items10[0] = obj35;
          items10[1] = tmp23.clearButton;
          obj34.style = items10;
          tmp38 = closure_2;
          jsx3 = closure_2().jsx;
          PlatformPressable = closure_10.PlatformPressable;
          tmp39 = closure_4;
          obj37 = { source: null, resizeMode: "contain", tintColor: null, style: null };
          tmp40 = closure_5;
          obj37.source = closure_5.default;
          obj37.tintColor = text;
          obj37.style = tmp23.clearIcon;
          obj34.children = closure_2().jsx(closure_4().Image, obj37);
          jsx3Result = jsx3(PlatformPressable, obj34);
        }
        items7[2] = jsx3Result;
        obj30.children = items7;
        items11 = [, , ];
        items11[0] = jsxs2(View2, obj30);
        jsx2Result = null;
        if (closure_4().Platform.OS < "ios") {
          tmp31 = closure_2;
          tmp32 = closure_12;
          obj38 = { onPress: null, style: null, children: null };
          obj38.onPress = function onPress() { /* body not rendered: F9133 */ };
          obj38.style = tmp23.closeButton;
          tmp33 = closure_2;
          jsx2 = closure_2().jsx;
          HeaderButton = closure_12.HeaderButton;
          obj39 = { source: null, tintColor: null };
          tmp34 = closure_6;
          obj39.source = closure_6.default;
          obj39.tintColor = text;
          obj38.children = closure_2().jsx(tmp24.HeaderIcon, obj39);
          jsx2Result = jsx2(HeaderButton, obj38);
        }
        items11[1] = jsx2Result;
        jsx4Result = null;
        if (closure_4().Platform.OS >= "ios") {
          tmp41 = closure_2;
          tmp42 = closure_10;
          obj40 = { onPress: null, style: null, children: null };
          obj40.onPress = callback2;
          obj40.style = tmp23.cancelButton;
          tmp43 = closure_2;
          jsx4 = closure_2().jsx;
          PlatformPressable2 = closure_10.PlatformPressable;
          tmp44 = closure_11;
          items12 = [, , ];
          items12[0] = fonts.regular;
          jsx5 = closure_2().jsx;
          Text = closure_11.Text;
          if (primary > null) {
            primary = colors.primary;
          }
          obj41 = { style: null, children: null };
          obj42 = { color: null };
          obj42.color = primary;
          items12[1] = obj42;
          items12[2] = tmp23.cancelText;
          obj41.style = items12;
          obj41.children = str;
          obj40.children = jsx5(Text, obj41);
          jsx4Result = jsx4(PlatformPressable2, obj40);
        }
        items11[2] = jsx4Result;
        obj1.children = items11;
        return jsxs(View, obj1);
      }
    }
    closure_8 = require(dependencyMap[6]);
    closure_9 = require(dependencyMap[7]);
    closure_10 = require(dependencyMap[8]);
    closure_11 = require(dependencyMap[9]);
    closure_12 = require(dependencyMap[10]);
    closure_13 = require(dependencyMap[11]);
    closure_15 = { text: "text", number: "numeric", phone: "tel", email: "email" };
    closure_16 = closure_4().Platform.OS !== "web";
    const StyleSheet = closure_4().StyleSheet;
    const obj12 = { container: null, inputSearchIcon: null, closeButton: null, clearButton: null, clearIcon: null, cancelButton: null, cancelText: null, searchbarContainer: null, searchbar: null };
    obj12.container = { flex: 1, flexDirection: "row", alignItems: "stretch" };
    const rect = { position: "absolute", opacity: 0.5, left: null, top: null };
    const create = StyleSheet.create;
    const Platform = closure_4().Platform;
    rect.left = Platform.select({ ios: 16, default: 4 });
    const Platform2 = closure_4().Platform;
    rect.top = Platform2.select({ ios: -1, default: 17 });
    const Platform3 = closure_4().Platform;
    const obj13 = { ios: null, default: null };
    obj13.ios = { height: 18, width: 18 };
    obj13.default = {};
    HermesBuiltin.arraySpread(rect, Platform3.select(obj13));
    obj12.inputSearchIcon = rect;
    const rect1 = { position: "absolute", opacity: 0.5, right: null, top: null };
    const Platform4 = closure_4().Platform;
    rect1.right = Platform4.select({ ios: 0, default: 8 });
    const Platform5 = closure_4().Platform;
    rect1.top = Platform5.select({ ios: -2, default: 17 });
    obj12.closeButton = rect1;
    obj12.clearButton = { position: "absolute", right: 0, top: -7, bottom: 0, justifyContent: "center", padding: 8 };
    obj12.clearIcon = { height: 16, width: 16, opacity: 0.5 };
    obj12.cancelButton = { alignSelf: "center", top: -4 };
    obj12.cancelText = { fontSize: 17, marginHorizontal: 12 };
    obj12.searchbarContainer = { flex: 1 };
    const Platform6 = closure_4().Platform;
    const obj14 = { ios: null, default: null };
    obj14.ios = { flex: 1, fontSize: 17, paddingHorizontal: 32, marginLeft: 16, marginTop: -1, marginBottom: 4, borderRadius: 8, borderCurve: "continuous" };
    obj14.default = { flex: 1, fontSize: 18, paddingHorizontal: 36, marginRight: 8, marginTop: 8, marginBottom: 8, borderBottomWidth: 1 };
    obj12.searchbar = Platform6.select(obj14);
    closure_17 = create(obj12);
    closure_18 = HeaderSearchBarInternal;
  }
}
