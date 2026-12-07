module.exports = function f1086(global, require, importDefault, importAll, module, exports, dependencyMap) {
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

  const tmp = closure_0(closure_1[1]);
  closure_129_0 = tmp;
  closure_3 = function _react() {

  return closure_0;

};
  return tmp;

};
  const obj = {};
  Object.defineProperty(obj, "ExperimentalStack", { get: function ExperimentalStack() {

  return closure_10;

}, set: undefined });
  Object.defineProperty(obj, "default", { get: function default_() {

  return closure_11;

}, set: undefined });
  for (const key10019 in obj) {
    let tmp6 = key10019;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10019).get;
    let definePropertyResult1 = defineProperty(exports, key10019, obj1);
    continue;
  }
  const _module = require(633);
  const _module1 = require(875);
  closure_4 = _module1;
  closure_5 = require(883);
  const _module2 = require(941);
  closure_6 = require(618);
  const _module3 = require(952);
  closure_7 = _module3;
  closure_8 = require(949);
  const obj6 = { activityDefaultThreshold: 2, createProps() {
  var arg0;

  closure_129_0 = arg0;
  const obj = {};
  HermesBuiltin.arraySpread(obj, closure_8.createBaseStackProps(arg0));
  obj.removeRoutes = function removeRoutes() {
  var arg0;

  const action = { type: "REMOVE_ROUTES", payload: null };
  const obj1 = { routeNames: arg0 };
  action.payload = obj1;
  return closure_0.dispatch(action);

};
  return obj;

} };
  closure_9 = _module1.integrateWithRouter(require(1085).createStandardExperimentalStackNavigator, _module.StackRouter, obj6);
  const obj7 = { Screen: _module3.StackScreen, Protected: _module2.Protected };
  const merged = Object.assign(() => {
  var arg0;

  closure_0 = arg0;
  const items = [];
  items[0] = arg0.children;
  const memo = closure_3().useMemo(() => { /* body not rendered: F9770 */ }, items);
  const obj = { value: true, children: null };
  const jsx = closure_2().jsx;
  const IsWithinNativeNavigator = closure_4.IsWithinNativeNavigator;
  const obj1 = {};
  const jsx2 = closure_2().jsx;
  HermesBuiltin.arraySpread(obj1, arg0);
  obj1.children = memo;
  obj1.UNSTABLE_router = closure_6.stackRouterOverride;
  obj.children = jsx2(closure_9, obj1);
  return jsx(IsWithinNativeNavigator, obj);

}, obj7);
  closure_10 = merged;
  closure_11 = merged;
}
