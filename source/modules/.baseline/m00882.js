module.exports = function f884(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let fn;
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _expoconstants() { /* body not rendered: F6147 */ };
  closure_3 = function _reactnative() { /* body not rendered: F6148 */ };
  closure_5 = function shouldAppendSitemap() { /* body not rendered: F6149 */ };
  closure_6 = function shouldAppendNotFound() { /* body not rendered: F6150 */ };
  closure_7 = function shouldReactToColorSchemeChanges() { /* body not rendered: F6151 */ };
  closure_9 = function getRootStackRouteNames() { /* body not rendered: F6152 */ };
  const obj = {};
  Object.defineProperty(obj, "getRootStackRouteNames", { get: function getRootStackRouteNames() { /* body not rendered: F6153 */ }, set: undefined });
  Object.defineProperty(obj, "shouldAppendNotFound", { get: function shouldAppendNotFound() { /* body not rendered: F6154 */ }, set: undefined });
  Object.defineProperty(obj, "shouldAppendSitemap", { get: function shouldAppendSitemap() { /* body not rendered: F6155 */ }, set: undefined });
  Object.defineProperty(obj, "shouldReactToColorSchemeChanges", { get: function shouldReactToColorSchemeChanges() { /* body not rendered: F6156 */ }, set: undefined });
  Object.defineProperty(obj, "useColorSchemeChangesIfNeeded", { get: function useColorSchemeChangesIfNeeded() { /* body not rendered: F6157 */ }, set: undefined });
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
