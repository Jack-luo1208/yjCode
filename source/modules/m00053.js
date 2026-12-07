module.exports = function f55(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let obj;
  try {
    closure_0 = require;
    closure_1 = dependencyMap;
    obj = {};
  } catch (e) {
    Object.defineProperty(obj, "BatchedBridge", { get: function BatchedBridge() {

  return closure_0(closure_1[0]).default;

}, set: undefined });
    Object.defineProperty(obj, "ExceptionsManager", { get: function ExceptionsManager() {

  return closure_0(closure_1[1]).default;

}, set: undefined });
    Object.defineProperty(obj, "Platform", { get: function Platform() {

  return closure_0(closure_1[2]).default;

}, set: undefined });
    Object.defineProperty(obj, "RCTEventEmitter", { get: function RCTEventEmitter() {

  return closure_0(closure_1[3]).default;

}, set: undefined });
    Object.defineProperty(obj, "ReactNativeFeatureFlags", { get: function ReactNativeFeatureFlags() {

  return closure_0(closure_1[4]);

}, set: undefined });
    Object.defineProperty(obj, "ReactNativeViewConfigRegistry", { get: function ReactNativeViewConfigRegistry() {

  return closure_0(closure_1[5]);

}, set: undefined });
    Object.defineProperty(obj, "TextInputState", { get: function TextInputState() {

  return closure_0(closure_1[6]).default;

}, set: undefined });
    Object.defineProperty(obj, "UIManager", { get: function UIManager() {

  return closure_0(closure_1[7]).default;

}, set: undefined });
    Object.defineProperty(obj, "fabricUIManager", { get: function fabricUIManager() {

  const obj = closure_0(closure_1[8]);
  return obj.getFabricUIManager();

}, set: undefined });
    Object.defineProperty(obj, "deepDiffer", { get: function deepDiffer() {

  return closure_0(closure_1[9]).default;

}, set: undefined });
    Object.defineProperty(obj, "deepFreezeAndThrowOnMutationInDev", { get: function deepFreezeAndThrowOnMutationInDev() {

  return closure_0(closure_1[10]).default;

}, set: undefined });
    Object.defineProperty(obj, "flattenStyle", { get: function flattenStyle() {

  return closure_0(closure_1[11]).default;

}, set: undefined });
    Object.defineProperty(obj, "ReactFiberErrorDialog", { get: function ReactFiberErrorDialog() {

  return closure_0(closure_1[12]).default;

}, set: undefined });
    Object.defineProperty(obj, "legacySendAccessibilityEvent", { get: function legacySendAccessibilityEvent() {

  return closure_0(closure_1[13]).default;

}, set: undefined });
    Object.defineProperty(obj, "RawEventEmitter", { get: function RawEventEmitter() {

  return closure_0(closure_1[14]).default;

}, set: undefined });
    Object.defineProperty(obj, "CustomEvent", { get: function CustomEvent() {

  return closure_0(closure_1[15]).default;

}, set: undefined });
    Object.defineProperty(obj, "createAttributePayload", { get: function createAttributePayload() {

  return closure_0(closure_1[16]).create;

}, set: undefined });
    Object.defineProperty(obj, "diffAttributePayloads", { get: function diffAttributePayloads() {

  return closure_0(closure_1[16]).diff;

}, set: undefined });
    Object.defineProperty(obj, "createPublicRootInstance", { get: function createPublicRootInstance() {

  return closure_0(closure_1[17]).createPublicRootInstance;

}, set: undefined });
    Object.defineProperty(obj, "createPublicInstance", { get: function createPublicInstance() {

  return closure_0(closure_1[17]).createPublicInstance;

}, set: undefined });
    Object.defineProperty(obj, "createPublicTextInstance", { get: function createPublicTextInstance() {

  return closure_0(closure_1[17]).createPublicTextInstance;

}, set: undefined });
    Object.defineProperty(obj, "getNativeTagFromPublicInstance", { get: function getNativeTagFromPublicInstance() {

  return closure_0(closure_1[17]).getNativeTagFromPublicInstance;

}, set: undefined });
    Object.defineProperty(obj, "getNodeFromPublicInstance", { get: function getNodeFromPublicInstance() {

  return closure_0(closure_1[17]).getNodeFromPublicInstance;

}, set: undefined });
    Object.defineProperty(obj, "getInternalInstanceHandleFromPublicInstance", { get: function getInternalInstanceHandleFromPublicInstance() {

  return closure_0(closure_1[17]).getInternalInstanceHandleFromPublicInstance;

}, set: undefined });
    Object.defineProperty(obj, "dispatchNativeEvent", { get: function dispatchNativeEvent() {

  return closure_0(closure_1[18]).default;

}, set: undefined });
    module.exports = obj;
  }
}
