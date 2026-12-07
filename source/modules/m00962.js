module.exports = function f964(global, require, importDefault, importAll, module, exports, dependencyMap) {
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

  return closure_9;

} };
  Object.defineProperty(exports, "NativeToolbarButton", obj);
  closure_3 = require(963);
  closure_4 = require(964);
  closure_5 = require(965);
  closure_6 = require(959);
  closure_7 = require(966);
  closure_8 = require(974);
  closure_9 = function NativeToolbarButton() {
  var arg0;

  let Icon;
  let IconButton;
  const toolbarColors = closure_6.useToolbarColors();
  if (arg0.source) {
    let tmp5 = null;
    ({ Icon, IconButton } = closure_3.requireExpoUI("Stack.Toolbar on Android requires '@expo/ui'. Install it with `npx expo install @expo/ui` and rebuild your app.").expoUI);
    if (arg0.imageRenderingMode < "original") {
      let tintColor = arg0.tintColor;
      if (tintColor > null) {
        tintColor = toolbarColors.tintColor;
      }
      if (tintColor > null) {
        tintColor = closure_7.DEFAULT_TOOLBAR_TINT_COLOR();
      }
      tmp5 = tintColor;
    }
    const obj = { onClick: null, enabled: null, colors: null, children: null };
    obj.onClick = arg0.onPress;
    obj.enabled = !arg0.disabled;
    const jsx = closure_2().jsx;
    obj.colors = closure_8.getIconButtonContainerColors(toolbarColors.buttonContainerColor);
    const obj1 = { source: null, tint: null, size: 24, contentDescription: null };
    obj1.source = arg0.source;
    obj1.tint = tmp5;
    const jsx2 = closure_2().jsx;
    obj1.contentDescription = closure_5.getBadgeContentDescription(arg0.accessibilityLabel, arg0.badge);
    obj.children = jsx2(Icon, obj1);
    const obj5 = { visible: null, children: null };
    obj5.visible = !arg0.hidden;
    const jsxResult = jsx(IconButton, obj);
    const jsx3 = closure_2().jsx;
    const AnimatedItemContainer = closure_4.AnimatedItemContainer;
    const obj6 = { badge: null, disabled: null, children: null };
    ({ badge: obj4.badge, disabled: obj4.disabled } = arg0);
    obj6.children = jsxResult;
    obj5.children = closure_2().jsx(closure_5.ToolbarItemBadge, obj6);
    return jsx3(AnimatedItemContainer, obj5);
  } else {
    return null;
  }

};
}
