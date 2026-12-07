module.exports = function f853(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_5 = function MissingIcon() {
  var arg0;

  let color;
  let size;
  let style;
  ({ color, size, style } = arg0);
  const obj = { style: null, children: "\u23F7" };
  const items = [, , ];
  items[0] = closure_6.icon;
  items[1] = { color, fontSize: size };
  items[2] = style;
  obj.style = items;
  return closure_2().jsx(closure_4.Text, obj);

};
  const obj = { enumerable: true, get() {

  return closure_5;

} };
  Object.defineProperty(exports, "MissingIcon", obj);
  closure_4 = require(822);
  const StyleSheet = closure_3().StyleSheet;
  closure_6 = StyleSheet.create({ icon: { backgroundColor: "transparent" } });
}
