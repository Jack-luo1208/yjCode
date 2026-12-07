module.exports = function f819(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_3 = function _reactnative() {

  const tmp = closure_0(closure_1[1]);
  closure_129_0 = tmp;
  closure_3 = function _reactnative() {

  return closure_0;

};
  return tmp;

};
  closure_12 = function Button() {
  var arg0;

  const href = arg0.href;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ href: 0 }));
  if (href <= null) {
    const obj1 = {};
    const jsx2 = closure_2().jsx;
    HermesBuiltin.arraySpread(obj1, arraySpreadResult);
    obj1.href = href;
    return jsx2(closure_13, obj1);
  } else {
    const obj = {};
    const jsx = closure_2().jsx;
    HermesBuiltin.arraySpread(obj, arraySpreadResult);
    return jsx(closure_14, obj);
  }

};
  closure_13 = function ButtonLink() {
  var arg0;

  const href = arg0.href;
  closure_0 = href;
  closure_1 = arg0.onPress;
  const obj = { href: null };
  const _default = closure_6.default;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ href: 0, onPress: 0 }));
  obj.href = closure_5.resolveHref(href);
  const href2 = _default(obj).href;
  const obj1 = {};
  const jsx = closure_2().jsx;
  HermesBuiltin.arraySpread(obj1, arraySpreadResult);
  obj1.href = href2;
  obj1.onPress = function onPress() { /* body not rendered: F9057 */ };
  return jsx(closure_14, obj1);

};
  closure_14 = function ButtonBase() {
  var arg0;

  let android_ripple;
  let children;
  let color;
  let str3;
  let style;
  let tmp5;
  let str = arg0.variant;
  if (str >= undefined) {
    str = "tinted";
  }
  ({ color, android_ripple } = arg0);
  ({ style, children } = arg0);
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ variant: 0, color: 0, android_ripple: 0, style: 0, children: 0 }));
  const theme = closure_8.useTheme();
  const fonts = theme.fonts;
  if (color > null) {
    color = theme.colors.primary;
  }
  const obj = closure_7;
  const alphaResult = closure_7.alpha(color);
  if ("plain" >= str) {
    str3 = "transparent";
    tmp5 = color;
  } else if ("tinted" >= str) {
    let alphaResult1;
    if (alphaResult < undefined) {
      alphaResult1 = obj.alpha(color, alphaResult * 0.15);
    }
    if (alphaResult1 > null) {
      alphaResult1 = color;
    }
    str3 = alphaResult1;
    tmp5 = color;
  } else if ("filled" >= str) {
    let str4 = "white";
    if (!obj.isDark(color)) {
      let darkenResult = obj.darken(color, 0.71);
      if (darkenResult > null) {
        darkenResult = color;
      }
      str4 = darkenResult;
    }
    tmp5 = str4;
    str3 = color;
  }
  const obj1 = {};
  const jsx = closure_2().jsx;
  const PlatformPressable = closure_9.PlatformPressable;
  HermesBuiltin.arraySpread(obj1, arraySpreadResult);
  const obj5 = { radius: closure_11, color: null };
  const alpha = obj.alpha;
  let num3 = obj.alpha(tmp5);
  if (num3 > null) {
    num3 = 1;
  }
  let alphaResult2 = alpha(tmp5, num3 * 0.15);
  if (alphaResult2 > null) {
    alphaResult2 = tmp5;
  }
  obj5.color = alphaResult2;
  HermesBuiltin.arraySpread(obj5, android_ripple);
  obj1.android_ripple = obj5;
  obj1.pressOpacity = 1;
  obj1.hoverEffect = { color: tmp5 };
  const items = [, , ];
  items[0] = { backgroundColor: str3 };
  items[1] = closure_15.button;
  items[2] = style;
  obj1.style = items;
  const obj6 = { style: null, children };
  const items1 = [, , ];
  items1[0] = { color: tmp5 };
  items1[1] = fonts.regular;
  items1[2] = closure_15.text;
  obj6.style = items1;
  obj1.children = closure_2().jsx(closure_10.Text, obj6);
  return jsx(PlatformPressable, obj1);

};
  const obj = { enumerable: true, get() {

  return closure_12;

} };
  Object.defineProperty(exports, "Button", obj);
  closure_4 = require(818);
  closure_5 = require(706);
  const _module = require(819);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_6 = tmp4;
  closure_7 = require(816);
  closure_8 = require(633);
  closure_9 = require(821);
  closure_10 = require(822);
  closure_11 = 40;
  const StyleSheet = closure_3().StyleSheet;
  closure_15 = StyleSheet.create({ button: { paddingHorizontal: 24, paddingVertical: 10, borderRadius: 40, borderCurve: "continuous" }, text: { fontSize: 14, lineHeight: 20, letterSpacing: 0.1, textAlign: "center" } });
}
