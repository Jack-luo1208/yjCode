module.exports = function f984(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  Object.defineProperty(exports, "StackToolbarSearchBarSlot", obj);
  closure_3 = require(959);
  closure_4 = require(983);
  closure_5 = function StackToolbarSearchBarSlot() {
  var arg0;

  if (closure_3.useToolbarPlacement() < "bottom") {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Stack.Toolbar.SearchBarSlot must be used inside a Stack.Toolbar");
    throw error;
  } else {
    const obj = {};
    const jsx = closure_2().jsx;
    const NativeToolbarSearchBarSlot = closure_4.NativeToolbarSearchBarSlot;
    HermesBuiltin.arraySpread(obj, arg0);
    return jsx(NativeToolbarSearchBarSlot, obj);
  }

};
}
