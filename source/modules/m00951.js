module.exports = function f953(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = {};
  Object.defineProperty(obj, "StackRouter", { get: function StackRouter() {

  return closure_11;

}, set: undefined });
  Object.defineProperty(obj, "stackRouterOverride", { get: function stackRouterOverride() {

  try {
  } catch (e) {
    return closure_10;
  }

}, set: undefined });
  for (const key10015 in obj) {
    let tmp2 = key10015;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10015).get;
    let definePropertyResult1 = defineProperty(exports, key10015, obj1);
    continue;
  }
  closure_0 = require(627);
  const _module = require(633);
  closure_1 = _module;
  closure_2 = require(655);
  closure_3 = require(648);
  closure_4 = require(645);
  closure_5 = require(646);
  closure_6 = require(647);
  closure_7 = require(908);
  closure_8 = function getPreviewKey() { /* body not rendered: F6490 */ };
  closure_9 = function getZoomTransitionIdFromAction() { /* body not rendered: F6491 */ };
  closure_10 = function stackRouterOverride() { /* body not rendered: F6492 */ };
  closure_11 = _module.extendRouter(_module.StackRouter, () => {
  var arg0;

  const baseRouter = arg0.baseRouter;
  if (typeof closure_10 !== "function") {
    const merged = Object.assign();
  }
  closure_0 = baseRouter;
  return { getStateForAction() { /* body not rendered: F9401 */ } };

});
}
