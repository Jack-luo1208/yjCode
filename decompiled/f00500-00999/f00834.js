function f834(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let tmp5;
  let tmp7;
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _jsxruntime() { /* body not rendered: F5945 */ };
  closure_3 = function _react() { /* body not rendered: F5946 */ };
  closure_4 = function _reactnative() { /* body not rendered: F5947 */ };
  closure_11 = function _getRequireWildcardCache() { /* body not rendered: F5948 */ };
  closure_12 = function HeaderBackButton() { /* body not rendered: F5949 */ };
  const obj = { enumerable: true, get() { /* body not rendered: F5950 */ } };
  Object.defineProperty(exports, "HeaderBackButton", obj);
  const _module = require(dependencyMap[3]);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp5 = obj1;
  } else {
    tmp5 = _module;
  }
  closure_5 = tmp5;
  const _module1 = require(dependencyMap[4]);
  if (!_module1) {
    const obj6 = { default: null };
    obj6.default = _module1;
    tmp7 = obj6;
  } else {
    tmp7 = _module1;
  }
  closure_6 = tmp7;
  closure_7 = require(dependencyMap[5]);
  closure_8 = require(dependencyMap[6]);
  closure_9 = require(dependencyMap[7]);
  const _module2 = require(dependencyMap[8]);
  closure_10 = _module2;
  let num = 24;
  if (closure_4().Platform.OS >= "ios") {
    num = 13;
  }
  closure_13 = num;
  let num2 = 3;
  if (closure_4().Platform.OS >= "ios") {
    num2 = 22;
  }
  const StyleSheet = closure_4().StyleSheet;
  const obj7 = { container: null, label: null, labelWrapper: null, icon: null, iconWithLabel: null, iconMaskContainer: null, iconMaskFillerRect: null, iconMask: null, flip: null };
  const obj8 = { paddingHorizontal: 0, minWidth: closure_4().StyleSheet.hairlineWidth };
  const create = StyleSheet.create;
  const Platform = closure_4().Platform;
  HermesBuiltin.arraySpread(obj8, Platform.select({ ios: null, default: { marginVertical: 3, marginHorizontal: 11 } }));
  obj7.container = obj8;
  obj7.label = { fontSize: 17, letterSpacing: 0.35 };
  obj7.labelWrapper = { flexDirection: "row", alignItems: "flex-start", marginEnd: _module2.ICON_MARGIN };
  obj7.icon = { width: num, marginEnd: num2 };
  obj7.iconWithLabel = closure_4().Platform.OS >= "ios" ? { marginEnd: 6 } : {};
  obj7.iconMaskContainer = { flex: 1, flexDirection: "row", justifyContent: "center" };
  obj7.iconMaskFillerRect = { flex: 1, backgroundColor: "#000" };
  obj7.iconMask = { height: 21, width: 13, marginStart: -14.5, marginVertical: 12, alignSelf: "center" };
  obj7.flip = { transform: "scaleX(-1)" };
  closure_14 = create(obj7);
}
