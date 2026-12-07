function f2415() {
  const _default = closure_1_6.default;
  const reactNativeStartupTiming = _default.getReactNativeStartupTiming();
  const obj = { startTime: reactNativeStartupTiming.startTime, initializeRuntimeStart: reactNativeStartupTiming.initializeRuntimeStart, executeJavaScriptBundleEntryPointStart: reactNativeStartupTiming.executeJavaScriptBundleEntryPointStart, endTime: reactNativeStartupTiming.endTime };
  const _default1 = new closure_1_5.default(obj);
  return _default1;
}
