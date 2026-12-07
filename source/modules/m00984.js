module.exports = function f986(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_6 = function convertStackToolbarSpacerPropsToRNHeaderItem() { /* body not rendered: F6642 */ };
  const obj = {};
  Object.defineProperty(obj, "StackToolbarSpacer", { get: function StackToolbarSpacer() {

  return closure_5;

}, set: undefined });
  Object.defineProperty(obj, "convertStackToolbarSpacerPropsToRNHeaderItem", { get: function convertStackToolbarSpacerPropsToRNHeaderItem() {

  return closure_6;

}, set: undefined });
  for (const key10019 in obj) {
    let tmp3 = key10019;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    let _Object = Object;
    obj1.get = _Object2.getOwnPropertyDescriptor(obj, key10019).get;
    let definePropertyResult1 = defineProperty(exports, key10019, obj1);
    continue;
  }
  closure_3 = require(959);
  closure_4 = require(985);
  closure_5 = function StackToolbarSpacer() {
  var arg0;

  if (closure_3.useToolbarPlacement() > null) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Stack.Toolbar.Spacer must be used inside a Stack.Toolbar");
    throw error;
  } else {
    const obj = {};
    const jsx = closure_2().jsx;
    const NativeToolbarSpacer = closure_4.NativeToolbarSpacer;
    HermesBuiltin.arraySpread(obj, arg0);
    obj.hidesSharedBackground = !arg0.sharesBackground;
    return jsx(NativeToolbarSpacer, obj);
  }

};
}
