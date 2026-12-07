module.exports = function f913(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_3 = function _react() {

  let tmp2;
  const tmp = closure_0(closure_1[1]);
  if (!tmp) {
    const obj = { default: null };
    obj.default = tmp;
    tmp2 = obj;
  } else {
    tmp2 = tmp;
  }
  closure_129_0 = tmp2;
  closure_3 = function _react() {

  return closure_0;

};
  return tmp2;

};
  closure_4 = function _reactnative() {

  const tmp = closure_0(closure_1[2]);
  closure_129_0 = tmp;
  closure_4 = function _reactnative() {

  return closure_0;

};
  return tmp;

};
  closure_5 = function _reactnativesafeareacontext() {

  const tmp = closure_0(closure_1[3]);
  closure_129_0 = tmp;
  closure_5 = function _reactnativesafeareacontext() {

  return closure_0;

};
  return tmp;

};
  closure_8 = function ToastWrapper() {
  var arg0;

  let SafeAreaView;
  const children = arg0.children;
  const _default = closure_3().default;
  if (_default.use(closure_6.BottomTabBarHeightContext)) {
    SafeAreaView = closure_4().View;
  } else {
    SafeAreaView = closure_5().SafeAreaView;
  }
  return closure_2().jsx(SafeAreaView, { collapsable: false, style: { flex: 1 }, children });

};
  closure_9 = function Toast() {
  var arg0;

  let tmp3;
  const filename = arg0.filename;
  closure_129_0 = filename;
  let warning = arg0.warning;
  const children = arg0.children;
  const items = [];
  items[0] = filename;
  const _default = closure_3().default;
  const memo = _default.useMemo(function() {

  const str = closure_0;
  if (str) {
    return "app" + str.replace(/^\./, "");
  }

}, items);
  closure_0 = undefined;
  const _default2 = closure_3().default;
  const state = _default2.useState(() => {

  const value = new closure_4().Animated.Value(0);
  return value;

});
  [tmp3] = state;
  const _default3 = closure_3().default;
  const effect = _default3.useEffect(() => { /* body not rendered: F9301 */ }, []);
  const jsx = closure_2().jsx;
  const obj = { style: closure_10.container, children: null };
  const tmp5 = closure_10;
  const View = closure_4().View;
  const jsxs = closure_2().jsxs;
  const obj1 = { style: null, children: null };
  const items1 = [, ];
  items1[0] = closure_10.toast;
  const obj8 = { position: null, opacity: null };
  const View2 = closure_4().Animated.View;
  const Platform = closure_4().Platform;
  obj8.position = Platform.select({ web: "fixed", default: "absolute" });
  obj8.opacity = tmp3;
  items1[1] = obj8;
  obj1.style = items1;
  let jsxResult = !warning;
  if (jsxResult) {
    jsxResult = closure_2().jsx(closure_4().ActivityIndicator, { color: "white" });
  }
  const items2 = [, , ];
  items2[0] = jsxResult;
  if (warning) {
    const jsx2 = closure_2().jsx;
    const obj9 = { source: null, style: null };
    const Image = closure_4().Image;
    obj9.source = closure_0(closure_1[5]);
    obj9.style = tmp5.icon;
    warning = jsx2(Image, obj9);
  }
  items2[1] = warning;
  const jsxs2 = closure_2().jsxs;
  const obj10 = { style: { marginLeft: 8 }, children: null };
  const View3 = closure_4().View;
  const items3 = [, ];
  const obj11 = { style: tmp5.text, children };
  items3[0] = closure_2().jsx(closure_4().Text, obj11);
  let jsxResult1 = memo;
  if (jsxResult1) {
    const obj12 = { style: null, children: null };
    obj12.style = tmp5.filename;
    obj12.children = memo;
    jsxResult1 = closure_2().jsx(closure_4().Text, obj12);
  }
  items3[1] = jsxResult1;
  obj10.children = items3;
  items2[2] = jsxs2(View3, obj10);
  obj1.children = items2;
  obj.children = jsxs(View2, obj1);
  return jsx(View, obj);

};
  const obj = {};
  Object.defineProperty(obj, "CODE_FONT", { get: function CODE_FONT() {

  return closure_7;

}, set: undefined });
  Object.defineProperty(obj, "Toast", { get: function Toast() {

  return closure_9;

}, set: undefined });
  Object.defineProperty(obj, "ToastWrapper", { get: function ToastWrapper() {

  return closure_8;

}, set: undefined });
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
