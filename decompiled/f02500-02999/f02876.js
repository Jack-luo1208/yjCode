function logToConsole(arg0) {
  try {
  } catch (e) {
    const applyResult = HermesBuiltin.apply(1);
    const tmp5 = closure_1_2[arg0];
    const _Object = Object;
    const text = `Level "${arg0}`;
    const str2 = Object.keys(closure_1_2);
    closure_1_1(tmp5, `Level "${arg0}` + "\" not one of " + str2.toString());
    const _console = console;
    const items = [];
    const tmp10 = console[tmp5];
    HermesBuiltin.applyArguments(applyResult, 0);
    const _console2 = console;
    HermesBuiltin.applyWithNewTarget(items, console);
  }
}
