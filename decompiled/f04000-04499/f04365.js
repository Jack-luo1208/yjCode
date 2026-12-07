function logError() {
  let applyResult;
  try {
    applyResult = HermesBuiltin.apply(0);
  } catch (e) {
    const _Error = Error;
    if (applyResult[0] instanceof Error) {
      const error2 = applyResult[0];
      const _console = console;
      console.error("Error: \"" + error2.message + "\".  Stack:\n" + error2.stack);
    }
  }
  error.apply(console, applyResult);
}
