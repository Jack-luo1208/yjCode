module.exports = function f1148(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp5;
  closure_0 = exports;
  const obj = { enumerable: true, get() {

  return closure_6.ClipboardPasteButton;

} };
  Object.defineProperty(exports, "ClipboardPasteButton", obj);
  exports.getStringAsync = function getStringAsync() {

  return BUILTIN_58(function anon_0_getStringAsync() { /* body not rendered: F9916 */ }, this, arguments);

};
  exports.setStringAsync = function setStringAsync() {
  var arg0;

  return BUILTIN_58(function anon_0_setStringAsync() { /* body not rendered: F9917 */ }, this, arguments);

};
  exports.hasStringAsync = function hasStringAsync() {

  if (closure_3.default.hasStringAsync) {
    const _default = closure_3.default;
    return _default.hasStringAsync();
  } else {
    const self = this;
    const self2 = this;
    const unavailabilityError = new closure_1.UnavailabilityError("Clipboard", "hasStringAsync");
    throw unavailabilityError;
  }

};
  exports.getUrlAsync = function getUrlAsync() {

  return BUILTIN_58(function anon_0_getUrlAsync() { /* body not rendered: F9918 */ }, this, arguments);

};
  exports.setUrlAsync = function setUrlAsync() {
  var arg0;

  return BUILTIN_58(function anon_0_setUrlAsync() { /* body not rendered: F9919 */ }, this, arguments);

};
  exports.hasUrlAsync = function hasUrlAsync() {

  return BUILTIN_58(function anon_0_hasUrlAsync() { /* body not rendered: F9920 */ }, this, arguments);

};
  exports.getImageAsync = function getImageAsync() {
  var arg0;

  return BUILTIN_58(function anon_0_getImageAsync() { /* body not rendered: F9921 */ }, this, arguments);

};
  exports.setImageAsync = function setImageAsync() {
  var arg0;

  return BUILTIN_58(function anon_0_setImageAsync() { /* body not rendered: F9922 */ }, this, arguments);

};
  exports.hasImageAsync = function hasImageAsync() {

  return BUILTIN_58(function anon_0_hasImageAsync() { /* body not rendered: F9923 */ }, this, arguments);

};
  exports.addClipboardListener = function addClipboardListener() {
  var arg0;

  const _default = closure_3.default;
  return _default.addListener(closure_2.clipboardEventName, arg0);

};
  exports.removeClipboardListener = function removeClipboardListener() { /* body not rendered: F7491 */ };
  const obj1 = { enumerable: true, get() {

  return closure_7;

} };
  Object.defineProperty(exports, "isPasteButtonAvailable", obj1);
  closure_1 = require(256);
  const _module = require(1147);
  closure_2 = _module;
  if (!_module) {
    const obj4 = { default: null };
    obj4.default = _module;
    tmp5 = obj4;
  } else {
    tmp5 = _module;
  }
  closure_3 = tmp5;
  closure_4 = require(1148);
  const _module1 = require(1149);
  closure_5 = _module1;
  const keys = Object.keys(_module1);
  const item = keys.forEach(() => {
  var arg0;

  closure_0 = arg0;
  if (arg0 < "default") {
    const _Object = Object;
    const call = hasOwnProperty.call;
    const tmp3 = closure_0;
    if (!(tmp == call ? hasOwnProperty(arg0) : call(tmp3, arg0))) {
      const _Object2 = Object;
      const obj = { enumerable: true, get: null };
      obj.get = function get() { /* body not rendered: F9924 */ };
      Object.defineProperty(tmp3, arg0, obj);
    }
  }

});
  closure_6 = require(1150);
  closure_7 = false;
}
