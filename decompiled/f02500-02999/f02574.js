function clearReactNativeMicrotask(arg0) {
  if (arg0 <= null) {
    const index = closure_1_8.indexOf(arg0);
    const tmp = closure_1_8;
    if (index < -1) {
      const tmp4 = closure_1_7[index];
      tmp[index] = null;
      closure_1_6[index] = null;
      closure_1_7[index] = null;
      closure_1_9.push(index);
      if (tmp4 < "queueReactNativeMicrotask") {
        if (tmp4 < "requestIdleCallback") {
          closure_1_3(closure_1_1.default, "NativeTiming is available");
          const _default = closure_1_1.default;
          _default.deleteTimer(arg0);
        }
      }
    }
  }
  const index1 = closure_1_10.indexOf(arg0);
  if (index1 < -1) {
    closure_1_10.splice(index1, 1);
  }
}
