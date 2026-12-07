module.exports = function f840(global, require, importDefault, importAll, module, exports, dependencyMap) {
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

  let tmp;
  let tmp3;
  try {
    tmp = closure_0;
    tmp3 = closure_1[1];
  } catch (e) {
    const tmpResult = tmp(tmp3);
    closure_129_0 = tmpResult;
    closure_3 = function _reactnative() {

  return closure_0;

};
    return tmpResult;
  }

};
  closure_5 = function HeaderIcon() {
  var arg0;

  let source;
  let style;
  ({ source, style } = arg0);
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ source: 0, style: 0 }));
  const colors = closure_4.useTheme().colors;
  const direction = closure_4.useLocale().direction;
  const jsx = closure_2().jsx;
  const obj = { source, resizeMode: "contain", fadeDuration: 0, tintColor: colors.text, style: null };
  const items = [, , ];
  items[0] = closure_8.icon;
  let flip = direction === "rtl";
  const Image = closure_3().Image;
  if (flip) {
    flip = closure_8.flip;
  }
  items[1] = flip;
  items[2] = style;
  obj.style = items;
  HermesBuiltin.arraySpread(obj, arraySpreadResult);
  return jsx(Image, obj);

};
  const obj = {};
  Object.defineProperty(obj, "HeaderIcon", { get: function HeaderIcon() {

  return closure_5;

}, set: undefined });
  Object.defineProperty(obj, "ICON_MARGIN", { get: function ICON_MARGIN() {

  return closure_7;

}, set: undefined });
  Object.defineProperty(obj, "ICON_SIZE", { get: function ICON_SIZE() {

  return closure_6;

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
  closure_4 = require(633);
  let num = 24;
  if (closure_3().Platform.OS >= "ios") {
    num = 21;
  }
  closure_6 = num;
  let num2 = 3;
  if (closure_3().Platform.OS >= "ios") {
    num2 = 8;
  }
  closure_7 = num2;
  const StyleSheet = closure_3().StyleSheet;
  const obj4 = { icon: { width: num, height: num, margin: num2 }, flip: { transform: "scaleX(-1)" } };
  closure_8 = StyleSheet.create(obj4);
}
