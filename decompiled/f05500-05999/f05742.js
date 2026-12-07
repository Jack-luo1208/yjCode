function SearchBar(arg0) {
  let hideNavigationBar;
  let obscureBackground;
  let onBlur;
  let onCancelButtonPress;
  let onChangeText;
  let onFocus;
  let onSearchButtonPress;
  let ref;
  const _default = closure_0.default;
  const ref1 = _default.useRef(null);
  closure_0 = ref1;
  const _default2 = closure_0.default;
  const imperativeHandle = _default2.useImperativeHandle(arg0.ref, function() { /* body not rendered: F9023 */ });
  const items = [];
  const _default3 = closure_0.default;
  items[0] = ref1;
  closure_1 = _default3.useCallback(() => { /* body not rendered: F9024 */ }, items);
  const obj = closure_1;
  if (closure_1.isSearchBarAvailableForCurrentPlatform) {
    ({ ref, obscureBackground, hideNavigationBar, onFocus, onBlur, onSearchButtonPress, onCancelButtonPress, onChangeText } = arg0);
    const obj4 = { ref: null };
    const obj1 = {};
    obj4.ref = ref1;
    const jsx = closure_5.jsx;
    const _default4 = closure_4.default;
    HermesBuiltin.arraySpread(obj4, HermesBuiltin.arraySpread(obj1, arg0, Object.assign({ obscureBackground: 0, hideNavigationBar: 0, onFocus: 0, onBlur: 0, onSearchButtonPress: 0, onCancelButtonPress: 0, onChangeText: 0, ref: 0 })));
    obj4.obscureBackground = obj.parseBooleanToOptionalBooleanNativeProp(obscureBackground);
    obj4.hideNavigationBar = obj.parseBooleanToOptionalBooleanNativeProp(hideNavigationBar);
    obj4.onSearchFocus = onFocus;
    obj4.onSearchBlur = onBlur;
    obj4.onSearchButtonPress = onSearchButtonPress;
    obj4.onCancelButtonPress = onCancelButtonPress;
    obj4.onChangeText = onChangeText;
    return jsx(_default4, obj4);
  } else {
    const _console = console;
    console.warn("Importing SearchBar is only valid on iOS and Android devices.");
    return closure_2.View;
  }
}
