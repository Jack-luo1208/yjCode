module.exports = function f1078(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _expoconstants() { /* body not rendered: F7113 */ };
  closure_3 = function _reactnativescreens() { /* body not rendered: F7114 */ };
  closure_6 = function initScreensFeatureFlags() { /* body not rendered: F7115 */ };
  const obj = { enumerable: true, get() { /* body not rendered: F7116 */ } };
  Object.defineProperty(exports, "initScreensFeatureFlags", obj);
  const expoConfig = closure_2().default.expoConfig;
  let prop;
  if (expoConfig != null) {
    const extra = expoConfig.extra;
    if (extra != null) {
      const router = extra.router;
      if (router != null) {
        prop = router.disableSynchronousScreensUpdates;
      }
    }
  }
  closure_4 = prop;
  closure_5 = false;
  closure_3().featureFlags.experiment.iosPreventReattachmentOfDismissedScreens = true;
}
