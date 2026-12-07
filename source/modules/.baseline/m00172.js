module.exports = function f174(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  const polyfillGlobal = require(8).polyfillGlobal;
  polyfillGlobal("XMLHttpRequest", function() { /* body not rendered: F2593 */ });
  polyfillGlobal("FormData", () => { /* body not rendered: F2594 */ });
  polyfillGlobal("fetch", () => { /* body not rendered: F2595 */ });
  polyfillGlobal("Headers", () => { /* body not rendered: F2596 */ });
  polyfillGlobal("Request", () => { /* body not rendered: F2597 */ });
  polyfillGlobal("Response", function() { /* body not rendered: F2598 */ });
  polyfillGlobal("WebSocket", function() { /* body not rendered: F2599 */ });
  polyfillGlobal("Blob", function() { /* body not rendered: F2600 */ });
  polyfillGlobal("File", function() { /* body not rendered: F2601 */ });
  polyfillGlobal("FileReader", function() { /* body not rendered: F2602 */ });
  polyfillGlobal("URL", function() { /* body not rendered: F2603 */ });
  polyfillGlobal("URLSearchParams", function() { /* body not rendered: F2604 */ });
  polyfillGlobal("AbortController", function() { /* body not rendered: F2605 */ });
  polyfillGlobal("AbortSignal", function() { /* body not rendered: F2606 */ });
}
