function HeaderButtonInternal(arg0) {
  let accessibilityLabel;
  let children;
  let href;
  let onPress;
  let pressColor;
  let pressOpacity;
  let ref;
  let style;
  let testID;
  let disabled = arg0.disabled;
  ({ ref, onPress, pressColor, pressOpacity, accessibilityLabel, testID, style, href, children } = arg0);
  const obj = { ref, disabled, href, "aria-label": accessibilityLabel, testID, onPress, pressColor, pressOpacity, android_ripple: closure_1_6, style: null, hitSlop: null, children: null };
  const items = [, , ];
  items[0] = closure_1_7.container;
  const jsx = closure_1_2().jsx;
  const PlatformPressable = closure_1_4.PlatformPressable;
  if (disabled) {
    disabled = closure_1_7.disabled;
  }
  items[1] = disabled;
  items[2] = style;
  obj.style = items;
  const Platform = closure_1_3().Platform;
  const obj1 = { ios: "type", default: "mark" };
  obj1.default = { top: 16, right: 16, bottom: 16, left: 16 };
  obj.hitSlop = Platform.select(obj1);
  obj.children = children;
  return jsx(PlatformPressable, obj);
}
