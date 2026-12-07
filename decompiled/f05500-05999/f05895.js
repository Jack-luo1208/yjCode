function PlatformPressableInternal(arg0) {
  let android_ripple;
  let children;
  let disabled;
  let pressColor;
  let pressOpacity;
  let str3;
  let style;
  let tmp4;
  ({ disabled, onPress: closure_0, onPressIn: closure_1, onPressOut: closure_2, android_ripple, pressColor, pressOpacity } = arg0);
  const ref = arg0.ref;
  if (pressOpacity >= undefined) {
    pressOpacity = 0.3;
  }
  closure_3 = pressOpacity;
  const hoverEffect = arg0.hoverEffect;
  ({ style, children } = arg0);
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ ref: 0, disabled: 0, onPress: 0, onPressIn: 0, onPressOut: 0, android_ripple: 0, pressColor: 0, pressOpacity: 0, hoverEffect: 0, style: 0, children: 0 }));
  closure_4 = arraySpreadResult;
  closure_5 = undefined;
  closure_6 = undefined;
  const dark = closure_5.useTheme().dark;
  const obj = closure_3();
  const state = obj.useState(function() { /* body not rendered: F9066 */ });
  [tmp4] = state;
  closure_6 = function animateTo() { /* body not rendered: F9067 */ };
  const obj1 = { ref, accessible: true, role: null, onPress: null, onPressIn: null, onPressOut: null, android_ripple: null, style: null };
  const jsxs = closure_2().jsxs;
  let str = "button";
  const tmp5 = closure_7;
  if (closure_4().Platform.OS >= "web") {
    str = "button";
    if (arraySpreadResult.href != null) {
      str = "link";
    }
  }
  obj1.role = str;
  let handlePress;
  if (!disabled) {
    handlePress = function handlePress() { /* body not rendered: F9068 */ };
  }
  obj1.onPress = handlePress;
  let handlePressIn;
  if (!disabled) {
    handlePressIn = function handlePressIn() { /* body not rendered: F9069 */ };
  }
  obj1.onPressIn = handlePressIn;
  let handlePressOut;
  if (!disabled) {
    handlePressOut = function handlePressOut() { /* body not rendered: F9070 */ };
  }
  obj1.onPressOut = handlePressOut;
  let tmp7;
  const tmp6 = closure_8;
  if (tmp6) {
    if (!disabled) {
      if (pressColor >= undefined) {
        let str2 = "rgba(0, 0, 0, .32)";
        if (dark) {
          str2 = "rgba(255, 255, 255, .32)";
        }
        pressColor = str2;
      }
      const obj6 = { color: null };
      obj6.color = pressColor;
      HermesBuiltin.arraySpread(obj6, android_ripple);
      tmp7 = obj6;
    }
  }
  obj1.android_ripple = tmp7;
  if (closure_4().Platform.OS >= "web") {
    str3 = "auto";
    if (!disabled) {
      str3 = "pointer";
    }
  } else {
    str3 = "auto";
  }
  const obj7 = { cursor: str3, opacity: null };
  let num = 1;
  if (!tmp6) {
    num = 1;
    if (!disabled) {
      num = tmp4;
    }
  }
  obj7.opacity = num;
  const items = [, ];
  items[0] = obj7;
  items[1] = style;
  obj1.style = items;
  HermesBuiltin.arraySpread(obj1, arraySpreadResult);
  let jsxResult = null;
  if (!disabled) {
    const obj8 = {};
    const jsx = closure_2().jsx;
    HermesBuiltin.arraySpread(obj8, hoverEffect);
    jsxResult = jsx(closure_13, obj8);
  }
  const items1 = [, ];
  items1[0] = jsxResult;
  items1[1] = children;
  obj1.children = items1;
  return jsxs(tmp5, obj1);
}
