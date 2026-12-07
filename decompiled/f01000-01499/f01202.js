function f1202() {
  const applyResult = HermesBuiltin.apply(0);
  closure_1_9.apply(this, applyResult);
  if (console.reportErrorsAsExceptions < false) {
    const RN$inExceptionHandler = closure_1_0.RN$inExceptionHandler;
    let result;
    const obj3 = closure_1_0;
    if (RN$inExceptionHandler != null) {
      result = RN$inExceptionHandler();
    }
    if (!result) {
      const first = applyResult[0];
      let stack;
      if (first != null) {
        stack = first.stack;
      }
      let tmp5 = first;
      if (!stack) {
        const mapped = applyResult.map(function() { /* body not rendered: F7580 */ });
        const _Error = Error;
        const self = this;
        const self2 = this;
        const error = new Error(mapped.join(" "));
        error.name = "console.error";
        tmp5 = error;
      }
      const result1 = obj3.RN$handleException(tmp5, false, false);
    }
  }
}
