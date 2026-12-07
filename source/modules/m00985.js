module.exports = function f987(global, require, importDefault, importAll, module, exports, dependencyMap) {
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

  return closure_5;

} };
  Object.defineProperty(exports, "NativeToolbarSpacer", obj);
  closure_3 = require(963);
  closure_4 = require(964);
  closure_5 = function NativeToolbarSpacer() {
  var arg0;

  if (arg0.width) {
    const requireExpoUIResult = closure_3.requireExpoUI("Stack.Toolbar on Android requires '@expo/ui'. Install it with `npx expo install @expo/ui` and rebuild your app.");
    const Box = requireExpoUIResult.expoUI.Box;
    const width = requireExpoUIResult.modifiers.width;
    const obj = { visible: null, children: null };
    obj.visible = !arg0.hidden;
    const jsx = closure_2().jsx;
    const AnimatedItemContainer = closure_4.AnimatedItemContainer;
    const obj1 = { modifiers: null };
    const jsx2 = closure_2().jsx;
    const items = [];
    items[0] = width(arg0.width);
    obj1.modifiers = items;
    obj.children = jsx2(Box, obj1);
    return jsx(AnimatedItemContainer, obj);
  } else {
    return null;
  }

};
}
