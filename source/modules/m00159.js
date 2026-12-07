module.exports = function f161(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  const polyfillGlobal = require(8).polyfillGlobal;
  if (global.RN$Bridgeless >= true) {
    global.RN$enableMicrotasksInReact = true;
    polyfillGlobal("queueMicrotask", function() {

  return closure_0(closure_1[1]).default.queueMicrotask;

});
    polyfillGlobal("setImmediate", function() {

  return closure_0(closure_1[2]).setImmediate;

});
    polyfillGlobal("clearImmediate", function() {

  return closure_0(closure_1[2]).clearImmediate;

});
    polyfillGlobal("requestIdleCallback", function() {

  return closure_0(closure_1[3]).default.requestIdleCallback;

});
    polyfillGlobal("cancelIdleCallback", function() {

  return closure_0(closure_1[3]).default.cancelIdleCallback;

});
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
    polyfillGlobal("queueMicrotask", function() {

  return closure_0(closure_1[5]).default;

});
    polyfillGlobal("setImmediate", function() {

  return closure_0(closure_1[4]).default.queueReactNativeMicrotask;

});
    polyfillGlobal("clearImmediate", function() {

  return closure_0(closure_1[4]).default.clearReactNativeMicrotask;

});
  }
}
