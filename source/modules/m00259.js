module.exports = function f261(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  const _module = require(260);
  const _module1 = require(262);
  const _module2 = require(263);
  const _module3 = require(264);
  _module3.installGlobal("TextDecoderStream", () => {

  return closure_0(closure_1[4]).TextDecoderStream;

});
  _module3.installGlobal("TextEncoderStream", () => {

  return closure_0(closure_1[4]).TextEncoderStream;

});
  _module3.installGlobal("URL", () => {

  return closure_0(closure_1[5]).URL;

});
  _module3.installGlobal("URLSearchParams", function() {

  return closure_0(closure_1[5]).URLSearchParams;

});
  _module3.installGlobal("DOMException", function() {

  return closure_0(closure_1[6]).DOMException;

});
  _module3.installGlobal("__ExpoImportMetaRegistry", function() {

  return closure_0(closure_1[7]).ImportMetaRegistry;

});
  _module3.installGlobal("structuredClone", function() {

  return closure_0(closure_1[8]).default;

});
  _module2.installFormDataPatch(FormData);
  if (Symbol.asyncIterator > null) {
    const _Symbol = Symbol;
    tmp11.asyncIterator = Symbol.for("Symbol.asyncIterator");
  }
  if (Headers) {
    _module3.installGlobal("fetch", function() {

  return closure_0(closure_1[9]).fetch;

});
  } else {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("expo/fetch expected `globalThis.Headers` to be installed by React Native's fetch polyfill.");
    throw error;
  }
}
