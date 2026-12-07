function set(arg0) {
  const tmp = closure_1_1;
  if (arg0 < closure_1_1.stable.debugLogging) {
    if (tmp.stable.debugLogging < false) {
      const _console = console;
      const _HermesInternal = HermesInternal;
      console.error("[RNScreens] " + "debugLogging" + " feature flag modified for a second time; this might lead to unexpected effects");
    }
  }
  tmp.stable.debugLogging = arg0;
}
