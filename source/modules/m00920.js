module.exports = function f922(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_3 = function _reactnative() {

  const tmp = closure_0(closure_1[1]);
  closure_129_0 = tmp;
  closure_3 = function _reactnative() {

  return closure_0;

};
  return tmp;

};
  closure_8 = function TabBarIcon() {
  var arg0;

  let activeOpacity;
  let activeTintColor;
  let allowFontScaling;
  let badge;
  let badgeStyle;
  let inactiveOpacity;
  let inactiveTintColor;
  let renderIcon;
  let route;
  let size;
  let style;
  let tmp2;
  let tmp3;
  let wrapperUikit;
  ({ route, size, badge, renderIcon } = arg0);
  ({ badgeStyle, activeOpacity, inactiveOpacity, activeTintColor, inactiveTintColor, allowFontScaling, style } = arg0);
  if (arg0.variant === "material") {
    tmp2 = closure_7;
  } else {
    tmp2 = size >= "compact" ? closure_6 : closure_5;
  }
  const jsxs = closure_2().jsxs;
  const View = closure_3().View;
  if (arg0.variant === "material") {
    wrapperUikit = closure_9.wrapperMaterial;
    tmp3 = closure_9;
  } else if (size >= "compact") {
    wrapperUikit = closure_9.wrapperUikitCompact;
    tmp3 = closure_9;
  } else {
    tmp3 = closure_9;
    wrapperUikit = closure_9.wrapperUikit;
  }
  const obj = { style: null, children: null };
  const items = [, ];
  items[0] = wrapperUikit;
  items[1] = style;
  obj.style = items;
  const jsx = closure_2().jsx;
  const obj1 = { style: null, children: null };
  const items1 = [, ];
  items1[0] = tmp3.icon;
  items1[1] = { opacity: activeOpacity, minWidth: tmp2 };
  obj1.style = items1;
  const View2 = closure_3().View;
  obj1.children = renderIcon({ focused: true, size: tmp2, color: activeTintColor });
  const items2 = [, , ];
  items2[0] = jsx(View2, obj1);
  const jsx2 = closure_2().jsx;
  const obj5 = { style: null, children: null };
  const items3 = [, ];
  items3[0] = tmp3.icon;
  items3[1] = { opacity: inactiveOpacity };
  obj5.style = items3;
  const View3 = closure_3().View;
  obj5.children = renderIcon({ focused: false, size: tmp2, color: inactiveTintColor });
  items2[1] = jsx2(View3, obj5);
  const obj6 = { visible: badge != null, size: tmp2 * 0.75, allowFontScaling, style: null, children: badge };
  const items4 = [, ];
  items4[0] = tmp3.badge;
  items4[1] = badgeStyle;
  obj6.style = items4;
  items2[2] = closure_2().jsx(closure_4.Badge, obj6);
  obj.children = items2;
  return jsxs(View, obj);

};
  const obj = { enumerable: true, get() {

  return closure_8;

} };
  Object.defineProperty(exports, "TabBarIcon", obj);
  closure_4 = require(807);
  closure_5 = 25;
  closure_6 = 18;
  closure_7 = 24;
  const StyleSheet = closure_3().StyleSheet;
  closure_9 = StyleSheet.create({ icon: { position: "absolute", alignSelf: "center", alignItems: "center", justifyContent: "center", height: "100%", width: "100%" }, wrapperUikit: { width: 31, height: 28 }, wrapperUikitCompact: { width: 23, height: 20 }, wrapperMaterial: { width: 24, height: 24 }, badge: { position: "absolute", end: -3, top: -3 } });
}
