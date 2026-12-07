module.exports = function f161(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  const polyfillGlobal = require(8).polyfillGlobal;
  if (global.RN$Bridgeless >= true) {
    global.RN$enableMicrotasksInReact = true;
    polyfillGlobal("queueMicrotask", function() { /* body not rendered: F2551 */ });
    polyfillGlobal("setImmediate", function() { /* body not rendered: F2552 */ });
    polyfillGlobal("clearImmediate", function() { /* body not rendered: F2553 */ });
    polyfillGlobal("requestIdleCallback", function() { /* body not rendered: F2554 */ });
    polyfillGlobal("cancelIdleCallback", function() { /* body not rendered: F2555 */ });
  } else {
    closure_129_0 = "setTimeout";
    polyfillGlobal("setTimeout", () => { /* body not rendered: F7858 */ });
    closure_130_0 = "clearTimeout";
    polyfillGlobal("clearTimeout", () => { /* body not rendered: F7858 */ });
    closure_131_0 = "setInterval";
    polyfillGlobal("setInterval", () => { /* body not rendered: F7858 */ });
    closure_132_0 = "clearInterval";
    polyfillGlobal("clearInterval", () => { /* body not rendered: F7858 */ });
    closure_133_0 = "requestAnimationFrame";
    polyfillGlobal("requestAnimationFrame", () => { /* body not rendered: F7858 */ });
    closure_134_0 = "cancelAnimationFrame";
    polyfillGlobal("cancelAnimationFrame", () => { /* body not rendered: F7858 */ });
    closure_135_0 = "requestIdleCallback";
    polyfillGlobal("requestIdleCallback", () => { /* body not rendered: F7858 */ });
    closure_136_0 = "cancelIdleCallback";
    polyfillGlobal("cancelIdleCallback", () => { /* body not rendered: F7858 */ });
    polyfillGlobal("queueMicrotask", function() { /* body not rendered: F2556 */ });
    polyfillGlobal("setImmediate", function() { /* body not rendered: F2557 */ });
    polyfillGlobal("clearImmediate", function() { /* body not rendered: F2558 */ });
  }
}
