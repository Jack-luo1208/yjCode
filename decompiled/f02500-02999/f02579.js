function emitTimeDriftWarning(arg0) {
  const tmp = closure_1_15;
  if (!tmp) {
    closure_1_15 = true;
    const _console = console;
    console.warn(arg0);
  }
}
