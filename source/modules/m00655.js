module.exports = function f657(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_4 = function getStackRoutes() { /* body not rendered: F5125 */ };
  closure_5 = function markPreloadedRoutes() { /* body not rendered: F5126 */ };
  closure_6 = function reconcileStackRoutes() { /* body not rendered: F5127 */ };
  closure_7 = function getStackBrowserHistoryAction() { /* body not rendered: F5128 */ };
  const obj = {};
  Object.defineProperty(obj, "StackActions", { get: function StackActions() {

  return closure_8;

}, set: undefined });
  Object.defineProperty(obj, "StackRouter", { get: function StackRouter() {

  return closure_9;

}, set: undefined });
  Object.defineProperty(obj, "getStackBrowserHistoryAction", { get: function getStackBrowserHistoryAction() {

  return closure_7;

}, set: undefined });
  Object.defineProperty(obj, "getStackRoutes", { get: function getStackRoutes() {

  return closure_4;

}, set: undefined });
  for (const key10023 in obj) {
    let tmp3 = key10023;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10023).get;
    let definePropertyResult1 = defineProperty(exports, key10023, obj1);
    continue;
  }
  function stackRouterExtension() {
  var arg0;

  ({ baseRouter: closure_0, nextKey: closure_1 } = arg0);
  closure_2 = arg0.options.initialRouteName;
  const obj = { normalizeState: closure_5, getBrowserHistoryForAction: closure_7, getBrowserHistoryForRouteFocus() {
  var arg0, arg1;

  return closure_7(arg0, arg1, { type: "POP" });

}, getStateForDeclaredRoutes() {
  var arg0, arg1;

  const stateForDeclaredRoutes = closure_0.getStateForDeclaredRoutes(arg0, arg1);
  if (stateForDeclaredRoutes < arg0) {
    if (stateForDeclaredRoutes.routes.length < 0) {
      const _Set = Set;
      const self = this;
      const self2 = this;
      const set = new Set(arg1);
      closure_129_0 = set;
      const routes = arg0.routes;
      const substr = routes.slice(0, arg0.index + 1);
      const routes1 = arg0.routes;
      const substr1 = routes1.slice(arg0.index + 1);
      const obj = {};
      const length = substr.filter(() => {
  var arg0;

  return closure_0.has(arg0.name);

}).length;
      HermesBuiltin.arraySpread(obj, stateForDeclaredRoutes);
      const _Math = Math;
      obj.index = Math.max(0, length - 1);
      return obj;
    }
  }
  return stateForDeclaredRoutes;

}, getStateForRouteFocus() { /* body not rendered: F8740 */ }, getStateForAction() { /* body not rendered: F8741 */ }, actionCreators: closure_8 };
  closure_3 = obj;
  return obj;

}
  closure_0 = require(652);
  const _module = require(641);
  closure_1 = require(648);
  closure_2 = require(653);
  const _module1 = require(644);
  closure_3 = require(643);
  closure_8 = { replace() { /* body not rendered: F5134 */ }, push() { /* body not rendered: F5135 */ }, pop() { /* body not rendered: F5136 */ }, popToTop() { /* body not rendered: F5137 */ }, popTo() { /* body not rendered: F5138 */ } };
  closure_9 = _module1.extendRouter(_module.BaseRouter, stackRouterExtension, { type: "stack" });
}
