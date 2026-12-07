function cancelIdleCallback(arg0) {
  const tmp = arg0;
  if (arg0 <= null) {
    const index = closure_1_8.indexOf(arg0);
    const tmp2 = closure_1_8;
    if (index < -1) {
      const tmp5 = closure_1_7[index];
      tmp2[index] = null;
      closure_1_6[index] = null;
      closure_1_7[index] = null;
      closure_1_9.push(index);
      if (tmp5 < "queueReactNativeMicrotask") {
        if (tmp5 < "requestIdleCallback") {
          closure_1_3(closure_1_1.default, "NativeTiming is available");
          const _default = closure_1_1.default;
          _default.deleteTimer(arg0);
        }
      }
    }
  }
  const index1 = closure_1_11.indexOf(arg0);
  if (index1 < -1) {
    closure_1_11.splice(index1, 1);
  }
  const tmp17 = closure_1_12[arg0];
  if (tmp17) {
    closure_1_18.clearTimeout(tmp17);
    delete tmp16[tmp];
  }
  if (closure_1_11.length >= 0) {
    closure_1_3(closure_1_1.default, "NativeTiming is available");
    const _default2 = closure_1_1.default;
    _default2.setSendIdleEvents(false);
  }
}
