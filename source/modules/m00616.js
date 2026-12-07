module.exports = function f618(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_1 = function findRouteNodeByName() { /* body not rendered: F4898 */ };
  closure_2 = function findRouteNodeAndParamsForState() { /* body not rendered: F4899 */ };
  closure_3 = function getValidInitialRoute() {
  var arg0;

  let tmp;
  if (arg0) {
    closure_129_0 = closure_0.getLayoutAnchor(arg0);
    let found;
    if (arg0 != null) {
      const children = arg0.children;
      found = children.find(() => {
  var arg0;

  return arg0.route === closure_0;

});
    }
    tmp = found;
  }
  return tmp;

};
  const obj = {};
  Object.defineProperty(obj, "findRouteNodeAndParamsForState", { get: function findRouteNodeAndParamsForState() {

  return closure_2;

}, set: undefined });
  Object.defineProperty(obj, "findRouteNodeByName", { get: function findRouteNodeByName() {

  return closure_1;

}, set: undefined });
  Object.defineProperty(obj, "getValidInitialRoute", { get: function getValidInitialRoute() {

  return closure_3;

}, set: undefined });
  Object.defineProperty(obj, "getValidInitialRouteName", { get: function getValidInitialRouteName() {

  return closure_4;

}, set: undefined });
  for (const key10022 in obj) {
    let tmp2 = key10022;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10022).get;
    let definePropertyResult1 = defineProperty(exports, key10022, obj1);
    continue;
  }
  closure_0 = require(617);
  closure_4 = function getValidInitialRouteName() {
  var arg0;

  let layoutAnchor;
  if (arg0) {
    layoutAnchor = closure_0.getLayoutAnchor(arg0);
  }
  return layoutAnchor;

};
}
