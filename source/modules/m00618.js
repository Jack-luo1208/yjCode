module.exports = function f620(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  try {
    tmp = closure_0;
  } catch (e) {
    const tmpResult = tmp(closure_1[1]);
    closure_129_0 = tmpResult;
    closure_3 = function _react() {

  return closure_0;

};
    return tmpResult;
  }

};
  closure_11 = function shouldDisableAnimationBasedOnParams() {
  var arg0;

  return closure_5.getInternalExpoRouterParams(arg0.params)[closure_5.INTERNAL_EXPO_ROUTER_NO_ANIMATION_PARAM_NAME];

};
  const obj = {};
  Object.defineProperty(obj, "StackRouter", { get: function StackRouter() {

  return closure_8.StackRouter;

}, set: undefined });
  Object.defineProperty(obj, "default", { get: function default_() {

  return closure_12;

}, set: undefined });
  Object.defineProperty(obj, "stackRouterOverride", { get: function stackRouterOverride() {

  return closure_8.stackRouterOverride;

}, set: undefined });
  for (const key10022 in obj) {
    let tmp7 = key10022;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10022).get;
    let definePropertyResult1 = defineProperty(exports, key10022, obj1);
    continue;
  }
  const _module = require(619);
  closure_4 = require(873);
  closure_5 = require(627);
  const _module1 = require(875);
  closure_6 = _module1;
  closure_7 = require(883);
  const _module2 = require(941);
  const _module3 = require(948);
  const _module4 = require(951);
  closure_8 = _module4;
  const _module5 = require(952);
  closure_9 = _module5;
  const obj6 = { activityDefaultThreshold: 2, createProps: _module3.createNativeStackProps };
  closure_10 = _module1.integrateWithRouter(_module.createStandardNativeStackNavigator, _module4.StackRouter, obj6);
  const obj7 = { Screen: _module5.StackScreen, Protected: _module2.Protected, Header: _module5.StackHeader, SearchBar: _module5.StackSearchBar, Title: _module5.StackTitle, Toolbar: _module5.StackToolbar };
  closure_12 = Object.assign(() => {
  var arg0;

  closure_0 = arg0;
  const isStackAnimationDisabled = closure_4.useLinkPreviewContext().isStackAnimationDisabled;
  closure_1 = isStackAnimationDisabled;
  const items = [, ];
  ({ screenOptions: arr[0], children: arr[1] } = arg0);
  const memo = closure_3().useMemo(() => { /* body not rendered: F8648 */ }, items);
  closure_2 = memo;
  const items1 = [, ];
  items1[0] = memo;
  items1[1] = isStackAnimationDisabled;
  const memo1 = closure_3().useMemo(() => { /* body not rendered: F8649 */ }, items1);
  const items2 = [];
  items2[0] = arg0.children;
  const memo2 = closure_3().useMemo(() => { /* body not rendered: F8650 */ }, items2);
  const obj = { value: true, children: null };
  const jsx = closure_2().jsx;
  const IsWithinNativeNavigator = closure_6.IsWithinNativeNavigator;
  const obj1 = {};
  const jsx2 = closure_2().jsx;
  HermesBuiltin.arraySpread(obj1, arg0);
  obj1.children = memo2;
  obj1.screenOptions = memo1;
  obj.children = jsx2(closure_10, obj1);
  return jsx(IsWithinNativeNavigator, obj);

}, obj7);
}
