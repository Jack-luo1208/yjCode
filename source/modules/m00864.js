module.exports = function f866(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _reactnative() {

  const tmp = closure_0(closure_1[0]);
  closure_129_0 = tmp;
  closure_2 = function _reactnative() {

  return closure_0;

};
  return tmp;

};
  closure_4 = function enableLegacyHeaderAppearance() {

  closure_3 = true;

};
  closure_5 = function isLegacyHeaderAppearanceEnabled() {

  return closure_3;

};
  closure_6 = function getPlatformHeaderTransparent() {
  var arg0;

  let selectResult = arg0;
  if (typeof arg0 === "object") {
    const Platform = closure_2().Platform;
    selectResult = Platform.select(arg0);
  }
  return selectResult;

};
  const obj = {};
  Object.defineProperty(obj, "enableLegacyHeaderAppearance", { get: function enableLegacyHeaderAppearance() {

  return closure_4;

}, set: undefined });
  Object.defineProperty(obj, "getPlatformHeaderTransparent", { get: function getPlatformHeaderTransparent() {

  return closure_6;

}, set: undefined });
  Object.defineProperty(obj, "isLegacyHeaderAppearanceEnabled", { get: function isLegacyHeaderAppearanceEnabled() {

  return closure_5;

}, set: undefined });
  for (const key10023 in obj) {
    let tmp2 = key10023;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10023).get;
    let definePropertyResult1 = defineProperty(exports, key10023, obj1);
    continue;
  }
  closure_3 = false;
}
