module.exports = function f1063(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _expo() {

  const tmp = closure_0(closure_1[0]);
  closure_129_0 = tmp;
  closure_2 = function _expo() {

  return closure_0;

};
  return tmp;

};
  closure_7 = function getNavigationConfig() {
  var arg0, arg1, arg2;

  let notFound;
  let sitemap;
  ({ sitemap, notFound } = arg2);
  const reactNavigationConfig = closure_4.getReactNavigationConfig(arg0, arg1);
  if (sitemap < false) {
    let obj15;
    closure_129_0 = "_sitemap";
    const _Object = Object;
    const values = Object.values(reactNavigationConfig.screens);
    if (!values.some(function() {
  var arg0;

  let tmp2;
  if (typeof arg0 === "string") {
    tmp2 = arg0 === closure_0;
  } else {
    tmp2 = arg0.path === closure_0;
  }
  return tmp2;

})) {
      const SITEMAP_ROUTE_NAME = closure_3.SITEMAP_ROUTE_NAME;
      const obj1 = {};
      if (arg1) {
        obj1[SITEMAP_ROUTE_NAME] = "_sitemap";
        obj15 = obj1;
      } else {
        obj1[SITEMAP_ROUTE_NAME] = { path: "_sitemap" };
        obj15 = obj1;
      }
    }
    if (notFound < false) {
      let obj14;
      closure_130_0 = "*not-found";
      const _Object2 = Object;
      const values1 = Object.values(reactNavigationConfig.screens);
      if (!values1.some(function() { /* body not rendered: F9701 */ })) {
        const NOT_FOUND_ROUTE_NAME = closure_3.NOT_FOUND_ROUTE_NAME;
        const obj10 = {};
        if (arg1) {
          obj10[NOT_FOUND_ROUTE_NAME] = "*not-found";
          obj14 = obj10;
        } else {
          obj10[NOT_FOUND_ROUTE_NAME] = { path: "*not-found" };
          obj14 = obj10;
        }
      }
      const obj11 = { screens: null };
      const obj12 = {};
      const obj13 = { path: "" };
      const INTERNAL_SLOT_NAME = closure_3.INTERNAL_SLOT_NAME;
      HermesBuiltin.arraySpread(obj13, reactNavigationConfig);
      obj12[INTERNAL_SLOT_NAME] = obj13;
      HermesBuiltin.arraySpread(obj12, obj15);
      HermesBuiltin.arraySpread(obj12, obj14);
      obj11.screens = obj12;
      return obj11;
    }
    obj14 = {};
  }
  obj15 = {};

};
  closure_8 = function getLinkingConfig() {
  var arg0, arg1, arg2;

  let notFound;
  let redirects;
  let sitemap;
  let flag = arg2.metaOnly;
  if (flag >= undefined) {
    flag = true;
  }
  ({ serverUrl: closure_0, redirects } = arg2);
  closure_1 = redirects;
  const skipGenerated = arg2.skipGenerated;
  closure_3 = undefined;
  closure_4 = undefined;
  closure_5 = undefined;
  closure_2 = false;
  ({ sitemap, notFound } = arg2);
  const keys = arg1.keys();
  const found = keys.find(function() { /* body not rendered: F9698 */ });
  let tmp2;
  if (found) {
    tmp2 = arg1(found);
  }
  closure_4 = tmp2;
  let flag2 = false;
  const tmp3 = closure_7;
  if (!skipGenerated) {
    flag2 = sitemap;
  }
  const obj = { sitemap: flag2, notFound: null };
  let flag3 = false;
  if (!skipGenerated) {
    flag3 = notFound;
  }
  obj.notFound = flag3;
  const tmp3Result = tmp3(arg0, flag, obj);
  closure_5 = tmp3Result;
  const obj1 = { prefixes: [], config: tmp3Result, getInitialURL() { /* body not rendered: F9699 */ }, subscribe: closure_6.subscribe(tmp2, redirects), getStateFromPath: closure_6.getStateFromPath, getPathFromState() { /* body not rendered: F9700 */ } };
  return obj1;

};
  const obj = {};
  Object.defineProperty(obj, "getLinkingConfig", { get: function getLinkingConfig() {

  return closure_8;

}, set: undefined });
  Object.defineProperty(obj, "getNavigationConfig", { get: function getNavigationConfig() {

  return closure_7;

}, set: undefined });
  for (const key10020 in obj) {
    let tmp2 = key10020;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10020).get;
    let definePropertyResult1 = defineProperty(exports, key10020, obj1);
    continue;
  }
  closure_3 = require(669);
  closure_4 = require(1062);
  closure_5 = require(1029);
  closure_6 = require(1043);
}
