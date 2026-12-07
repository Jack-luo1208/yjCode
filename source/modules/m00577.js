module.exports = function f579(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp5;
  const obj = { enumerable: true, get() {

  return closure_3;

} };
  Object.defineProperty(exports, "IS_ENV_WITH_LOCAL_ASSETS", obj);
  exports.getLocalAssets = function getLocalAssets() {

  let localAssets;
  if (closure_2 != null) {
    localAssets = closure_2.localAssets;
  }
  if (localAssets > null) {
    localAssets = {};
  }
  return localAssets;

};
  exports.getManifest2 = function getManifest2() {

  return closure_0.default.__unsafeNoWarnManifest2;

};
  const obj1 = { enumerable: true, get() {

  return closure_4;

} };
  Object.defineProperty(exports, "manifestBaseUrl", obj1);
  const _module = require(578);
  if (!_module) {
    const obj6 = { default: null };
    obj6.default = _module;
    tmp5 = obj6;
  } else {
    tmp5 = _module;
  }
  closure_0 = tmp5;
  const _module1 = require(291);
  closure_1 = _module1;
  const _module2 = require(581);
  const result = _module1.requireOptionalNativeModule("ExpoUpdates");
  closure_2 = result;
  let isEnabled;
  const tmp7 = (function() {

  return closure_1.requireNativeModule("ExpoGo");

})();
  if (result != null) {
    isEnabled = result.isEnabled;
  }
  let prop;
  const tmp9 = !isEnabled;
  if (result != null) {
    prop = result.isUsingEmbeddedAssets;
  }
  closure_3 = tmp7 != null || !tmp9 && !prop;
  let manifestBaseUrl = null;
  const tmp11 = !tmp9 && !prop;
  if (tmp5.default.experienceUrl) {
    manifestBaseUrl = _module2.getManifestBaseUrl(tmp5.default.experienceUrl);
  }
  closure_4 = manifestBaseUrl;
}
