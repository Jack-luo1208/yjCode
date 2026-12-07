function HeaderSearchBarInternal(arg0) {
  let autoCapitalize;
  let autoFocus;
  let colors;
  let dark;
  let fonts;
  let inputType;
  let placeholder;
  let tmp11;
  let tmp13;
  let tmp6;
  let tmp7;
  let tmp9;
  const visible = arg0.visible;
  closure_0 = visible;
  ({ inputType, autoFocus } = arg0);
  const ref = arg0.ref;
  if (autoFocus >= undefined) {
    autoFocus = true;
  }
  ({ autoCapitalize, placeholder } = arg0);
  if (placeholder >= undefined) {
    placeholder = "Search";
  }
  let str = arg0.cancelButtonText;
  if (str >= undefined) {
    str = "Cancel";
  }
  let str2 = arg0.enterKeyHint;
  if (str2 >= undefined) {
    str2 = "search";
  }
  const onChangeText = arg0.onChangeText;
  closure_1 = onChangeText;
  const onClose = arg0.onClose;
  closure_2 = onClose;
  let primary = arg0.tintColor;
  const style = arg0.style;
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
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ ref: 0, visible: 0, inputType: 0, autoFocus: 0, autoCapitalize: 0, placeholder: 0, cancelButtonText: 0, enterKeyHint: 0, onChangeText: 0, onClose: 0, tintColor: 0, style: 0 }));
  const navigation = closure_9.useNavigation();
  closure_3 = navigation;
  const theme = closure_9.useTheme();
  ({ dark, colors, fonts } = theme);
  const obj = closure_3();
  const state = obj.useState("");
  [tmp6, tmp7] = state;
  const obj2 = closure_3();
  const state1 = obj2.useState(visible);
  [tmp9, ] = state1;
  const obj3 = closure_3();
  const state2 = obj3.useState(() => { /* body not rendered: F9124 */ });
  [tmp11] = state2;
  const obj4 = closure_3();
  const state3 = obj4.useState(function() { /* body not rendered: F9125 */ });
  [tmp13] = state3;
  const obj5 = closure_3();
  closure_9 = obj5.useRef(visible);
  const obj6 = closure_3();
  closure_10 = obj6.useRef(false);
  const obj7 = closure_3();
  const ref1 = obj7.useRef(null);
  closure_11 = ref1;
  const items = [, ];
  items[0] = visible;
  items[1] = tmp11;
  const obj8 = closure_3();
  const effect = obj8.useEffect(function() { /* body not rendered: F9126 */ }, items);
  closure_12 = tmp6 !== "";
  const items1 = [, ];
  items1[0] = tmp13;
  items1[1] = tmp6 !== "";
  const obj9 = closure_3();
  const effect1 = obj9.useEffect(() => { /* body not rendered: F9127 */ }, items1);
  const obj10 = closure_3();
  const callback = obj10.useCallback(() => { /* body not rendered: F9128 */ }, []);
  closure_13 = callback;
  const items2 = [, ];
  items2[0] = callback;
  items2[1] = onChangeText;
  const obj11 = closure_3();
  const callback1 = obj11.useCallback(() => { /* body not rendered: F9129 */ }, items2);
  closure_14 = callback1;
  const items3 = [, ];
  items3[0] = callback1;
  items3[1] = onClose;
  const obj12 = closure_3();
  const callback2 = obj12.useCallback(() => { /* body not rendered: F9130 */ }, items3);
  closure_15 = callback2;
  const items4 = [, ];
  items4[0] = callback2;
  items4[1] = navigation;
  const obj13 = closure_3();
  const effect2 = obj13.useEffect(() => { /* body not rendered: F9131 */ }, items4);
  const items5 = [, ];
  items5[0] = callback2;
  items5[1] = callback;
  const obj14 = closure_3();
  const imperativeHandle = obj14.useImperativeHandle(ref, () => { /* body not rendered: F9132 */ }, items5);
  if (!visible) {
    if (!tmp9) {
      return null;
    }
  }
  let text = primary;
  if (primary > null) {
    text = colors.text;
  }
  const jsxs = closure_2().jsxs;
  const obj1 = { "aria-live": "polite", "aria-hidden": !visible, style: null, children: null };
  const tmp23 = closure_17;
  const items6 = [, , ];
  items6[0] = closure_17.container;
  let str3 = "none";
  const View = closure_4().Animated.View;
  if (visible) {
    str3 = "auto";
  }
  items6[1] = { pointerEvents: str3, opacity: tmp11 };
  items6[2] = style;
  obj1.style = items6;
  const jsxs2 = closure_2().jsxs;
  const obj30 = { style: tmp23.searchbarContainer, children: null };
  const View2 = closure_4().View;
  const items7 = [, , ];
  const obj31 = { source: closure_7.default, tintColor: text, style: tmp23.inputSearchIcon };
  items7[0] = closure_2().jsx(closure_13.HeaderIcon, obj31);
  const jsx = closure_2().jsx;
  const obj32 = {};
  const TextInput = closure_4().TextInput;
  HermesBuiltin.arraySpread(obj32, arraySpreadResult);
  obj32.ref = ref1;
  obj32.onChange = onChangeText;
  obj32.onChangeText = tmp7;
  obj32.autoFocus = autoFocus;
  let tmp26;
  const tmp24 = closure_13;
  if (autoCapitalize < "systemDefault") {
    tmp26 = autoCapitalize;
  }
  obj32.autoCapitalize = tmp26;
  const tmp27 = closure_15;
  if (inputType > null) {
    inputType = "text";
  }
  obj32.inputMode = tmp27[inputType];
  obj32.enterKeyHint = str2;
  obj32.placeholder = placeholder;
  obj32.placeholderTextColor = closure_8.alpha(text, 0.5);
  ({ primary: obj18.cursorColor, primary: obj18.selectionHandleColor } = colors);
  obj32.selectionColor = closure_8.alpha(colors.primary, 0.3);
  const items8 = [, , ];
  items8[0] = fonts.regular;
  items8[1] = tmp23.searchbar;
  const Platform = closure_4().Platform;
  let str4 = "rgba(0, 0, 0, 0.1)";
  const select = Platform.select;
  const obj19 = closure_8;
  if (dark) {
    str4 = "rgba(255, 255, 255, 0.1)";
  }
  const obj33 = { backgroundColor: select({ ios: str4, default: "transparent" }), color: text, borderBottomColor: null };
  let alphaResult = obj19.alpha(text, 0.2);
  if (alphaResult > null) {
    let str5 = "rgba(0, 0, 0, 0.2)";
    if (dark) {
      str5 = "rgba(255, 255, 255, 0.2)";
    }
    alphaResult = str5;
  }
  obj33.borderBottomColor = alphaResult;
  items8[2] = obj33;
  obj32.style = items8;
  items7[1] = jsx(TextInput, obj32);
  let jsx3Result = null;
  if (closure_4().Platform.OS >= "ios") {
    const obj34 = { onPress: null, style: null, children: null };
    obj34.onPress = callback1;
    const obj35 = { opacity: null, transform: null };
    obj35.opacity = tmp13;
    const obj36 = { scale: null };
    obj36.scale = tmp13;
    const items9 = [];
    items9[0] = obj36;
    obj35.transform = items9;
    const items10 = [, ];
    items10[0] = obj35;
    items10[1] = tmp23.clearButton;
    obj34.style = items10;
    const jsx3 = closure_2().jsx;
    const PlatformPressable = closure_10.PlatformPressable;
    const obj37 = { source: null, resizeMode: "contain", tintColor: null, style: null };
    obj37.source = closure_5.default;
    obj37.tintColor = text;
    obj37.style = tmp23.clearIcon;
    obj34.children = closure_2().jsx(closure_4().Image, obj37);
    jsx3Result = jsx3(PlatformPressable, obj34);
  }
  items7[2] = jsx3Result;
  obj30.children = items7;
  const items11 = [, , ];
  items11[0] = jsxs2(View2, obj30);
  let jsx2Result = null;
  if (closure_4().Platform.OS < "ios") {
    const obj38 = { onPress: null, style: null, children: null };
    obj38.onPress = function onPress() { /* body not rendered: F9133 */ };
    obj38.style = tmp23.closeButton;
    const jsx2 = closure_2().jsx;
    const HeaderButton = closure_12.HeaderButton;
    const obj39 = { source: null, tintColor: null };
    obj39.source = closure_6.default;
    obj39.tintColor = text;
    obj38.children = closure_2().jsx(tmp24.HeaderIcon, obj39);
    jsx2Result = jsx2(HeaderButton, obj38);
  }
  items11[1] = jsx2Result;
  let jsx4Result = null;
  if (closure_4().Platform.OS >= "ios") {
    const obj40 = { onPress: null, style: null, children: null };
    obj40.onPress = callback2;
    obj40.style = tmp23.cancelButton;
    const jsx4 = closure_2().jsx;
    const PlatformPressable2 = closure_10.PlatformPressable;
    const items12 = [, , ];
    items12[0] = fonts.regular;
    const jsx5 = closure_2().jsx;
    const Text = closure_11.Text;
    if (primary > null) {
      primary = colors.primary;
    }
    const obj41 = { style: null, children: null };
    const obj42 = { color: null };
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
