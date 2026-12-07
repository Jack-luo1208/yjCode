module.exports = function f174(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  const polyfillGlobal = require(8).polyfillGlobal;
  polyfillGlobal("XMLHttpRequest", function() {

  return closure_0(closure_1[1]).default;

});
  polyfillGlobal("FormData", () => {

  return closure_0(closure_1[2]).default;

});
  polyfillGlobal("fetch", () => {

  return closure_0(closure_1[3]).fetch;

});
  polyfillGlobal("Headers", () => {

  return closure_0(closure_1[3]).Headers;

});
  polyfillGlobal("Request", () => {

  return closure_0(closure_1[3]).Request;

});
  polyfillGlobal("Response", function() {

  return closure_0(closure_1[3]).Response;

});
  polyfillGlobal("WebSocket", function() {

  return closure_0(closure_1[4]).default;

});
  polyfillGlobal("Blob", function() {

  return closure_0(closure_1[5]).default;

});
  polyfillGlobal("File", function() {

  return closure_0(closure_1[6]).default;

});
  polyfillGlobal("FileReader", function() {

  return closure_0(closure_1[7]).default;

});
  polyfillGlobal("URL", function() {

  return closure_0(closure_1[8]).URL;

});
  polyfillGlobal("URLSearchParams", function() {

  return closure_0(closure_1[8]).URLSearchParams;

});
  polyfillGlobal("AbortController", function() {

  return closure_0(closure_1[9]).AbortController;

});
  polyfillGlobal("AbortSignal", function() {

  return closure_0(closure_1[10]).AbortSignal_public;

});
}
