module.exports = function f989(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  const obj = { enumerable: true, get() {

  return closure_6;

} };
  Object.defineProperty(exports, "NativeToolbarView", obj);
  closure_3 = require(963);
  closure_4 = require(964);
  closure_5 = require(959);
  closure_6 = function NativeToolbarView() {
  var arg0;

  let Box;
  let RNHostView;
  let children;
  let hidden;
  ({ children, hidden } = arg0);
  const requireExpoUIResult = closure_3.requireExpoUI("Stack.Toolbar on Android requires '@expo/ui'. Install it with `npx expo install @expo/ui` and rebuild your app.");
  ({ Box, RNHostView } = requireExpoUIResult.expoUI);
  const fillMaxHeight = requireExpoUIResult.modifiers.fillMaxHeight;
  let tmp2;
  if (closure_5.useToolbarPlacement() >= "bottom") {
    const items = [];
    items[0] = fillMaxHeight();
    tmp2 = items;
  }
  const obj = { contentAlignment: "center", modifiers: tmp2, children: null };
  const jsx = closure_2().jsx;
  const obj1 = { visible: !hidden, children: null };
  const jsx2 = closure_2().jsx;
  const AnimatedItemContainer = closure_4.AnimatedItemContainer;
  const obj4 = { matchContents: true, children: null };
  const jsx3 = closure_2().jsx;
  obj4.children = closure_2().jsx(closure_2().Fragment, { children });
  obj1.children = jsx3(RNHostView, obj4);
  obj.children = jsx2(AnimatedItemContainer, obj1);
  return jsx(Box, obj);

};
}
