module.exports = function f913(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _jsxruntime() { /* body not rendered: F6305 */ };
  closure_3 = function _react() { /* body not rendered: F6306 */ };
  closure_4 = function _reactnative() { /* body not rendered: F6307 */ };
  closure_5 = function _reactnativesafeareacontext() { /* body not rendered: F6308 */ };
  closure_8 = function ToastWrapper() { /* body not rendered: F6309 */ };
  closure_9 = function Toast() { /* body not rendered: F6310 */ };
  const obj = {};
  Object.defineProperty(obj, "CODE_FONT", { get: function CODE_FONT() { /* body not rendered: F6311 */ }, set: undefined });
  Object.defineProperty(obj, "Toast", { get: function Toast() { /* body not rendered: F6312 */ }, set: undefined });
  Object.defineProperty(obj, "ToastWrapper", { get: function ToastWrapper() { /* body not rendered: F6313 */ }, set: undefined });
  for (const key10025 in obj) {
    let tmp3 = key10025;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10025).get;
    let definePropertyResult1 = defineProperty(exports, key10025, obj1);
    continue;
  }
  closure_6 = require(912);
  const Platform = closure_4().Platform;
  const selectResult = Platform.select({ default: "Courier", ios: "Courier New", android: "monospace" });
  closure_7 = selectResult;
  const StyleSheet = closure_4().StyleSheet;
  const obj4 = { container: { backgroundColor: "transparent", flex: 1 }, icon: { width: 20, height: 20, resizeMode: "contain" }, toast: { alignItems: "center", borderWidth: 1, borderColor: "rgba(255,255,255,0.2)", flexDirection: "row", bottom: 8, left: 8, paddingVertical: 8, paddingHorizontal: 12, borderRadius: 4, backgroundColor: "black" }, text: { color: "white", fontSize: 16 }, filename: { fontFamily: selectResult, opacity: 0.8, color: "white", fontSize: 12 }, code: { fontFamily: selectResult } };
  closure_10 = StyleSheet.create(obj4);
}
