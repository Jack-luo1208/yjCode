module.exports = function f839(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  const obj = { enumerable: true, get() {

  return closure_5;

} };
  Object.defineProperty(exports, "HeaderButton", obj);
  closure_4 = require(821);
  closure_5 = function HeaderButtonInternal() {
  var arg0;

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
  const obj = { ref, disabled, href, "aria-label": accessibilityLabel, testID, onPress, pressColor, pressOpacity, android_ripple: closure_6, style: null, hitSlop: null, children: null };
  const items = [, , ];
  items[0] = closure_7.container;
  const jsx = closure_2().jsx;
  const PlatformPressable = closure_4.PlatformPressable;
  if (disabled) {
    disabled = closure_7.disabled;
  }
  items[1] = disabled;
  items[2] = style;
  obj.style = items;
  const Platform = closure_3().Platform;
  const obj1 = { ios: "type", default: "mark" };
  obj1.default = { top: 16, right: 16, bottom: 16, left: 16 };
  obj.hitSlop = Platform.select(obj1);
  obj.children = children;
  return jsx(PlatformPressable, obj);

};
  let tmp3 = closure_3().Platform.OS === "android";
  if (tmp3) {
    tmp3 = closure_3().Platform.Version >= 23;
  }
  closure_6 = { borderless: true, foreground: tmp3, radius: 20 };
  const StyleSheet = closure_3().StyleSheet;
  closure_7 = StyleSheet.create({ container: { flexDirection: "row", alignItems: "center", paddingHorizontal: 8, borderRadius: 10, borderCurve: "continuous" }, disabled: { opacity: 0.5 } });
}
