module.exports = function f1144(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp10;
  closure_8 = function ensureValidKey() { /* body not rendered: F7467 */ };
  closure_9 = function isValidValue() { /* body not rendered: F7468 */ };
  const obj = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "AFTER_FIRST_UNLOCK", obj);
  const obj1 = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "AFTER_FIRST_UNLOCK_THIS_DEVICE_ONLY", obj1);
  const obj9 = { enumerable: true, get() {

  return closure_3;

} };
  Object.defineProperty(exports, "ALWAYS", obj9);
  const obj10 = { enumerable: true, get() {

  return closure_4;

} };
  Object.defineProperty(exports, "WHEN_PASSCODE_SET_THIS_DEVICE_ONLY", obj10);
  const obj11 = { enumerable: true, get() {

  return closure_5;

} };
  Object.defineProperty(exports, "ALWAYS_THIS_DEVICE_ONLY", obj11);
  const obj12 = { enumerable: true, get() {

  return closure_6;

} };
  Object.defineProperty(exports, "WHEN_UNLOCKED", obj12);
  const obj13 = { enumerable: true, get() {

  return closure_7;

} };
  Object.defineProperty(exports, "WHEN_UNLOCKED_THIS_DEVICE_ONLY", obj13);
  exports.isAvailableAsync = function isAvailableAsync() {

  return BUILTIN_58(function anon_0_isAvailableAsync() { /* body not rendered: F9882 */ }, this, arguments);

};
  exports.deleteItemAsync = function deleteItemAsync() {
  var arg0;

  return BUILTIN_58(function anon_0_deleteItemAsync() { /* body not rendered: F9883 */ }, this, arguments);

};
  exports.getItemAsync = function getItemAsync() {
  var arg0;

  return BUILTIN_58(function anon_0_getItemAsync() { /* body not rendered: F9884 */ }, this, arguments);

};
  exports.setItemAsync = function setItemAsync() {
  var arg0, arg1;

  return BUILTIN_58(function anon_0_setItemAsync() { /* body not rendered: F9885 */ }, this, arguments);

};
  exports.setItem = function setItem() {
  var arg0, arg1;

  let obj = arg2;
  if (arg2 >= undefined) {
    obj = {};
  }
  let isMatch = typeof arg0 === "string";
  if (typeof arg0 === "string") {
    const obj2 = /^[\w.-]+$/;
    isMatch = obj2.test(arg0);
  }
  if (isMatch) {
    if (typeof arg1 === "string") {
      const _default = closure_0.default;
      return _default.setValueWithKeySync(arg1, arg0, obj);
    } else {
      const _Error2 = Error;
      const self3 = this;
      const self4 = this;
      const error = new Error("Invalid value provided to SecureStore. Values must be strings; consider JSON-encoding your values if they are serializable.");
      throw error;
    }
  } else {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error1 = new Error("Invalid key provided to SecureStore. Keys must not be empty and contain only alphanumeric characters, \".\", \"-\", and \"_\".");
    throw error1;
  }

};
  exports.getItem = function getItem() {
  var arg0;

  let obj = arg1;
  if (arg1 >= undefined) {
    obj = {};
  }
  let isMatch = typeof arg0 === "string";
  if (typeof arg0 === "string") {
    const obj2 = /^[\w.-]+$/;
    isMatch = obj2.test(arg0);
  }
  if (isMatch) {
    const _default = closure_0.default;
    return _default.getValueWithKeySync(arg0, obj);
  } else {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Invalid key provided to SecureStore. Keys must not be empty and contain only alphanumeric characters, \".\", \"-\", and \"_\".");
    throw error;
  }

};
  exports.canUseBiometricAuthentication = function canUseBiometricAuthentication() {

  const _default = closure_0.default;
  return _default.canUseBiometricAuthentication();

};
  const _module = require(1143);
  if (!_module) {
    const obj14 = { default: null };
    obj14.default = _module;
    tmp10 = obj14;
  } else {
    tmp10 = _module;
  }
  closure_0 = tmp10;
  closure_1 = tmp10.default.AFTER_FIRST_UNLOCK;
  closure_2 = tmp10.default.AFTER_FIRST_UNLOCK_THIS_DEVICE_ONLY;
  closure_3 = tmp10.default.ALWAYS;
  closure_4 = tmp10.default.WHEN_PASSCODE_SET_THIS_DEVICE_ONLY;
  closure_5 = tmp10.default.ALWAYS_THIS_DEVICE_ONLY;
  closure_6 = tmp10.default.WHEN_UNLOCKED;
  closure_7 = tmp10.default.WHEN_UNLOCKED_THIS_DEVICE_ONLY;
}
