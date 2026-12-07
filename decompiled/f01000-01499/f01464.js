function warnOnce(arg0, arg1) {
  if (!closure_1_0[arg0]) {
    const _console = console;
    console.warn(arg1);
    tmp[arg0] = true;
  }
}
