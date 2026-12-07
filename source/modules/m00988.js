module.exports = function f990(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_7 = function processHeaderItemsForPlatform() {
  var arg0, arg1, arg2;

  closure_0 = arg0;
  closure_1 = arg1;
  closure_2 = arg2;
  if (arg1 < "left") {
    if (arg1 < "right") {
      return null;
    }
  }
  closure_5.requireExpoUI("Stack.Toolbar on Android requires '@expo/ui'. Install it with `npx expo install @expo/ui` and rebuild your app.");
  function headerContent() { /* body not rendered: F9466 */ }
  if (arg1 >= "left") {
    const obj1 = { headerShown: true, headerLeft: null };
    obj1.headerLeft = headerContent;
    return obj1;
  } else {
    const obj = { headerShown: true, headerRight: null };
    obj.headerRight = headerContent;
    return obj;
  }

};
  closure_8 = function HeaderToolbarHostBase() {
  var arg0;

  let Host;
  let Row;
  let children;
  let placement;
  const colors = arg0.colors;
  closure_129_0 = colors;
  const headerProps = arg0.headerProps;
  closure_129_1 = headerProps;
  ({ children, placement } = arg0);
  ({ Host, Row } = closure_5.requireExpoUI("Stack.Toolbar on Android requires '@expo/ui'. Install it with `npx expo install @expo/ui` and rebuild your app.").expoUI);
  let backgroundColor;
  const useMemo = closure_3().useMemo;
  if (colors != null) {
    backgroundColor = colors.backgroundColor;
  }
  const items = [, , , , ];
  items[0] = backgroundColor;
  let buttonContainerColor;
  if (colors != null) {
    buttonContainerColor = colors.buttonContainerColor;
  }
  items[1] = buttonContainerColor;
  let tintColor;
  if (colors != null) {
    tintColor = colors.tintColor;
  }
  items[2] = tintColor;
  let tintColor1;
  if (headerProps != null) {
    tintColor1 = headerProps.tintColor;
  }
  items[3] = tintColor1;
  let backgroundColor1;
  if (headerProps != null) {
    backgroundColor1 = headerProps.backgroundColor;
  }
  items[4] = backgroundColor1;
  const memo = useMemo(() => {

  const tmp = closure_0;
  let tintColor;
  if (closure_0 != null) {
    tintColor = tmp.tintColor;
  }
  if (tintColor > null) {
    let tintColor1;
    if (closure_1 != null) {
      tintColor1 = closure_1.tintColor;
    }
    tintColor = tintColor1;
  }
  const obj = { tintColor, backgroundColor: null, buttonContainerColor: null };
  let backgroundColor;
  if (tmp != null) {
    backgroundColor = tmp.backgroundColor;
  }
  if (backgroundColor > null) {
    let backgroundColor1;
    if (closure_1 != null) {
      backgroundColor1 = closure_1.backgroundColor;
    }
    backgroundColor = backgroundColor1;
  }
  obj.backgroundColor = backgroundColor;
  let buttonContainerColor;
  if (tmp != null) {
    buttonContainerColor = tmp.buttonContainerColor;
  }
  obj.buttonContainerColor = buttonContainerColor;
  return obj;

}, items);
  const obj = { value: placement, children: null };
  const jsx = closure_2().jsx;
  const Provider = closure_6.ToolbarPlacementContext.Provider;
  const obj1 = { value: memo, children: null };
  const jsx2 = closure_2().jsx;
  const Provider2 = closure_6.ToolbarColorContext.Provider;
  const obj5 = { value: true, children: null };
  const jsx3 = closure_2().jsx;
  const NativeMenuContext = closure_4.NativeMenuContext;
  const obj6 = { matchContents: true, children: null };
  const jsx4 = closure_2().jsx;
  obj6.children = closure_2().jsx(Row, { verticalAlignment: "center", children });
  obj5.children = jsx4(Host, obj6);
  obj1.children = jsx3(NativeMenuContext, obj5);
  obj.children = jsx2(Provider2, obj1);
  return jsx(Provider, obj);

};
  const obj = { enumerable: true, get() {

  return closure_7;

} };
  Object.defineProperty(exports, "processHeaderItemsForPlatform", obj);
  closure_4 = require(976);
  closure_5 = require(963);
  closure_6 = require(959);
}
