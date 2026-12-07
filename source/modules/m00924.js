module.exports = function f926(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _jsxruntime() {

  const tmp = closure_0(closure_1[0]);
  closure_129_0 = tmp;
  closure_2 = function _jsxruntime() {

  return closure_0;

};
  return tmp;

};
  closure_3 = function _reactnative() {

  const tmp = closure_0(closure_1[1]);
  closure_129_0 = tmp;
  closure_3 = function _reactnative() {

  return closure_0;

};
  return tmp;

};
  closure_6 = function MaybeScreen() {
  var arg0;

  let active;
  let enabled;
  ({ enabled, active } = arg0);
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ enabled: 0, active: 0 }));
  const tmp3 = closure_4;
  let screensEnabledResult;
  if (closure_4 != null) {
    const screensEnabled = tmp3.screensEnabled;
    if (screensEnabled != null) {
      screensEnabledResult = screensEnabled();
    }
  }
  const jsx = closure_2().jsx;
  if (screensEnabledResult) {
    const obj1 = {};
    const Screen = tmp3.Screen;
    HermesBuiltin.arraySpread(obj1, arraySpreadResult);
    obj1.enabled = enabled;
    obj1.activityState = active;
    obj1.freezeOnBlur = false;
    return jsx(Screen, obj1);
  } else {
    const obj = {};
    const View = closure_3().View;
    HermesBuiltin.arraySpread(obj, arraySpreadResult);
    return jsx(View, obj);
  }

};
  const obj = {};
  Object.defineProperty(obj, "MaybeScreen", { get: function MaybeScreen() {

  return closure_6;

}, set: undefined });
  Object.defineProperty(obj, "MaybeScreenContainer", { get: function MaybeScreenContainer() {

  return closure_5;

}, set: undefined });
  (function _export() { /* body not rendered: F6380 */ })(exports, obj);
  closure_4 = require(754, "react-native-screens");
  closure_5 = function MaybeScreenContainer() {
  var arg0;

  const enabled = arg0.enabled;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ enabled: 0 }));
  const tmp3 = closure_4;
  let screensEnabledResult;
  if (closure_4 != null) {
    const screensEnabled = tmp3.screensEnabled;
    if (screensEnabled != null) {
      screensEnabledResult = screensEnabled();
    }
  }
  const jsx = closure_2().jsx;
  if (screensEnabledResult) {
    const obj1 = { enabled: null };
    obj1.enabled = enabled;
    const ScreenContainer = tmp3.ScreenContainer;
    HermesBuiltin.arraySpread(obj1, arraySpreadResult);
    return jsx(ScreenContainer, obj1);
  } else {
    const obj = {};
    const View = closure_3().View;
    HermesBuiltin.arraySpread(obj, arraySpreadResult);
    return jsx(View, obj);
  }

};
}
