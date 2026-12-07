function getDefaultEventTypes() {
  const tmp = closure_1_7;
  if (tmp) {
    if (typeof closure_1_8 !== "function") {
      const merged = Object.assign();
    }
    const tmp5 = closure_136_0;
    if (!tmp5) {
      closure_136_1 = closure_1_3.default(closure_1_7)();
      closure_136_0 = true;
    }
    return closure_136_1;
  } else {
    const _console = console;
    const _HermesInternal = HermesInternal;
    console.error("" + "[ReactNative Architecture][JS] '" + "getDefaultEventTypes" + "' is not available in the new React Native architecture.");
    return [];
  }
}
