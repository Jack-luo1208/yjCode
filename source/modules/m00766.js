module.exports = function f768(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() {

  return closure_10;

} };
  Object.defineProperty(exports, "default", obj);
  const obj1 = { enumerable: true, get() {

  return closure_0;

} };
  Object.defineProperty(exports, "compatibilityFlags", obj1);
  const obj7 = { enumerable: true, get() {

  return closure_9;

} };
  Object.defineProperty(exports, "featureFlags", obj7);
  closure_0 = { isNewBackTitleImplementation: true, usesHeaderFlexboxImplementation: true, usesNewAndroidHeaderHeightImplementation: true, usesStableTabsApi: true };
  closure_1 = { experiment: { synchronousScreenUpdatesEnabled: true, synchronousHeaderConfigUpdatesEnabled: true, synchronousHeaderSubviewUpdatesEnabled: true, androidLegacyTopInsetBehavior: false, androidResetScreenShadowStateOnOrientationChangeEnabled: true, iosOrientationInheritanceFixEnabled: true }, stable: { debugLogging: false } };
  closure_129_0 = "synchronousScreenUpdatesEnabled";
  closure_129_1 = true;
  closure_2 = { get() { /* body not rendered: F9013 */ }, set() { /* body not rendered: F9014 */ } };
  closure_130_0 = "synchronousHeaderConfigUpdatesEnabled";
  closure_130_1 = true;
  closure_3 = { get() { /* body not rendered: F9013 */ }, set() { /* body not rendered: F9014 */ } };
  closure_131_0 = "synchronousHeaderSubviewUpdatesEnabled";
  closure_131_1 = true;
  closure_4 = { get() { /* body not rendered: F9013 */ }, set() { /* body not rendered: F9014 */ } };
  closure_132_0 = "androidLegacyTopInsetBehavior";
  closure_132_1 = false;
  closure_5 = { get() { /* body not rendered: F9013 */ }, set() { /* body not rendered: F9014 */ } };
  closure_133_0 = "androidResetScreenShadowStateOnOrientationChangeEnabled";
  closure_133_1 = true;
  closure_6 = { get() { /* body not rendered: F9013 */ }, set() { /* body not rendered: F9014 */ } };
  closure_134_0 = "iosOrientationInheritanceFixEnabled";
  closure_134_1 = true;
  closure_7 = { get() { /* body not rendered: F9013 */ }, set() { /* body not rendered: F9014 */ } };
  closure_8 = { get() {

  return closure_1.stable.debugLogging;

}, set() {
  var arg0;

  const tmp = closure_1;
  if (arg0 < closure_1.stable.debugLogging) {
    if (tmp.stable.debugLogging < false) {
      const _console = console;
      const _HermesInternal = HermesInternal;
      console.error("[RNScreens] " + "debugLogging" + " feature flag modified for a second time; this might lead to unexpected effects");
    }
  }
  tmp.stable.debugLogging = arg0;

} };
  const obj8 = { experiment: null, stable: null };
  const obj9 = {};
  Object.defineProperty(obj9, "synchronousScreenUpdatesEnabled", { get: function synchronousScreenUpdatesEnabled() {

  return closure_2.get();

}, set: function synchronousScreenUpdatesEnabled() {
  var arg0;

  const result = closure_2.set(arg0);

} });
  Object.defineProperty(obj9, "synchronousHeaderConfigUpdatesEnabled", { get: function synchronousHeaderConfigUpdatesEnabled() {

  return closure_3.get();

}, set: function synchronousHeaderConfigUpdatesEnabled() {
  var arg0;

  const result = closure_3.set(arg0);

} });
  Object.defineProperty(obj9, "synchronousHeaderSubviewUpdatesEnabled", { get: function synchronousHeaderSubviewUpdatesEnabled() {

  return closure_4.get();

}, set: function synchronousHeaderSubviewUpdatesEnabled() {
  var arg0;

  const result = closure_4.set(arg0);

} });
  Object.defineProperty(obj9, "androidLegacyTopInsetBehavior", { get: function androidLegacyTopInsetBehavior() {

  return closure_5.get();

}, set: function androidLegacyTopInsetBehavior() {
  var arg0;

  const result = closure_5.set(arg0);

} });
  Object.defineProperty(obj9, "androidResetScreenShadowStateOnOrientationChangeEnabled", { get: function androidResetScreenShadowStateOnOrientationChangeEnabled() {

  return closure_6.get();

}, set: function androidResetScreenShadowStateOnOrientationChangeEnabled() {
  var arg0;

  const result = closure_6.set(arg0);

} });
  Object.defineProperty(obj9, "iosOrientationInheritanceFixEnabled", { get: function iosOrientationInheritanceFixEnabled() {

  return closure_7.get();

}, set: function iosOrientationInheritanceFixEnabled() {
  var arg0;

  const result = closure_7.set(arg0);

} });
  Object.defineProperty(obj9, "iosPreventReattachmentOfDismissedScreens", { get: function iosPreventReattachmentOfDismissedScreens() { /* body not rendered: F5710 */ }, set: function iosPreventReattachmentOfDismissedScreens() { /* body not rendered: F5711 */ } });
  Object.defineProperty(obj9, "iosPreventReattachmentOfDismissedModals", { get: function iosPreventReattachmentOfDismissedModals() { /* body not rendered: F5712 */ }, set: function iosPreventReattachmentOfDismissedModals() { /* body not rendered: F5713 */ } });
  Object.defineProperty(obj9, "ios26AllowInteractionsDuringTransition", { get: function ios26AllowInteractionsDuringTransition() { /* body not rendered: F5714 */ }, set: function ios26AllowInteractionsDuringTransition() { /* body not rendered: F5715 */ } });
  obj8.experiment = obj9;
  const obj10 = {};
  Object.defineProperty(obj10, "debugLogging", { get: function debugLogging() {

  return closure_8.get();

}, set: function debugLogging() {
  var arg0;

  const result = closure_8.set(arg0);

} });
  obj8.stable = obj10;
  closure_9 = obj8;
  closure_10 = obj8;
}
