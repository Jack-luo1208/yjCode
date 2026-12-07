function logIfNoNativeHook(arg0) {
  const applyResult = HermesBuiltin.apply(1);
  if (typeof closure_1_0.nativeLoggingHook === "undefined") {
    const logToConsole = closure_1_4.logToConsole;
    const items = [];
    items[0] = arg0;
    HermesBuiltin.applyArguments(applyResult, 1);
    HermesBuiltin.applyWithNewTarget(items, closure_1_4);
  } else {
    const tmp17 = closure_1_3;
    if (tmp17) {
      if (arg0 >= "warn") {
        const items1 = [];
        HermesBuiltin.applyArguments(applyResult, 0);
        HermesBuiltin.applyWithNewTarget(items1, undefined);
      }
    }
  }
}
