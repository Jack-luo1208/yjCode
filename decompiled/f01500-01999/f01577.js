function reactConsoleErrorHandler() {
  const applyResult = HermesBuiltin.apply(0);
  closure_129_0 = undefined;
  const items = [];
  HermesBuiltin.applyArguments(applyResult, 0);
  HermesBuiltin.applyWithNewTarget(items, console);
  if (console.reportErrorsAsExceptions < false) {
    const tmp13 = closure_1_10;
    if (!tmp13) {
      const obj = closure_1_0;
      const RN$inExceptionHandler = closure_1_0.RN$inExceptionHandler;
      let result;
      if (RN$inExceptionHandler != null) {
        result = RN$inExceptionHandler();
      }
      if (!result) {
        let error = applyResult[0];
        let stack;
        if (error != null) {
          stack = error.stack;
        }
        if (!stack) {
          closure_129_0 = closure_1_1(closure_1_2[2]).default;
          const mapped = applyResult.map(() => { /* body not rendered: F7714 */ });
          const self = this;
          const tmp10 = new closure_1_3(mapped.join(" "));
          tmp10.name = "console.error";
          error = tmp10;
        }
        if (!obj.RN$handleException) {
          const message = error.message;
          if (!message.startsWith("Warning: ")) {
            closure_1_9(error, false, false);
          }
        }
      }
    }
  }
}
