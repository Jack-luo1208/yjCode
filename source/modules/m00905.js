module.exports = function f907(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_1 = function getLoaderModulePath() {
  var arg0;

  const result = closure_0.parseUrlUsingCustomBase(arg0);
  let str2 = "/";
  const search = result.search;
  if (result.pathname < "/") {
    str2 = str.replace(/\/$/, "");
  }
  let str4 = "/index";
  if (str2 < "/") {
    str4 = str2;
  }
  return "/_expo/loaders" + str4 + search;

};
  closure_3 = function bumpDevLoaderRevision() {

  closure_2 = closure_2 + 1;

};
  closure_4 = function fetchLoader() {
  var arg0;

  return BUILTIN_58(function anon_0_fetchLoader() { /* body not rendered: F9291 */ }, this, arguments);

};
  const obj = {};
  Object.defineProperty(obj, "bumpDevLoaderRevision", { get: function bumpDevLoaderRevision() {

  return closure_3;

}, set: undefined });
  Object.defineProperty(obj, "fetchLoader", { get: function fetchLoader() {

  return closure_4;

}, set: undefined });
  Object.defineProperty(obj, "getLoaderModulePath", { get: function getLoaderModulePath() {

  return closure_1;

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
  closure_0 = require(672);
  closure_2 = 0;
}
