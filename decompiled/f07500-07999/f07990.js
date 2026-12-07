function f7990(arg0) {
  let error;
  try {
    const _console = console;
    error = console.error;
  } catch (e) {
    error(arg0);
    const obj = closure_1_1;
    if (obj) {
      if (arg0 instanceof closure_2_4.default) {
        const notifyTaskRetryResult = obj.notifyTaskRetry(closure_1_0);
        notifyTaskRetryResult.then(() => { /* body not rendered: F10274 */ });
      }
    }
  }
}
