module.exports = function f1143(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp5;
  closure_4 = function readItem() {
  var arg0;

  return BUILTIN_58(function anon_0_readItem() { /* body not rendered: F9863 */ }, this, arguments);

};
  closure_5 = function writeItem() {
  var arg0, arg1;

  return BUILTIN_58(function anon_0_writeItem() { /* body not rendered: F9864 */ }, this, arguments);

};
  closure_6 = function readProviderKeyIndex() {

  return BUILTIN_58(function anon_2_readProviderKeyIndex() { /* body not rendered: F9872 */ }, this, arguments);

};
  closure_7 = function writeProviderKeyIndex() {
  var arg0;

  return BUILTIN_58(function anon_0_writeProviderKeyIndex() { /* body not rendered: F9873 */ }, this, arguments);

};
  closure_9 = function providersFile() {

  const file = new closure_1.File(closure_1.Paths.document, closure_8);
  return file;

};
  closure_10 = function normalizeProvider() { /* body not rendered: F7450 */ };
  function clearProviders() {

  return BUILTIN_58(function anon_0_clearProviders() { /* body not rendered: F9877 */ }, this, arguments);

}
  closure_11 = clearProviders;
  const obj = { enumerable: true, get() {

  return closure_3;

} };
  Object.defineProperty(exports, "STORAGE_KEYS", obj);
  exports.getAccountId = function getAccountId() {

  return BUILTIN_58(function anon_0_getAccountId() { /* body not rendered: F9865 */ }, this, arguments);

};
  exports.saveAccountId = function saveAccountId() {
  var arg0;

  return BUILTIN_58(function anon_0_saveAccountId() { /* body not rendered: F9866 */ }, this, arguments);

};
  exports.getToken = function getToken() {

  return BUILTIN_58(function anon_0_getToken() { /* body not rendered: F9867 */ }, this, arguments);

};
  exports.saveToken = function saveToken() {
  var arg0;

  return BUILTIN_58(function anon_0_saveToken() { /* body not rendered: F9868 */ }, this, arguments);

};
  exports.saveProviderKey = function saveProviderKey() {
  var arg0, arg1;

  return BUILTIN_58(function anon_2_saveProviderKey() { /* body not rendered: F9869 */ }, this, arguments);

};
  exports.getProviderKey = function getProviderKey() {
  var arg0;

  return BUILTIN_58(function anon_0_getProviderKey() { /* body not rendered: F9870 */ }, this, arguments);

};
  exports.removeProviderKey = function removeProviderKey() {
  var arg0;

  return BUILTIN_58(function anon_2_removeProviderKey() { /* body not rendered: F9871 */ }, this, arguments);

};
  exports.loadProviders = function loadProviders() {

  return BUILTIN_58(function anon_2_loadProviders() { /* body not rendered: F9874 */ }, this, arguments);

};
  exports.saveProviders = function saveProviders() {
  var arg0;

  return BUILTIN_58(function anon_0_saveProviders() { /* body not rendered: F9876 */ }, this, arguments);

};
  exports.clearProviders = clearProviders;
  exports.maskKey = function maskKey() { /* body not rendered: F7453 */ };
  exports.getDeviceId = function getDeviceId() {

  return BUILTIN_58(function anon_0_getDeviceId() { /* body not rendered: F9878 */ }, this, arguments);

};
  const obj1 = { enumerable: true, get() {

  return closure_13;

} };
  Object.defineProperty(exports, "DEFAULT_PREFERENCES", obj1);
  exports.loadPreferences = function loadPreferences() {

  return BUILTIN_58(function anon_0_loadPreferences() { /* body not rendered: F9879 */ }, this, arguments);

};
  exports.savePreferences = function savePreferences() {
  var arg0;

  return BUILTIN_58(function anon_0_savePreferences() { /* body not rendered: F9880 */ }, this, arguments);

};
  exports.clearAllLocalData = function clearAllLocalData() {

  return BUILTIN_58(function anon_2_clearAllLocalData() { /* body not rendered: F9881 */ }, this, arguments);

};
  const _module = require(1142);
  closure_129_0 = _module;
  closure_129_1 = undefined;
  if (!_module) {
    const obj4 = {};
    closure_129_1 = obj4;
    if (_module) {
      const _Object = Object;
      const keys = Object.keys(_module);
      const item = keys.forEach(() => {
  var arg0;

  closure_0 = arg0;
  if (arg0 < "default") {
    const _Object = Object;
    let ownPropertyDescriptor = Object.getOwnPropertyDescriptor(closure_0, arg0);
    const _Object2 = Object;
    const tmp4 = closure_1;
    if (!ownPropertyDescriptor.get) {
      const obj = { enumerable: true, get: null };
      obj.get = function get() { /* body not rendered: F10918 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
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
