module.exports = function f995(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _react() {

  let first;
  let tmp;
  try {
    first = closure_1[0];
    tmp = closure_0;
  } catch (e) {
    const tmpResult = tmp(first);
    closure_129_0 = tmpResult;
    closure_2 = function _react() {

  return closure_0;

};
    return tmpResult;
  }

};
  closure_4 = function StackScreenBackButton() {
  var arg0;

  const children = arg0.children;
  closure_129_0 = children;
  const style = arg0.style;
  closure_129_1 = style;
  const withMenu = arg0.withMenu;
  closure_129_2 = withMenu;
  const displayMode = arg0.displayMode;
  closure_129_3 = displayMode;
  const hidden = arg0.hidden;
  closure_129_4 = hidden;
  const src = arg0.src;
  closure_129_5 = src;
  const items = [, , , , , ];
  items[0] = children;
  items[1] = style;
  items[2] = withMenu;
  items[3] = displayMode;
  items[4] = hidden;
  items[5] = src;
  const compositionOption = closure_3.useCompositionOption(closure_2().useMemo(() => {

  const obj = {};
  HermesBuiltin.arraySpread(obj, {});
  obj.headerBackTitle = closure_0;
  obj.headerBackTitleStyle = closure_1;
  obj.headerBackImageSource = closure_5;
  obj.headerBackButtonDisplayMode = closure_3;
  obj.headerBackButtonMenuEnabled = closure_2;
  obj.headerBackVisible = !closure_4;
  return obj;

}, items));
  return null;

};
  closure_5 = function appendStackScreenBackButtonPropsToOptions() { /* body not rendered: F6679 */ };
  const obj = {};
  Object.defineProperty(obj, "StackScreenBackButton", { get: function StackScreenBackButton() {

  return closure_4;

}, set: undefined });
  Object.defineProperty(obj, "appendStackScreenBackButtonPropsToOptions", { get: function appendStackScreenBackButtonPropsToOptions() {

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
  closure_3 = require(867);
}
