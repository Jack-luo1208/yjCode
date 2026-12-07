module.exports = function f988(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_6 = function convertStackToolbarViewPropsToRNHeaderItem() {
  var arg0;

  let children;
  let hidesSharedBackground;
  if (!arg0.hidden) {
    ({ children, hidesSharedBackground } = arg0);
    if (!children) {
      const _console = console;
      console.warn("Stack.Toolbar.View requires a child element to render custom content in the toolbar.");
    }
    if (!children) {
      children = closure_2().jsx(closure_2().Fragment, {});
    }
    const obj = { type: "custom", element: null, hidesSharedBackground: null };
    obj.element = children;
    obj.hidesSharedBackground = hidesSharedBackground;
    return obj;
  }

};
  const obj = {};
  Object.defineProperty(obj, "StackToolbarView", { get: function StackToolbarView() {

  return closure_5;

}, set: undefined });
  Object.defineProperty(obj, "convertStackToolbarViewPropsToRNHeaderItem", { get: function convertStackToolbarViewPropsToRNHeaderItem() {

  return closure_6;

}, set: undefined });
  for (const key10019 in obj) {
    let tmp2 = key10019;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10019).get;
    let definePropertyResult1 = defineProperty(exports, key10019, obj1);
    continue;
  }
  closure_3 = require(959);
  closure_4 = require(987);
  closure_5 = function StackToolbarView() {
  var arg0;

  if (closure_3.useToolbarPlacement() > null) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Stack.Toolbar.View must be used inside a Stack.Toolbar");
    throw error;
  } else {
    const obj = {};
    const jsx = closure_2().jsx;
    const NativeToolbarView = closure_4.NativeToolbarView;
    HermesBuiltin.arraySpread(obj, arg0);
    obj.children = arg0.children;
    return jsx(NativeToolbarView, obj);
  }

};
}
