function registerHeadlessTask(arg0, arg1) {
  const obj = closure_1_8;
  if (closure_1_8.has(arg0)) {
    const _console = console;
    const _HermesInternal = HermesInternal;
    console.warn("registerHeadlessTask or registerCancellableHeadlessTask called multiple times for same key '" + arg0 + "'");
  }
  const fn = function() { /* body not rendered: F7988 */ };
  const result = obj.set(arg0, arg1);
  const result1 = closure_1_9.set(arg0, fn);
}
