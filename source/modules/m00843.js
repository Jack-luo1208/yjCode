module.exports = function f845(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_5 = function HeaderTitle() {
  var arg0;

  let text = arg0.tintColor;
  const style = arg0.style;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ tintColor: 0, style: 0 }));
  const theme = closure_4.useTheme();
  const fonts = theme.fonts;
  const colors = theme.colors;
  const jsx = closure_2().jsx;
  const obj = { role: "heading", "aria-level": "1", numberOfLines: 1 };
  const Text = closure_3().Animated.Text;
  HermesBuiltin.arraySpread(obj, arraySpreadResult);
  if (text >= undefined) {
    text = colors.text;
  }
  const items = [, , , ];
  items[0] = { color: text };
  const Platform = closure_3().Platform;
  const obj1 = { ios: fonts.bold, default: fonts.medium };
  items[1] = Platform.select(obj1);
  items[2] = closure_6.title;
  items[3] = style;
  obj.style = items;
  return jsx(Text, obj);

};
  const obj = { enumerable: true, get() {

  return closure_5;

} };
  Object.defineProperty(exports, "HeaderTitle", obj);
  closure_4 = require(633);
  const StyleSheet = closure_3().StyleSheet;
  const obj1 = { title: null };
  const create = StyleSheet.create;
  const Platform = closure_3().Platform;
  obj1.title = Platform.select({ ios: { fontSize: 17 }, android: { fontSize: 20 }, default: { fontSize: 18 } });
  closure_6 = create(obj1);
}
