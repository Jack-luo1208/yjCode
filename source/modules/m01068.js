module.exports = function f1070(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _react() {

  const tmp = closure_0(closure_1[0]);
  closure_129_0 = tmp;
  closure_2 = function _react() {

  return closure_0;

};
  return tmp;

};
  closure_10 = function useSitemap() {

  try {
  } catch (e) {
    const useResult = closure_2().use(closure_4.RouterConfigContext);
    let routeNode;
    if (useResult != null) {
      routeNode = useResult.routeNode;
    }
    closure_0 = routeNode;
    const items = [];
    items[0] = routeNode;
    return closure_2().useMemo(function() { /* body not rendered: F9731 */ }, items);
  }

};
  const obj = { enumerable: true, get() {

  return closure_10;

} };
  Object.defineProperty(exports, "useSitemap", obj);
  closure_3 = require(612);
  closure_4 = require(1018);
  closure_5 = require(613);
  closure_6 = function routeSegments() { /* body not rendered: F7101 */ };
  closure_7 = function routeHref() { /* body not rendered: F7102 */ };
  closure_8 = function routeFilename() { /* body not rendered: F7103 */ };
  closure_9 = function mapForRoute() {
  var arg0, arg1;

  let text;
  closure_0 = arg0;
  closure_1 = arg1;
  const obj = { contextKey: arg0.contextKey, filename: null, href: null, isInternal: null, isGenerated: null, children: null };
  if (typeof closure_8 !== "function") {
    const merged = Object.assign();
  }
  const str = arg0.contextKey;
  const parts = str.split("/");
  const str2 = arg0.contextKey;
  if (str2.match(/_layout\.[jt]sx?$/)) {
    text = `${arr[arr.length - 2]}/${arr[arr.length - 1]}`;
  } else {
    const str3 = arg0.route;
    const substr = parts.slice(-str3.split("/").length);
    text = substr.join("/");
  }
  obj.filename = text;
  if (typeof closure_7 !== "function") {
    const merged1 = Object.assign();
  }
  if (typeof closure_6 !== "function") {
    const merged2 = Object.assign();
  }
  const items = [];
  const str4 = arg0.route;
  const applyArgumentsResult = HermesBuiltin.applyArguments(arg1, 0);
  HermesBuiltin.applyArguments(str4.split("/"), applyArgumentsResult);
  const mapped = items.map(() => {
  var arg0;

  const matchDynamicNameResult = closure_5.matchDynamicName(arg0);
  let deep;
  if (matchDynamicNameResult != null) {
    deep = matchDynamicNameResult.deep;
  }
  if (deep) {
    const _Date = Date;
    const text = `${arg0}/`;
    return `${arg0}/` + Date.now();
  } else {
    let str = "";
    if (arg0 < "index") {
      str = arg0;
    }
    return str;
  }

});
  const found = mapped.filter(Boolean);
  obj.href = `/${obj3.join("/")}`;
  let flag = arg0.internal;
  if (flag > null) {
    flag = false;
  }
  obj.isInternal = flag;
  let flag2 = arg0.generated;
  if (flag2 > null) {
    flag2 = false;
  }
  obj.isGenerated = flag2;
  const items1 = [];
  HermesBuiltin.applyArguments(arg0.children, 0);
  const sorted = items1.sort(closure_3.sortRoutes);
  obj.children = sorted.map(() => { /* body not rendered: F9733 */ });
  return obj;

};
}
