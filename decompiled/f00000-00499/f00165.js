function f165(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let tmp4;
  closure_0 = global;
  closure_16 = function _callReactNativeMicrotasksPass() { /* body not rendered: F2563 */ };
  closure_17 = function _clearIndex() { /* body not rendered: F2564 */ };
  const obj = { enumerable: true, get() { /* body not rendered: F2565 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(dependencyMap[0]);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_1 = tmp4;
  closure_2 = require(dependencyMap[1]).default;
  const _default = require(dependencyMap[2]).default;
  const trace = require(dependencyMap[3]).trace;
  closure_3 = require(dependencyMap[4]);
  closure_4 = 16.666666666666668;
  closure_5 = 1;
  closure_6 = [];
  closure_7 = [];
  closure_8 = [];
  closure_9 = [];
  closure_10 = [];
  closure_11 = [];
  closure_12 = {};
  closure_13 = 1;
  closure_14 = [];
  closure_15 = false;
  const obj5 = { setTimeout() { /* body not rendered: F2566 */ }, setInterval() { /* body not rendered: F2567 */ }, queueReactNativeMicrotask() { /* body not rendered: F2568 */ }, requestAnimationFrame() { /* body not rendered: F2569 */ }, requestIdleCallback() { /* body not rendered: F2570 */ }, cancelIdleCallback() { /* body not rendered: F2571 */ }, clearTimeout() { /* body not rendered: F2572 */ }, clearInterval() { /* body not rendered: F2573 */ }, clearReactNativeMicrotask() { /* body not rendered: F2574 */ }, cancelAnimationFrame() { /* body not rendered: F2575 */ }, callTimers() { /* body not rendered: F2576 */ }, callIdleCallbacks() { /* body not rendered: F2577 */ }, callReactNativeMicrotasks() { /* body not rendered: F2578 */ }, emitTimeDriftWarning() { /* body not rendered: F2579 */ } };
  closure_18 = obj5;
  let tmp5 = obj5;
  if (!tmp4.default) {
    const _console = console;
    console.warn("Timing native module is not available, can't set timers.");
    const obj6 = { callReactNativeMicrotasks: null, queueReactNativeMicrotask: null };
    ({ callReactNativeMicrotasks: obj4.callReactNativeMicrotasks, queueReactNativeMicrotask: obj4.queueReactNativeMicrotask } = obj5);
    tmp5 = obj6;
  }
  const result = _default.setReactNativeMicrotasksCallback(obj5.callReactNativeMicrotasks);
  closure_19 = tmp5;
}
