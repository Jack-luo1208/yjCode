function getConstants() {
  const tmp = closure_1_4;
  if (tmp) {
    if (typeof closure_1_5 !== "function") {
      const merged = Object.assign();
    }
    const tmp6 = closure_133_0;
    if (!tmp6) {
      closure_133_1 = closure_1_3.default(closure_1_4)();
      closure_133_0 = true;
    }
    return closure_133_1;
  } else {
    const _console = console;
    const _HermesInternal = HermesInternal;
    console.error("" + "[ReactNative Architecture][JS] '" + "getConstants" + "' is not available in the new React Native architecture.");
    return null;
  }
}
