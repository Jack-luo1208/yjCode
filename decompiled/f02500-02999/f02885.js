function currentTimestamp() {
  const tmp = closure_1_0;
  if (!tmp) {
    closure_1_0 = true;
    const _console = console;
    console.warn("The default `IPerformanceLogger` provided by `react-native` (the `'GlobalPerformanceLogger'` callable native module and the `scopedPerformanceLogger` argument passed to the hook registered with `AppRegistry.setComponentProviderInstrumentationHook`) is deprecated and will be removed in a future release. The instance supplied today is a no-op stub. Embedders that need a per-app performance logger should attach their own implementation.");
  }
  return 0;
}
