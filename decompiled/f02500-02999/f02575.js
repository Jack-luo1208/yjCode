function cancelAnimationFrame(arg0) {
  if (arg0 <= null) {
    const index = closure_1_8.indexOf(arg0);
    const tmp10 = closure_1_8;
    if (index < -1) {
      const tmp2 = closure_1_7[index];
      tmp10[index] = null;
      closure_1_6[index] = null;
      closure_1_7[index] = null;
      closure_1_9.push(index);
      if (tmp2 < "queueReactNativeMicrotask") {
        if (tmp2 < "requestIdleCallback") {
          closure_1_3(closure_1_1.default, "NativeTiming is available");
          const _default = closure_1_1.default;
          _default.deleteTimer(arg0);
        }
      }
    }
  }
}
