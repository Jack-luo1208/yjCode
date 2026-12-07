module.exports = function f840(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _jsxruntime() { /* body not rendered: F5964 */ };
  closure_3 = function _reactnative() { /* body not rendered: F5965 */ };
  closure_5 = function HeaderIcon() { /* body not rendered: F5966 */ };
  const obj = {};
  Object.defineProperty(obj, "HeaderIcon", { get: function HeaderIcon() { /* body not rendered: F5967 */ }, set: undefined });
  Object.defineProperty(obj, "ICON_MARGIN", { get: function ICON_MARGIN() { /* body not rendered: F5968 */ }, set: undefined });
  Object.defineProperty(obj, "ICON_SIZE", { get: function ICON_SIZE() { /* body not rendered: F5969 */ }, set: undefined });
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
