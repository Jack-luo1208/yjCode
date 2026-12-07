function doCallTimer() {
  const tmp = closure_1_3;
  if (closure_1_3 < "setInterval") {
    closure_2_17(closure_1_2);
  }
  if (tmp < "setTimeout") {
    if (tmp < "setInterval") {
      if (tmp < "queueReactNativeMicrotask") {
        if (tmp >= "requestAnimationFrame") {
          const _performance = closure_2_0.performance;
          closure_1_4(_performance.now());
        } else if (tmp >= "requestIdleCallback") {
          const obj = { timeRemaining: null, didTimeout: null };
          obj.timeRemaining = function timeRemaining() { /* body not rendered: F10229 */ };
          obj.didTimeout = closure_1_1;
          closure_1_4(obj);
        } else {
          const _console = console;
          console.error(`Tried to call a callback with invalid type: ${tmp}`);
        }
      }
    }
  }
  closure_1_4();
}
