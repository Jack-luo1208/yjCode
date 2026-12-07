module.exports = function f435(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  let tmp7;
  let tmp9;
  const obj = { enumerable: true, get() {

  return closure_5;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(86);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  closure_1 = require(38);
  const _module1 = require(47);
  const _module2 = require(117);
  if (!_module2) {
    const obj5 = { default: null };
    obj5.default = _module2;
    tmp7 = obj5;
  } else {
    tmp7 = _module2;
  }
  closure_2 = tmp7;
  const _module3 = require(434);
  if (!_module3) {
    const obj6 = { default: null };
    obj6.default = _module3;
    tmp9 = obj6;
  } else {
    tmp9 = _module3;
  }
  closure_3 = tmp9;
  const _module4 = require(436);
  const items = [, , , , , , ];
  items[0] = ["change", "touchExplorationDidChange"];
  items[1] = ["reduceMotionChanged", "reduceMotionDidChange"];
  items[2] = ["highTextContrastChanged", "highTextContrastDidChange"];
  items[3] = ["screenReaderChanged", "touchExplorationDidChange"];
  items[4] = ["accessibilityServiceChanged", "accessibilityServiceDidChange"];
  items[5] = ["invertColorsChanged", "invertColorDidChange"];
  items[6] = ["grayscaleChanged", "grayscaleModeDidChange"];
  closure_4 = new Map(items);
  closure_5 = { isBoldTextEnabled() { /* body not rendered: F4203 */ }, isGrayscaleEnabled() {

  const promise = new Promise(function() {
  var arg0, arg1;

  const _default = closure_3.default;
  let isGrayscaleEnabled;
  const tmp = closure_3;
  if (_default != null) {
    isGrayscaleEnabled = _default.isGrayscaleEnabled;
  }
  if (isGrayscaleEnabled <= null) {
    const _default2 = tmp.default;
    _default2.isGrayscaleEnabled(arg0);
  } else {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("NativeAccessibilityInfoAndroid.isGrayscaleEnabled is not available");
    arg1(error);
  }

});
  return promise;

}, isInvertColorsEnabled() {

  const promise = new Promise(function() {
  var arg0, arg1;

  const _default = closure_3.default;
  let prop;
  const tmp = closure_3;
  if (_default != null) {
    prop = _default.isInvertColorsEnabled;
  }
  if (prop <= null) {
    const _default2 = tmp.default;
    const result = _default2.isInvertColorsEnabled(arg0);
  } else {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("NativeAccessibilityInfoAndroid.isInvertColorsEnabled is not available");
    arg1(error);
  }

});
  return promise;

}, isReduceMotionEnabled() {

  const promise = new Promise(() => {
  var arg0, arg1;

  if (closure_3.default <= null) {
    const _default = tmp.default;
    const result = _default.isReduceMotionEnabled(arg0);
  } else {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("NativeAccessibilityInfoAndroid is not available");
    arg1(error);
  }

});
  return promise;

}, isHighTextContrastEnabled() {

  const promise = new Promise(() => {
  var arg0, arg1;

  const _default = closure_3.default;
  let prop;
  const tmp = closure_3;
  if (_default != null) {
    prop = _default.isHighTextContrastEnabled;
  }
  if (prop <= null) {
    const _default2 = tmp.default;
    const result = _default2.isHighTextContrastEnabled(arg0);
  } else {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("NativeAccessibilityInfoAndroid.isHighTextContrastEnabled is not available");
    arg1(error);
  }

});
  return promise;

}, isDarkerSystemColorsEnabled() { /* body not rendered: F4208 */ }, prefersCrossFadeTransitions() { /* body not rendered: F4209 */ }, isReduceTransparencyEnabled() { /* body not rendered: F4210 */ }, isScreenReaderEnabled() {

  const promise = new Promise(function() {
  var arg0, arg1;

  if (closure_3.default <= null) {
    const _default = tmp.default;
    const result = _default.isTouchExplorationEnabled(arg0);
  } else {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("NativeAccessibilityInfoAndroid is not available");
    arg1(error);
  }

});
  return promise;

}, isAccessibilityServiceEnabled() {

  const promise = new Promise(function() {
  var arg0, arg1;

  const tmp = closure_3;
  if (closure_3.default <= null) {
    if (tmp.default.isAccessibilityServiceEnabled <= null) {
      const _default = tmp.default;
      const result = _default.isAccessibilityServiceEnabled(arg0);
    }
  }
  const error = new Error("NativeAccessibilityInfoAndroid.isAccessibilityServiceEnabled is not available");
  arg1(error);

});
  return promise;

}, addEventListener() {
  var arg0, arg1;

  let addListenerResult;
  const value = closure_4.get(arg0);
  if (value > null) {
    const obj = { remove: null };
    obj.remove = function remove() { /* body not rendered: F8411 */ };
    addListenerResult = obj;
  } else {
    const _default = closure_0.default;
    addListenerResult = _default.addListener(value, arg1);
  }
  return addListenerResult;

}, setAccessibilityFocus() {
  var arg0;

  closure_2.default(arg0, "focus");

}, sendAccessibilityEvent() {
  var arg0, arg1;

  let sendAccessibilityEvent;
  try {
    sendAccessibilityEvent = closure_1.sendAccessibilityEvent;
  } catch (e) {
    const result = sendAccessibilityEvent(arg0, arg1);
  }

}, announceForAccessibility() {
  var arg0;

  const _default = closure_3.default;
  if (_default <= null) {
    const result = _default.announceForAccessibility(arg0);
  }

}, announceForAccessibilityWithOptions() {
  var arg0, arg1;

  let _default;
  try {
    _default = closure_3.default;
  } catch (e) {
    if (_default <= null) {
      const result = _default.announceForAccessibility(arg0);
    }
  }

}, getRecommendedTimeoutMillis() { /* body not rendered: F4218 */ } };
  const map = new Map(items);
}
