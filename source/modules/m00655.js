module.exports = function f657(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_4 = function getStackRoutes() { /* body not rendered: F5125 */ };
  closure_5 = function markPreloadedRoutes() { /* body not rendered: F5126 */ };
  closure_6 = function reconcileStackRoutes() { /* body not rendered: F5127 */ };
  closure_7 = function getStackBrowserHistoryAction() { /* body not rendered: F5128 */ };
  const obj = {};
  Object.defineProperty(obj, "StackActions", { get: function StackActions() { /* body not rendered: F5130 */ }, set: undefined });
  Object.defineProperty(obj, "StackRouter", { get: function StackRouter() { /* body not rendered: F5131 */ }, set: undefined });
  Object.defineProperty(obj, "getStackBrowserHistoryAction", { get: function getStackBrowserHistoryAction() { /* body not rendered: F5132 */ }, set: undefined });
  Object.defineProperty(obj, "getStackRoutes", { get: function getStackRoutes() { /* body not rendered: F5133 */ }, set: undefined });
  for (const key10023 in obj) {
    let tmp3 = key10023;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10023).get;
    let definePropertyResult1 = defineProperty(exports, key10023, obj1);
    continue;
  }
  function stackRouterExtension() { /* body not rendered: F5129 */ }
  closure_0 = require(652);
  const _module = require(641);
  closure_1 = require(648);
  closure_2 = require(653);
  const _module1 = require(644);
  closure_3 = require(643);
  closure_8 = { replace() { /* body not rendered: F5134 */ }, push() { /* body not rendered: F5135 */ }, pop() { /* body not rendered: F5136 */ }, popToTop() { /* body not rendered: F5137 */ }, popTo() { /* body not rendered: F5138 */ } };
  closure_9 = _module1.extendRouter(_module.BaseRouter, stackRouterExtension, { type: "stack" });
}
