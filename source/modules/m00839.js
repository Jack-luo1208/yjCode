module.exports = function f841(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    closure_0 = require;
    closure_1 = dependencyMap;
  } catch (e) {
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
    closure_5 = function HeaderBackground() {
  var arg0;

  const style = arg0.style;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ style: 0 }));
  const theme = closure_4.useTheme();
  const colors = theme.colors;
  const dark = theme.dark;
  const jsx = closure_2().jsx;
  const items = [, , ];
  items[0] = closure_6.container;
  const obj = { backgroundColor: colors.card, borderBottomColor: colors.border };
  const View = closure_3().Animated.View;
  let tmp4 = closure_3().Platform.OS === "ios";
  if (tmp4) {
    let str = "rgba(0, 0, 0, 1)";
    if (dark) {
      str = "rgba(255, 255, 255, 0.45)";
    }
    const obj1 = { shadowColor: null };
    obj1.shadowColor = str;
    tmp4 = obj1;
  }
  const obj4 = { style: null };
  HermesBuiltin.arraySpread(obj, tmp4);
  items[1] = obj;
  items[2] = style;
  obj4.style = items;
  HermesBuiltin.arraySpread(obj4, arraySpreadResult);
  return jsx(View, obj4);

};
    const _Object = Object;
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_5;

};
    Object.defineProperty(exports, "HeaderBackground", obj);
    closure_4 = require(633);
    const StyleSheet = closure_3().StyleSheet;
    const obj1 = { container: null };
    const obj8 = { flex: 1 };
    const create = StyleSheet.create;
    const Platform = closure_3().Platform;
    const obj9 = { android: null, ios: null, default: null };
    obj9.android = { elevation: 4 };
    const obj10 = { shadowOpacity: 0.3, shadowRadius: 0, shadowOffset: null };
    const size = { width: 0, height: null };
    const select = Platform.select;
    size.height = closure_3().StyleSheet.hairlineWidth;
    obj10.shadowOffset = size;
    obj9.ios = obj10;
    const obj11 = { borderBottomWidth: null };
    obj11.borderBottomWidth = closure_3().StyleSheet.hairlineWidth;
    obj9.default = obj11;
    HermesBuiltin.arraySpread(obj8, select(obj9));
    obj1.container = obj8;
    closure_6 = create(obj1);
  }
}
