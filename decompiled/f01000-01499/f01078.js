function f1078(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  closure_0 = arg1;
  closure_1 = arg6;
  closure_2 = function _expoconstants() { /* body not rendered: F7113 */ };
  closure_3 = function _reactnativescreens() { /* body not rendered: F7114 */ };
  closure_6 = function initScreensFeatureFlags() { /* body not rendered: F7115 */ };
  const obj = { enumerable: true, get() { /* body not rendered: F7116 */ } };
  Object.defineProperty(arg5, "initScreensFeatureFlags", obj);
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
