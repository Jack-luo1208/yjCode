function set(arg0) {
  const tmp = closure_2_1;
  const tmp2 = closure_1_0;
  if (arg0 < closure_2_1.experiment[closure_1_0]) {
    if (tmp.experiment[tmp2] < closure_1_1) {
      const _console = console;
      const _HermesInternal = HermesInternal;
      console.error("[RNScreens] " + tmp2 + " feature flag modified for a second time; this might lead to unexpected effects");
    }
  }
  tmp.experiment[tmp2] = arg0;
}
