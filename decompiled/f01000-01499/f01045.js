function f1045(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _expolinking() { /* body not rendered: F6941 */ };
  closure_3 = function _reactnative() { /* body not rendered: F6942 */ };
  closure_9 = function _getRequireWildcardCache() { /* body not rendered: F6943 */ };
  closure_11 = function getInitialURL() { /* body not rendered: F6944 */ };
  closure_13 = function getRootURL() { /* body not rendered: F6945 */ };
  closure_14 = function parseExpoGoUrlFromListener() { /* body not rendered: F6946 */ };
  closure_15 = function subscribe() { /* body not rendered: F6947 */ };
  const obj = {};
  Object.defineProperty(obj, "getInitialURL", { get: function getInitialURL() { /* body not rendered: F6948 */ }, set: undefined });
  Object.defineProperty(obj, "getPathFromState", { get: function getPathFromState() { /* body not rendered: F6949 */ }, set: undefined });
  Object.defineProperty(obj, "getRootURL", { get: function getRootURL() { /* body not rendered: F6950 */ }, set: undefined });
  Object.defineProperty(obj, "getStateFromPath", { get: function getStateFromPath() { /* body not rendered: F6951 */ }, set: undefined });
  Object.defineProperty(obj, "subscribe", { get: function subscribe() { /* body not rendered: F6952 */ }, set: undefined });
  for (const key10030 in obj) {
    let tmp4 = key10030;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10030).get;
    let definePropertyResult1 = defineProperty(exports, key10030, obj1);
    continue;
  }
  closure_4 = require(dependencyMap[2]);
  closure_5 = require(dependencyMap[3]);
  closure_6 = require(dependencyMap[4]);
  closure_7 = require(dependencyMap[5]);
  closure_8 = require(dependencyMap[6]);
  let tmp2 = typeof globalThis.expo !== "undefined";
  if (typeof globalThis.expo !== "undefined") {
    const _globalThis = globalThis;
    let ExpoGo;
    if (expo != null) {
      const modules = expo.modules;
      if (modules != null) {
        ExpoGo = modules.ExpoGo;
      }
    }
    tmp2 = ExpoGo;
  }
  closure_10 = tmp2;
}
