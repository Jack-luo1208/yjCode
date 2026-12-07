module.exports = function f851(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_5 = function Label() {
  var arg0;

  const tintColor = arg0.tintColor;
  const style = arg0.style;
  const obj = { numberOfLines: 1 };
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ tintColor: 0, style: 0 }));
  const jsx = closure_2().jsx;
  const Text = closure_4.Text;
  HermesBuiltin.arraySpread(obj, arraySpreadResult);
  const items = [, , ];
  items[0] = closure_6.label;
  let tmp4 = tintColor != null;
  if (tmp4) {
    const obj1 = { color: null };
    obj1.color = tintColor;
    tmp4 = obj1;
  }
  items[1] = tmp4;
  items[2] = style;
  obj.style = items;
  return jsx(Text, obj);

};
  const obj = { enumerable: true, get() {

  return closure_5;

} };
  Object.defineProperty(exports, "Label", obj);
  closure_4 = require(822);
  const StyleSheet = closure_3().StyleSheet;
  closure_6 = StyleSheet.create({ label: { textAlign: "center", backgroundColor: "transparent" } });
}
