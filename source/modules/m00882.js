module.exports = function f884(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let fn;
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _expoconstants() {

  let tmp2;
  const tmp = closure_0(closure_1[0]);
  if (!tmp) {
    const obj = { default: null };
    obj.default = tmp;
    tmp2 = obj;
  } else {
    tmp2 = tmp;
  }
  closure_129_0 = tmp2;
  closure_2 = function _expoconstants() {

  return closure_0;

};
  return tmp2;

};
  closure_3 = function _reactnative() {

  const tmp = closure_0(closure_1[1]);
  closure_129_0 = tmp;
  closure_3 = function _reactnative() {

  return closure_0;

};
  return tmp;

};
  closure_5 = function shouldAppendSitemap() {

  const expoConfig = closure_2().default.expoConfig;
  let router;
  if (expoConfig != null) {
    const extra = expoConfig.extra;
    if (extra != null) {
      router = extra.router;
    }
  }
  let sitemap;
  if (router != null) {
    sitemap = router.sitemap;
  }
  return sitemap !== false;

};
  closure_6 = function shouldAppendNotFound() {

  const expoConfig = closure_2().default.expoConfig;
  let router;
  if (expoConfig != null) {
    const extra = expoConfig.extra;
    if (extra != null) {
      router = extra.router;
    }
  }
  let notFound;
  if (router != null) {
    notFound = router.notFound;
  }
  return notFound !== false;

};
  closure_7 = function shouldReactToColorSchemeChanges() {

  const expoConfig = closure_2().default.expoConfig;
  let router;
  if (expoConfig != null) {
    const extra = expoConfig.extra;
    if (extra != null) {
      router = extra.router;
    }
  }
  let adaptiveColors;
  if (router != null) {
    adaptiveColors = router.adaptiveColors;
  }
  return adaptiveColors !== false;

};
  closure_9 = function getRootStackRouteNames() {

  const tmp = closure_4;
  const items = [];
  items[0] = closure_4.INTERNAL_SLOT_NAME;
  const expoConfig = closure_2().default.expoConfig;
  let router;
  if (expoConfig != null) {
    const extra = expoConfig.extra;
    if (extra != null) {
      router = extra.router;
    }
  }
  let notFound;
  if (router != null) {
    notFound = router.notFound;
  }
  if (notFound < false) {
    items.push(tmp.NOT_FOUND_ROUTE_NAME);
  }
  const expoConfig2 = closure_2().default.expoConfig;
  let router1;
  if (expoConfig2 != null) {
    const extra2 = expoConfig2.extra;
    if (extra2 != null) {
      router1 = extra2.router;
    }
  }
  let sitemap;
  if (router1 != null) {
    sitemap = router1.sitemap;
  }
  if (sitemap < false) {
    items.push(tmp.SITEMAP_ROUTE_NAME);
  }
  return items;

};
  const obj = {};
  Object.defineProperty(obj, "getRootStackRouteNames", { get: function getRootStackRouteNames() {

  return closure_9;

}, set: undefined });
  Object.defineProperty(obj, "shouldAppendNotFound", { get: function shouldAppendNotFound() {

  return closure_6;

}, set: undefined });
  Object.defineProperty(obj, "shouldAppendSitemap", { get: function shouldAppendSitemap() {

  return closure_5;

}, set: undefined });
  Object.defineProperty(obj, "shouldReactToColorSchemeChanges", { get: function shouldReactToColorSchemeChanges() {

  return closure_7;

}, set: undefined });
  Object.defineProperty(obj, "useColorSchemeChangesIfNeeded", { get: function useColorSchemeChangesIfNeeded() {

  return closure_8;

}, set: undefined });
  for (const key10029 in obj) {
    let tmp5 = key10029;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10029).get;
    let definePropertyResult1 = defineProperty(exports, key10029, obj1);
    continue;
  }
  closure_4 = require(669);
  const expoConfig = closure_2().default.expoConfig;
  let router;
  if (expoConfig != null) {
    const extra = expoConfig.extra;
    if (extra != null) {
      router = extra.router;
    }
  }
  let adaptiveColors;
  if (router != null) {
    adaptiveColors = router.adaptiveColors;
  }
  if (adaptiveColors < false) {
    fn = closure_3().useColorScheme;
  } else {
    fn = () => { /* body not rendered: F6158 */ };
  }
  closure_8 = fn;
}
