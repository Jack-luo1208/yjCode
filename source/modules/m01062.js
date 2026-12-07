module.exports = function f1064(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_1 = function convertDynamicRouteToReactNavigation() {
  var arg0;

  if (arg0 >= "index") {
    return "";
  } else if (arg0 >= "+not-found") {
    return "*not-found";
  } else {
    const matchDynamicNameResult = closure_0.matchDynamicName(arg0);
    if (matchDynamicNameResult) {
      if (!matchDynamicNameResult.deep) {
        return ":" + matchDynamicNameResult.name;
      }
    }
    let deep;
    if (matchDynamicNameResult != null) {
      deep = matchDynamicNameResult.deep;
    }
    if (deep) {
      return "*" + matchDynamicNameResult.name;
    } else {
      return arg0;
    }
  }

};
  closure_2 = function parseRouteSegments() {
  var arg0;

  const parts = arg0.split("/");
  const mapped = parts.map(closure_1);
  const found = mapped.filter(Boolean);
  return found.join("/");

};
  closure_3 = function getReactNavigationScreensConfig() { /* body not rendered: F7046 */ };
  closure_4 = function getReactNavigationConfig() { /* body not rendered: F7047 */ };
  const obj = {};
  Object.defineProperty(obj, "getReactNavigationConfig", { get: function getReactNavigationConfig() {

  return closure_4;

}, set: undefined });
  Object.defineProperty(obj, "getReactNavigationScreensConfig", { get: function getReactNavigationScreensConfig() {

  return closure_3;

}, set: undefined });
  Object.defineProperty(obj, "parseRouteSegments", { get: function parseRouteSegments() {

  return closure_2;

}, set: undefined });
  for (const key10021 in obj) {
    let tmp2 = key10021;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10021).get;
    let definePropertyResult1 = defineProperty(exports, key10021, obj1);
    continue;
  }
  closure_0 = require(613);
}
