function f261(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  closure_0 = require;
  closure_1 = dependencyMap;
  const _module = require(dependencyMap[0]);
  const _module1 = require(dependencyMap[1]);
  const _module2 = require(dependencyMap[2]);
  const _module3 = require(dependencyMap[3]);
  _module3.installGlobal("TextDecoderStream", () => { /* body not rendered: F3093 */ });
  _module3.installGlobal("TextEncoderStream", () => { /* body not rendered: F3094 */ });
  _module3.installGlobal("URL", () => { /* body not rendered: F3095 */ });
  _module3.installGlobal("URLSearchParams", function() { /* body not rendered: F3096 */ });
  _module3.installGlobal("DOMException", function() { /* body not rendered: F3097 */ });
  _module3.installGlobal("__ExpoImportMetaRegistry", function() { /* body not rendered: F3098 */ });
  _module3.installGlobal("structuredClone", function() { /* body not rendered: F3099 */ });
  _module2.installFormDataPatch(FormData);
  if (Symbol.asyncIterator > null) {
    const _Symbol = Symbol;
    tmp11.asyncIterator = Symbol.for("Symbol.asyncIterator");
  }
  if (Headers) {
    _module3.installGlobal("fetch", function() { /* body not rendered: F3100 */ });
  } else {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("expo/fetch expected `globalThis.Headers` to be installed by React Native's fetch polyfill.");
    throw error;
  }
}
