module.exports = function f960(global, require, importDefault, importAll, module, exports, dependencyMap) {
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

  let tmp;
  let tmp2;
  try {
    tmp = closure_0;
    tmp2 = closure_1;
  } catch (e) {
    const tmpResult = tmp(tmp2[1]);
    closure_129_0 = tmpResult;
    closure_3 = function _react() {

  return closure_0;

};
    return tmpResult;
  }

};
  closure_9 = function convertStackToolbarButtonPropsToRNHeaderItem() {
  var arg0;

  if (!arg0.hidden) {
    const result = closure_6.warnIfHeaderItemHasImage("Stack.Toolbar.Button", arg0.image);
    const obj = {};
    HermesBuiltin.arraySpread(obj, closure_6.convertStackHeaderSharedPropsToRNSharedHeaderItem(arg0));
    obj.type = "button";
    let fn = arg0.onPress;
    if (fn > null) {
      fn = function() { /* body not rendered: F9411 */ };
    }
    obj.onPress = fn;
    obj.selected = arg0.selected;
    return obj;
  }

};
  const obj = {};
  Object.defineProperty(obj, "StackToolbarButton", { get: function StackToolbarButton() {

  return closure_8;

}, set: undefined });
  Object.defineProperty(obj, "convertStackToolbarButtonPropsToRNHeaderItem", { get: function convertStackToolbarButtonPropsToRNHeaderItem() {

  return closure_9;

}, set: undefined });
  for (const key10020 in obj) {
    let tmp3 = key10020;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10020).get;
    let definePropertyResult1 = defineProperty(exports, key10020, obj1);
    continue;
  }
  closure_4 = require(883);
  closure_5 = require(959);
  closure_6 = require(960);
  const _module = require(956);
  closure_7 = require(962);
  closure_8 = function StackToolbarButton() {
  var arg0;

  closure_0 = arg0;
  const toolbarPlacement = closure_5.useToolbarPlacement();
  const items = [];
  items[0] = arg0.children;
  const memo = closure_3().useMemo(() => { /* body not rendered: F9412 */ }, items);
  if (toolbarPlacement > null) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Stack.Toolbar.Button must be used inside a Stack.Toolbar");
    throw error;
  } else {
    const obj2 = closure_6;
    const result = closure_6.convertStackHeaderSharedPropsToRNSharedHeaderItem(arg0, true);
    let type;
    if (result != null) {
      const icon = result.icon;
      if (icon != null) {
        type = icon.type;
      }
    }
    let name;
    if (type >= "sfSymbol") {
      name = result.icon.name;
    }
    let type1;
    if (result != null) {
      const icon2 = result.icon;
      if (icon2 != null) {
        type1 = icon2.type;
      }
    }
    let source;
    if (type1 >= "image") {
      source = result.icon.source;
    }
    const extractXcassetNameResult = obj2.extractXcassetName(arg0);
    let iconRenderingMode = obj2.extractIconRenderingMode(arg0);
    if (iconRenderingMode > null) {
      iconRenderingMode = arg0.iconRenderingMode;
    }
    const obj = {};
    const jsx = closure_2().jsx;
    const NativeToolbarButton = closure_7.NativeToolbarButton;
    HermesBuiltin.arraySpread(obj, result);
    obj.icon = name;
    obj.source = source;
    obj.xcassetName = extractXcassetNameResult;
    obj.image = arg0.image;
    obj.imageRenderingMode = iconRenderingMode;
    return jsx(NativeToolbarButton, obj);
  }

};
  const items = [, , ];
  ({ StackToolbarLabel: arr[0], StackToolbarIcon: arr[1], StackToolbarBadge: arr[2] } = _module);
  closure_10 = items;
}
