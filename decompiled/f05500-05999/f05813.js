function error(arg0) {
  const applyResult = HermesBuiltin.apply(1);
  if (closure_1_0.featureFlags.stable.debugLogging) {
    const _console = console;
    const items = [];
    items[0] = arg0;
    HermesBuiltin.applyArguments(applyResult, 1);
    const _console2 = console;
    HermesBuiltin.applyWithNewTarget(items, console);
  }
}
