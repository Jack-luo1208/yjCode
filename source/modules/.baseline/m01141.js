module.exports = function f1143(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp5;
  closure_4 = function readItem() { /* body not rendered: F7437 */ };
  closure_5 = function writeItem() { /* body not rendered: F7438 */ };
  closure_6 = function readProviderKeyIndex() { /* body not rendered: F7446 */ };
  closure_7 = function writeProviderKeyIndex() { /* body not rendered: F7447 */ };
  closure_9 = function providersFile() { /* body not rendered: F7448 */ };
  closure_10 = function normalizeProvider() { /* body not rendered: F7450 */ };
  function clearProviders() { /* body not rendered: F7452 */ }
  closure_11 = clearProviders;
  const obj = { enumerable: true, get() { /* body not rendered: F7458 */ } };
  Object.defineProperty(exports, "STORAGE_KEYS", obj);
  exports.getAccountId = function getAccountId() { /* body not rendered: F7439 */ };
  exports.saveAccountId = function saveAccountId() { /* body not rendered: F7440 */ };
  exports.getToken = function getToken() { /* body not rendered: F7441 */ };
  exports.saveToken = function saveToken() { /* body not rendered: F7442 */ };
  exports.saveProviderKey = function saveProviderKey() { /* body not rendered: F7443 */ };
  exports.getProviderKey = function getProviderKey() { /* body not rendered: F7444 */ };
  exports.removeProviderKey = function removeProviderKey() { /* body not rendered: F7445 */ };
  exports.loadProviders = function loadProviders() { /* body not rendered: F7449 */ };
  exports.saveProviders = function saveProviders() { /* body not rendered: F7451 */ };
  exports.clearProviders = clearProviders;
  exports.maskKey = function maskKey() { /* body not rendered: F7453 */ };
  exports.getDeviceId = function getDeviceId() { /* body not rendered: F7454 */ };
  const obj1 = { enumerable: true, get() { /* body not rendered: F7459 */ } };
  Object.defineProperty(exports, "DEFAULT_PREFERENCES", obj1);
  exports.loadPreferences = function loadPreferences() { /* body not rendered: F7455 */ };
  exports.savePreferences = function savePreferences() { /* body not rendered: F7456 */ };
  exports.clearAllLocalData = function clearAllLocalData() { /* body not rendered: F7457 */ };
  const _module = require(1142);
  closure_129_0 = _module;
  closure_129_1 = undefined;
  if (!_module) {
    const obj4 = {};
    closure_129_1 = obj4;
    if (_module) {
      const _Object = Object;
      const keys = Object.keys(_module);
      const item = keys.forEach(() => { /* body not rendered: F9862 */ });
    }
    obj4.default = _module;
    tmp5 = obj4;
  } else {
    tmp5 = _module;
  }
  closure_0 = tmp5;
  closure_1 = require(1123);
  closure_2 = require(1122);
  closure_3 = { accountId: "wb.accountId", token: "wb.token", preferences: "wb.preferences", deviceId: "wb.deviceId", providerKeyPrefix: "wb.providerKey.", providerKeyIndex: "wb.providerKeyIndex" };
  closure_8 = "workbuddy-providers.json";
  closure_12 = null;
  closure_13 = { appearance: "system", lang: "zh-CN", activeProviderId: "", activeModelId: "" };
}
