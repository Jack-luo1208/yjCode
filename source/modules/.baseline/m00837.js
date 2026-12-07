module.exports = function f839(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _jsxruntime() { /* body not rendered: F5960 */ };
  closure_3 = function _reactnative() { /* body not rendered: F5961 */ };
  const obj = { enumerable: true, get() { /* body not rendered: F5963 */ } };
  Object.defineProperty(exports, "HeaderButton", obj);
  closure_4 = require(821);
  closure_5 = function HeaderButtonInternal() { /* body not rendered: F5962 */ };
  let tmp3 = closure_3().Platform.OS === "android";
  if (tmp3) {
    tmp3 = closure_3().Platform.Version >= 23;
  }
  closure_6 = { borderless: true, foreground: tmp3, radius: 20 };
  const StyleSheet = closure_3().StyleSheet;
  closure_7 = StyleSheet.create({ container: { flexDirection: "row", alignItems: "center", paddingHorizontal: 8, borderRadius: 10, borderCurve: "continuous" }, disabled: { opacity: 0.5 } });
}
