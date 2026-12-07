module.exports = function f614(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_10 = function useRouteNode() {

  return closure_3().use(closure_6);

};
  closure_11 = function useContextKey() {

  const useResult = closure_3().use(closure_6);
  if (useResult > null) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("No filename found. This is likely a bug in expo-router.");
    throw error;
  } else {
    return closure_4.getContextKey(useResult.contextKey);
  }

};
  closure_12 = function Route() {
  var arg0;

  let children;
  let node;
  let params;
  ({ children, node, params } = arg0);
  const obj = { value: params, children: null };
  const jsx = closure_2().jsx;
  const Provider = closure_9.Provider;
  obj.children = closure_2().jsx(closure_6.Provider, { value: node, children });
  return jsx(Provider, obj);

};
  const obj = {};
  Object.defineProperty(obj, "LocalRouteParamsContext", { get: function LocalRouteParamsContext() {

  return closure_9;

}, set: undefined });
  Object.defineProperty(obj, "Route", { get: function Route() {

  return closure_12;

}, set: undefined });
  Object.defineProperty(obj, "ScreenErrorBoundaryContext", { get: function ScreenErrorBoundaryContext() {

  return closure_8;

}, set: undefined });
  Object.defineProperty(obj, "SuspenseFallbackContext", { get: function SuspenseFallbackContext() {

  return closure_7;

}, set: undefined });
  Object.defineProperty(obj, "sortRoutes", { get: function sortRoutes() {

  return closure_5.sortRoutes;

}, set: undefined });
  Object.defineProperty(obj, "sortRoutesWithInitial", { get: function sortRoutesWithInitial() {

  return closure_5.sortRoutesWithInitial;

}, set: undefined });
  Object.defineProperty(obj, "useContextKey", { get: function useContextKey() {

  return closure_11;

}, set: undefined });
  Object.defineProperty(obj, "useRouteNode", { get: function useRouteNode() {

  return closure_10;

}, set: undefined });
  for (const key10034 in obj) {
    let tmp2 = key10034;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10034).get;
    let definePropertyResult1 = defineProperty(exports, key10034, obj1);
    continue;
  }
  closure_4 = require(613);
  closure_5 = require(614);
  closure_6 = closure_3().createContext(null);
  closure_7 = closure_3().createContext(undefined);
  closure_8 = closure_3().createContext(undefined);
  closure_9 = closure_3().createContext({});
}
