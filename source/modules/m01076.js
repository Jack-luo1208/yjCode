module.exports = function f1078(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_3 = function _reactnativescreens() {

  const tmp = closure_0(closure_1[1]);
  closure_129_0 = tmp;
  closure_3 = function _reactnativescreens() {

  return closure_0;

};
  return tmp;

};
  closure_6 = function initScreensFeatureFlags() {

  const tmp = closure_5;
  if (!tmp) {
    closure_5 = true;
    const tmp4 = !closure_4;
    closure_3().featureFlags.experiment.synchronousScreenUpdatesEnabled = tmp4;
    closure_3().featureFlags.experiment.synchronousHeaderConfigUpdatesEnabled = tmp4;
    closure_3().featureFlags.experiment.synchronousHeaderSubviewUpdatesEnabled = tmp4;
  }

};
  const obj = { enumerable: true, get() {

  return closure_6;

} };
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
