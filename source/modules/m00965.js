module.exports = function f967(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_5 = function getBadgeContentDescription() { /* body not rendered: F6568 */ };
  closure_6 = function ToolbarItemBadge() {
  var arg0;

  let Badge;
  let Box;
  let Text;
  let badge;
  let children;
  ({ badge, children } = arg0);
  if (badge) {
    const requireExpoUIResult = closure_3.requireExpoUI("Stack.Toolbar on Android requires '@expo/ui'. Install it with `npx expo install @expo/ui` and rebuild your app.");
    ({ Badge, Box, Text } = requireExpoUIResult.expoUI);
    const alpha = requireExpoUIResult.modifiers.alpha;
    const items = [, ];
    items[0] = children;
    const jsxs = closure_2().jsxs;
    const style = badge.style;
    let backgroundColor;
    const jsx = closure_2().jsx;
    if (style != null) {
      backgroundColor = style.backgroundColor;
    }
    const obj1 = { containerColor: null, contentColor: null, modifiers: null, children: null };
    obj1.containerColor = backgroundColor;
    const style2 = badge.style;
    let color;
    if (style2 != null) {
      color = style2.color;
    }
    obj1.contentColor = color;
    let tmp11;
    if (tmp) {
      const items1 = [];
      items1[0] = alpha(0.38);
      tmp11 = items1;
    }
    obj1.modifiers = tmp11;
    let value;
    if (badge != null) {
      value = badge.value;
    }
    let tmp13 = value != null;
    if (tmp13) {
      tmp13 = badge.value !== "";
    }
    let jsx2Result = null;
    if (tmp13) {
      const style3 = badge.style;
      let fontWeight;
      const jsx2 = closure_2().jsx;
      const convertFontWeightToComposeFontWeight = closure_4.convertFontWeightToComposeFontWeight;
      if (style3 != null) {
        fontWeight = style3.fontWeight;
      }
      const obj6 = { typography: "labelSmall", fontWeight: null, fontSize: null, fontFamily: null };
      obj6.fontWeight = convertFontWeightToComposeFontWeight(fontWeight);
      const style4 = badge.style;
      let fontSize;
      if (style4 != null) {
        fontSize = style4.fontSize;
      }
      obj6.fontSize = fontSize;
      const style5 = badge.style;
      let fontFamily;
      if (style5 != null) {
        fontFamily = style5.fontFamily;
      }
      const obj7 = { style: null, children: null };
      obj6.fontFamily = fontFamily;
      obj7.style = obj6;
      const _String = String;
      obj7.children = String(badge.value);
      jsx2Result = jsx2(Text, obj7);
    }
    const obj8 = { contentAlignment: "topEnd", children: null };
    obj1.children = jsx2Result;
    items[1] = jsx(Badge, obj1);
    obj8.children = items;
    return jsxs(Box, obj8);
  } else {
    const obj = { children: null };
    obj.children = children;
    return closure_2().jsx(closure_2().Fragment, obj);
  }

};
  const obj = {};
  Object.defineProperty(obj, "ToolbarItemBadge", { get: function ToolbarItemBadge() {

  return closure_6;

}, set: undefined });
  Object.defineProperty(obj, "getBadgeContentDescription", { get: function getBadgeContentDescription() {

  return closure_5;

}, set: undefined });
  for (const key10020 in obj) {
    let tmp2 = key10020;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10020).get;
    let definePropertyResult1 = defineProperty(exports, key10020, obj1);
    continue;
  }
  closure_3 = require(963);
  closure_4 = require(961);
}
