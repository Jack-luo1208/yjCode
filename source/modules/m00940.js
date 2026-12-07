module.exports = function f942(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _expo() {

  const tmp = closure_0(closure_1[0]);
  closure_129_0 = tmp;
  closure_2 = function _expo() {

  return closure_0;

};
  return tmp;

};
  closure_7 = function maybeHideSplashScreen() {

  const tmp = closure_6;
  if (!tmp) {
    closure_6 = true;
    const _requestAnimationFrame = requestAnimationFrame;
    closure_5 = requestAnimationFrame(function() {

  closure_13();

});
  }

};
  closure_8 = function cancelSplashScreenAnimationFrame() {

  if (closure_5 < undefined) {
    const _cancelAnimationFrame = cancelAnimationFrame;
    cancelAnimationFrame(closure_5);
    closure_5 = undefined;
  }

};
  closure_9 = function hide() {

  const obj = closure_3;
  if (closure_3) {
    obj.hide();
  }

};
  closure_10 = function hideAsync() {

  return BUILTIN_58(function anon_0_hideAsync() { /* body not rendered: F9379 */ }, this, arguments);

};
  closure_11 = function preventAutoHideAsync() {

  return BUILTIN_58(function anon_0_preventAutoHideAsync() { /* body not rendered: F9380 */ }, this, arguments);

};
  closure_12 = function _internal_preventAutoHideAsync() {

  return BUILTIN_58(function anon_2__internal_preventAutoHideAsync() { /* body not rendered: F9381 */ }, this, arguments);

};
  closure_13 = function _internal_maybeHideAsync() {

  return BUILTIN_58(function anon_0__internal_maybeHideAsync() { /* body not rendered: F9382 */ }, this, arguments);

};
  const obj = {};
  Object.defineProperty(obj, "_internal_maybeHideAsync", { get: function _internal_maybeHideAsync() {

  return closure_13;

}, set: undefined });
  Object.defineProperty(obj, "_internal_preventAutoHideAsync", { get: function _internal_preventAutoHideAsync() {

  return closure_12;

}, set: undefined });
  Object.defineProperty(obj, "cancelSplashScreenAnimationFrame", { get: function cancelSplashScreenAnimationFrame() {

  return closure_8;

}, set: undefined });
  Object.defineProperty(obj, "hide", { get: function hide() {

  return closure_9;

}, set: undefined });
  Object.defineProperty(obj, "hideAsync", { get: function hideAsync() {

  return closure_10;

}, set: undefined });
  Object.defineProperty(obj, "maybeHideSplashScreen", { get: function maybeHideSplashScreen() {

  return closure_7;

}, set: undefined });
  Object.defineProperty(obj, "preventAutoHideAsync", { get: function preventAutoHideAsync() {

  return closure_11;

}, set: undefined });
  for (const key10035 in obj) {
    let tmp2 = key10035;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10035).get;
    let definePropertyResult1 = defineProperty(exports, key10035, obj1);
    continue;
  }
  closure_3 = closure_2().requireOptionalNativeModule("ExpoSplashScreen");
  closure_4 = false;
  closure_6 = false;
}
