function startHeadlessTask(arg0, arg1, arg2) {
  closure_0 = arg0;
  const _default = closure_0(closure_1[5]).default;
  closure_1 = _default;
  const value = closure_8.get(arg1);
  if (value) {
    const promise = value()(arg2);
    const nextPromise = promise.then(function() { /* body not rendered: F7989 */ });
    nextPromise.catch(() => { /* body not rendered: F7990 */ });
  } else {
    const _console = console;
    const _HermesInternal = HermesInternal;
    console.warn("No task registered for key " + arg1);
    if (_default) {
      _default.notifyTaskFinished(arg0);
    }
  }
}
