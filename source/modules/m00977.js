module.exports = function f979(global, require, importDefault, importAll, module, exports, dependencyMap) {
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

  const tmp = closure_0(closure_1[1]);
  closure_129_0 = tmp;
  closure_3 = function _react() {

  return closure_0;

};
  return tmp;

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
  closure_7 = function RouterToolbarHost() {
  var arg0;

  let Box;
  let HorizontalFloatingToolbar;
  let Host;
  let expoUI;
  let modifiers;
  let obj10;
  closure_129_0 = arg0;
  ({ expoUI, modifiers } = closure_6.requireExpoUI("Stack.Toolbar on Android requires '@expo/ui'. Install it with `npx expo install @expo/ui` and rebuild your app."));
  ({ fillMaxWidth: closure_129_1, padding: closure_129_2, imePadding: closure_129_3 } = modifiers);
  ({ Host, HorizontalFloatingToolbar, Box } = expoUI);
  const height = modifiers.height;
  const requireExpoUIResult = closure_6.requireExpoUI("Stack.Toolbar on Android requires '@expo/ui'. Install it with `npx expo install @expo/ui` and rebuild your app.");
  const safeAreaInsets = closure_5().useSafeAreaInsets();
  closure_129_4 = safeAreaInsets;
  const items = [, ];
  items[0] = safeAreaInsets.bottom;
  items[1] = arg0.withImePadding;
  const memo = closure_3().useMemo(() => {

  const items = [, ];
  items[0] = closure_1();
  items[1] = closure_2(0, 0, 0, closure_4.bottom);
  if (closure_0.withImePadding) {
    items.push(closure_3());
  }
  return items;

}, items);
  const jsx = closure_2().jsx;
  const obj = { testID: "RouterToolbarWrapper", style: closure_8.container, pointerEvents: "box-none", children: null };
  const View = closure_4().View;
  const obj1 = { matchContents: { vertical: true }, style: closure_8.host, children: null };
  const jsx2 = closure_2().jsx;
  const obj8 = { modifiers: memo, contentAlignment: "center", children: null };
  const jsx3 = closure_2().jsx;
  const jsx4 = closure_2().jsx;
  if (arg0.backgroundColor) {
    const obj9 = { toolbarContainerColor: null };
    obj9.toolbarContainerColor = arg0.backgroundColor;
    obj10 = obj9;
  } else {
    obj10 = {};
  }
  const obj11 = { colors: null, modifiers: null, children: null };
  const obj12 = {};
  HermesBuiltin.arraySpread(obj12, obj10);
  obj11.colors = obj12;
  const items1 = [];
  items1[0] = height(64);
  obj11.modifiers = items1;
  obj11.children = arg0.children;
  obj8.children = jsx4(HorizontalFloatingToolbar, obj11);
  obj1.children = jsx3(Box, obj8);
  obj.children = jsx2(Host, obj1);
  return jsx(View, obj);

};
  const obj = { enumerable: true, get() {

  return closure_7;

} };
  Object.defineProperty(exports, "RouterToolbarHost", obj);
  closure_6 = require(963);
  const StyleSheet = closure_4().StyleSheet;
  const obj1 = { container: null, host: null };
  const obj4 = {};
  const create = StyleSheet.create;
  HermesBuiltin.arraySpread(obj4, closure_4().StyleSheet.absoluteFill);
  obj4.justifyContent = "flex-end";
  obj1.container = obj4;
  obj1.host = { width: "100%", paddingHorizontal: 24 };
  closure_8 = create(obj1);
}
