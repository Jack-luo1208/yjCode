module.exports = function f141(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let getCurrentTime;
  closure_0 = function peek() { /* body not rendered: F2390 */ };
  closure_1 = function pop() { /* body not rendered: F2391 */ };
  closure_18 = function advanceTimers() { /* body not rendered: F2392 */ };
  closure_19 = function handleTimeout() { /* body not rendered: F2393 */ };
  function shouldYieldToHost() { /* body not rendered: F2397 */ }
  closure_23 = shouldYieldToHost;
  function performWorkUntilDeadline() { /* body not rendered: F2399 */ }
  closure_24 = performWorkUntilDeadline;
  closure_27 = function requestHostTimeout() { /* body not rendered: F2400 */ };
  if (typeof performance === "object") {
    const _performance2 = performance;
    if (typeof performance.now === "function") {
      const _performance = performance;
      closure_3 = performance;
      const getCurrentTime2 = function getCurrentTime() { /* body not rendered: F2402 */ };
      closure_2 = getCurrentTime2;
      getCurrentTime = getCurrentTime2;
    }
    closure_6 = [];
    closure_7 = [];
    let num = 1;
    closure_8 = 1;
    closure_9 = null;
    let num2 = 3;
    closure_10 = 3;
    closure_11 = false;
    closure_12 = false;
    closure_13 = false;
    closure_14 = false;
    const _setTimeout = setTimeout;
    let _setTimeout1 = null;
    if (typeof setTimeout === "function") {
      _setTimeout1 = setTimeout;
    }
    closure_15 = _setTimeout1;
    const _clearTimeout = clearTimeout;
    let _clearTimeout1 = null;
    if (typeof clearTimeout === "function") {
      _clearTimeout1 = clearTimeout;
    }
    closure_16 = _clearTimeout1;
    const _setImmediate = setImmediate;
    let _setImmediate1 = null;
    if (typeof setImmediate !== "undefined") {
      _setImmediate1 = setImmediate;
    }
    closure_17 = _setImmediate1;
    closure_20 = false;
    closure_21 = -1;
    closure_22 = -1;
    if (typeof _setImmediate1 === "function") {
      closure_25 = function schedulePerformWorkUntilDeadline() { /* body not rendered: F2404 */ };
    } else {
      const MessageChannel2 = globalThis.MessageChannel;
      if (typeof globalThis.MessageChannel !== "undefined") {
        const self = this;
        const self2 = this;
        const messageChannel = new globalThis.MessageChannel();
        closure_26 = messageChannel.port2;
        messageChannel.port1.onmessage = performWorkUntilDeadline;
        closure_25 = function schedulePerformWorkUntilDeadline() { /* body not rendered: F2405 */ };
      } else {
        closure_25 = function schedulePerformWorkUntilDeadline() { /* body not rendered: F2406 */ };
      }
    }
    let num4 = 2;
    if (typeof globalThis.nativeRuntimeScheduler !== "undefined") {
      const nativeRuntimeScheduler12 = globalThis.nativeRuntimeScheduler;
      num4 = globalThis.nativeRuntimeScheduler.unstable_UserBlockingPriority;
    }
    const nativeRuntimeScheduler2 = globalThis.nativeRuntimeScheduler;
    if (typeof globalThis.nativeRuntimeScheduler !== "undefined") {
      const nativeRuntimeScheduler13 = globalThis.nativeRuntimeScheduler;
      num2 = globalThis.nativeRuntimeScheduler.unstable_NormalPriority;
    }
    const nativeRuntimeScheduler3 = globalThis.nativeRuntimeScheduler;
    let num5 = 4;
    if (typeof globalThis.nativeRuntimeScheduler !== "undefined") {
      const nativeRuntimeScheduler14 = globalThis.nativeRuntimeScheduler;
      num5 = globalThis.nativeRuntimeScheduler.unstable_LowPriority;
    }
    const nativeRuntimeScheduler4 = globalThis.nativeRuntimeScheduler;
    if (typeof globalThis.nativeRuntimeScheduler !== "undefined") {
      const nativeRuntimeScheduler15 = globalThis.nativeRuntimeScheduler;
      num = globalThis.nativeRuntimeScheduler.unstable_ImmediatePriority;
    }
    function unstable_scheduleCallback$1() { /* body not rendered: F2394 */ }
    const nativeRuntimeScheduler5 = globalThis.nativeRuntimeScheduler;
    if (typeof globalThis.nativeRuntimeScheduler !== "undefined") {
      const nativeRuntimeScheduler16 = globalThis.nativeRuntimeScheduler;
      unstable_scheduleCallback$1 = globalThis.nativeRuntimeScheduler.unstable_scheduleCallback;
    }
    function unstable_cancelCallback$1() { /* body not rendered: F2395 */ }
    const nativeRuntimeScheduler6 = globalThis.nativeRuntimeScheduler;
    if (typeof globalThis.nativeRuntimeScheduler !== "undefined") {
      const nativeRuntimeScheduler17 = globalThis.nativeRuntimeScheduler;
      unstable_cancelCallback$1 = globalThis.nativeRuntimeScheduler.unstable_cancelCallback;
    }
    function unstable_getCurrentPriorityLevel$1() { /* body not rendered: F2396 */ }
    const nativeRuntimeScheduler7 = globalThis.nativeRuntimeScheduler;
    if (typeof globalThis.nativeRuntimeScheduler !== "undefined") {
      const nativeRuntimeScheduler18 = globalThis.nativeRuntimeScheduler;
      unstable_getCurrentPriorityLevel$1 = globalThis.nativeRuntimeScheduler.unstable_getCurrentPriorityLevel;
    }
    const nativeRuntimeScheduler8 = globalThis.nativeRuntimeScheduler;
    if (typeof globalThis.nativeRuntimeScheduler !== "undefined") {
      const nativeRuntimeScheduler19 = globalThis.nativeRuntimeScheduler;
      shouldYieldToHost = globalThis.nativeRuntimeScheduler.unstable_shouldYield;
    }
    function requestPaint() { /* body not rendered: F2398 */ }
    const nativeRuntimeScheduler9 = globalThis.nativeRuntimeScheduler;
    if (typeof globalThis.nativeRuntimeScheduler !== "undefined") {
      const nativeRuntimeScheduler20 = globalThis.nativeRuntimeScheduler;
      requestPaint = globalThis.nativeRuntimeScheduler.unstable_requestPaint;
    }
    const nativeRuntimeScheduler10 = globalThis.nativeRuntimeScheduler;
    if (typeof globalThis.nativeRuntimeScheduler !== "undefined") {
      const nativeRuntimeScheduler21 = globalThis.nativeRuntimeScheduler;
      getCurrentTime = globalThis.nativeRuntimeScheduler.unstable_now;
    }
    const nativeRuntimeScheduler11 = globalThis.nativeRuntimeScheduler;
    let num6 = 5;
    if (typeof globalThis.nativeRuntimeScheduler !== "undefined") {
      const nativeRuntimeScheduler22 = globalThis.nativeRuntimeScheduler;
      num6 = globalThis.nativeRuntimeScheduler.unstable_IdlePriority;
    }
    function throwNotImplemented() { /* body not rendered: F2401 */ }
    exports.unstable_IdlePriority = num6;
    exports.unstable_ImmediatePriority = num;
    exports.unstable_LowPriority = num5;
    exports.unstable_NormalPriority = num2;
    exports.unstable_Profiling = null;
    exports.unstable_UserBlockingPriority = num4;
    exports.unstable_cancelCallback = unstable_cancelCallback$1;
    exports.unstable_forceFrameRate = throwNotImplemented;
    exports.unstable_getCurrentPriorityLevel = unstable_getCurrentPriorityLevel$1;
    exports.unstable_next = throwNotImplemented;
    exports.unstable_now = getCurrentTime;
    exports.unstable_requestPaint = requestPaint;
    exports.unstable_runWithPriority = throwNotImplemented;
    exports.unstable_scheduleCallback = unstable_scheduleCallback$1;
    exports.unstable_shouldYield = shouldYieldToHost;
    exports.unstable_wrapCallback = throwNotImplemented;
  }
  closure_4 = Date;
  closure_5 = Date.now();
  getCurrentTime = function getCurrentTime() { /* body not rendered: F2403 */ };
  closure_2 = getCurrentTime;
}
