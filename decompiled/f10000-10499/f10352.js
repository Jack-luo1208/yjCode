function f10352() {
  const applyResult = HermesBuiltin.apply(0);
  const tmp3 = closure_2_0;
  if (tmp3) {
    const _console = console;
    console.warn("Ignoring recursive animation callback when running mock animations");
  } else {
    closure_2_0 = true;
    const items = [];
    HermesBuiltin.applyArguments(applyResult, 0);
    HermesBuiltin.applyWithNewTarget(items, undefined);
    closure_2_0 = false;
  }
}
