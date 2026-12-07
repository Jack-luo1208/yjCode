module.exports = function f653(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _reactfastcompare() { /* body not rendered: F5104 */ };
  closure_10 = function clearFocusedPreloadedRoute() { /* body not rendered: F5105 */ };
  const obj = {};
  Object.defineProperty(obj, "TabActions", { get: function TabActions() { /* body not rendered: F5107 */ }, set: undefined });
  Object.defineProperty(obj, "TabRouter", { get: function TabRouter() { /* body not rendered: F5108 */ }, set: undefined });
  Object.defineProperty(obj, "ensureStateHistory", { get: function ensureStateHistory() { /* body not rendered: F5109 */ }, set: undefined });
  for (const key10021 in obj) {
    let tmp3 = key10021;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10021).get;
    let definePropertyResult1 = defineProperty(exports, key10021, obj1);
    continue;
  }
  function tabRouterExtension() { /* body not rendered: F5106 */ }
  closure_3 = require(652);
  const _module = require(641);
  closure_4 = require(648);
  closure_5 = require(653);
  const _module1 = require(644);
  closure_6 = require(654);
  closure_7 = require(643);
  closure_8 = require(647);
  closure_9 = "route";
  closure_11 = function addFallbackRouteIfEmpty() { /* body not rendered: F5110 */ };
  closure_12 = function addRouteIfMissing() { /* body not rendered: F5111 */ };
  closure_13 = { jumpTo() { /* body not rendered: F5112 */ }, replace() { /* body not rendered: F5113 */ } };
  closure_14 = function getRouteHistory() { /* body not rendered: F5114 */ };
  closure_15 = function getHistoryRoutes() { /* body not rendered: F5115 */ };
  closure_16 = function ensureStateHistory() { /* body not rendered: F5116 */ };
  closure_17 = function changeIndex() { /* body not rendered: F5117 */ };
  closure_18 = _module1.extendRouter(_module.BaseRouter, tabRouterExtension, { type: "tab" });
}
