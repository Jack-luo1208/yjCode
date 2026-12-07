function f921(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _jsxruntime() { /* body not rendered: F6354 */ };
  closure_3 = function _reactnative() { /* body not rendered: F6355 */ };
  closure_10 = function BottomTabItem() { /* body not rendered: F6356 */ };
  const obj = { enumerable: true, get() { /* body not rendered: F6357 */ } };
  Object.defineProperty(exports, "BottomTabItem", obj);
  closure_4 = require(dependencyMap[2]);
  closure_5 = require(dependencyMap[3]);
  closure_6 = require(dependencyMap[4]);
  closure_7 = require(dependencyMap[5]);
  closure_8 = function renderButtonDefault() { /* body not rendered: F6358 */ };
  let tmp3 = closure_3().Platform.OS === "ios";
  if (tmp3) {
    const _parseInt = parseInt;
    tmp3 = parseInt(closure_3().Platform.Version, 10) >= 13;
  }
  closure_9 = tmp3;
  const StyleSheet = closure_3().StyleSheet;
  closure_11 = StyleSheet.create({ tab: { alignItems: "center", borderRadius: 10, borderCurve: "continuous" }, tabVerticalUiKit: { justifyContent: "flex-start", flexDirection: "column", padding: 5 }, tabVerticalMaterial: { padding: 10 }, tabHorizontalUiKit: { justifyContent: "center", alignItems: "center", flexDirection: "row", padding: 5 }, tabBarSidebarUiKit: { justifyContent: "flex-start", alignItems: "center", flexDirection: "row", paddingVertical: 7, paddingHorizontal: 5 }, tabBarSidebarMaterial: { justifyContent: "flex-start", alignItems: "center", flexDirection: "row", paddingVertical: 15, paddingStart: 16, paddingEnd: 24 }, labelSidebarMaterial: { marginStart: 12 }, labelSidebarUiKit: { fontSize: 17, marginStart: 10 }, labelBeneath: { fontSize: 10 }, labelBeside: { marginEnd: 12, lineHeight: 24 }, labelBesideUikit: { fontSize: 13, marginStart: 5 }, labelBesideUikitCompact: { fontSize: 12, marginStart: 5 } });
}
