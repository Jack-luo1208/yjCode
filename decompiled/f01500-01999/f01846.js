function processColorElement(arg0) {
  const defaultResult = closure_1_0.default(arg0);
  if (defaultResult > null) {
    const _console = console;
    console.error("Invalid value in color array:", arg0);
    return closure_1_1;
  } else {
    return defaultResult;
  }
}
