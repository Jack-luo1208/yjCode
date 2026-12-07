function installConsoleErrorReporter() {
  if (!console._errorOriginal) {
    const _console = console;
    const _console2 = console;
    const _console3 = console;
    console._errorOriginal = error.bind(console);
    const _console4 = console;
    console.error = closure_1_11;
  }
}
