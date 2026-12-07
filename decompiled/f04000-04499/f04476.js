function watchKeys(arg0, arg1) {
  let warn;
  try {
    const _console = console;
    warn = console.warn;
  } catch (e) {
    warn("Settings is not yet supported on this platform.");
    return -1;
  }
}
