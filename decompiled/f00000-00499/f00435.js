function f435(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let tmp4;
  let tmp7;
  let tmp9;
  const obj = { enumerable: true, get() { /* body not rendered: F4202 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(dependencyMap[0]);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  closure_1 = require(dependencyMap[1]);
  const _module1 = require(dependencyMap[2]);
  const _module2 = require(dependencyMap[3]);
  if (!_module2) {
    const obj5 = { default: null };
    obj5.default = _module2;
    tmp7 = obj5;
  } else {
    tmp7 = _module2;
  }
  closure_2 = tmp7;
  const _module3 = require(dependencyMap[4]);
  if (!_module3) {
    const obj6 = { default: null };
    obj6.default = _module3;
    tmp9 = obj6;
  } else {
    tmp9 = _module3;
  }
  closure_3 = tmp9;
  const _module4 = require(dependencyMap[5]);
  const items = [, , , , , , ];
  items[0] = ["change", "touchExplorationDidChange"];
  items[1] = ["reduceMotionChanged", "reduceMotionDidChange"];
  items[2] = ["highTextContrastChanged", "highTextContrastDidChange"];
  items[3] = ["screenReaderChanged", "touchExplorationDidChange"];
  items[4] = ["accessibilityServiceChanged", "accessibilityServiceDidChange"];
  items[5] = ["invertColorsChanged", "invertColorDidChange"];
  items[6] = ["grayscaleChanged", "grayscaleModeDidChange"];
  closure_4 = new Map(items);
  closure_5 = { isBoldTextEnabled() { /* body not rendered: F4203 */ }, isGrayscaleEnabled() { /* body not rendered: F4204 */ }, isInvertColorsEnabled() { /* body not rendered: F4205 */ }, isReduceMotionEnabled() { /* body not rendered: F4206 */ }, isHighTextContrastEnabled() { /* body not rendered: F4207 */ }, isDarkerSystemColorsEnabled() { /* body not rendered: F4208 */ }, prefersCrossFadeTransitions() { /* body not rendered: F4209 */ }, isReduceTransparencyEnabled() { /* body not rendered: F4210 */ }, isScreenReaderEnabled() { /* body not rendered: F4211 */ }, isAccessibilityServiceEnabled() { /* body not rendered: F4212 */ }, addEventListener() { /* body not rendered: F4213 */ }, setAccessibilityFocus() { /* body not rendered: F4214 */ }, sendAccessibilityEvent() { /* body not rendered: F4215 */ }, announceForAccessibility() { /* body not rendered: F4216 */ }, announceForAccessibilityWithOptions() { /* body not rendered: F4217 */ }, getRecommendedTimeoutMillis() { /* body not rendered: F4218 */ } };
  const map = new Map(items);
}
