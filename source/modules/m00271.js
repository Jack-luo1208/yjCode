module.exports = function f273(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let obj;
  try {
    closure_0 = require;
    closure_1 = dependencyMap;
    obj = {};
  } catch (e) {
    Object.defineProperty(obj, "AppContainer", { get: function AppContainer() {

  return closure_0(closure_1[0]).default;

}, set: undefined });
    Object.defineProperty(obj, "AssetSourceResolver", { get: function AssetSourceResolver() {

  return closure_0(closure_1[1]).default;

}, set: undefined });
    Object.defineProperty(obj, "customDirectEventTypes", { get: function customDirectEventTypes() {

  return closure_0(closure_1[2]).customDirectEventTypes;

}, set: undefined });
    Object.defineProperty(obj, "DevLoadingView", { get: function DevLoadingView() {

  return closure_0(closure_1[3]).default;

}, set: undefined });
    Object.defineProperty(obj, "getDevServer", { get: function getDevServer() {

  return closure_0(closure_1[4]).default;

}, set: undefined });
    Object.defineProperty(obj, "HMRClient", { get: function HMRClient() {

  return closure_0(closure_1[5]).default;

}, set: undefined });
    Object.defineProperty(obj, "NativeExceptionsManager", { get: function NativeExceptionsManager() {

  return closure_0(closure_1[6]).default;

}, set: undefined });
    Object.defineProperty(obj, "NativeRedBox", { get: function NativeRedBox() {

  return closure_0(closure_1[7]).default;

}, set: undefined });
    Object.defineProperty(obj, "NativeSourceCode", { get: function NativeSourceCode() {

  return closure_0(closure_1[8]).default;

}, set: undefined });
    Object.defineProperty(obj, "PressabilityDebugView", { get: function PressabilityDebugView() {

  return closure_0(closure_1[9]).PressabilityDebugView;

}, set: undefined });
    module.exports = obj;
  }
}
