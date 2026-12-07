function consoleAssertPolyfill(arg0, arg1) {
  const tmp = arg0;
  if (!tmp) {
    closure_1_0.nativeLoggingHook(`Assertion failed: ${arg1}`, closure_1_3.error);
  }
}
