function enqueue(arg0, arg1) {
  let nextPromise;
  closure_0 = arg0;
  closure_1 = arg1;
  const promise = closure_2;
  if (promise) {
    function callInvokeWithMethodAndArg() { /* body not rendered: F11077 */ }
    nextPromise = promise.then(callInvokeWithMethodAndArg, callInvokeWithMethodAndArg);
  } else {
    const self = this;
    const self2 = this;
    nextPromise = new closure_1(function() { /* body not rendered: F11258 */ });
  }
  closure_2 = nextPromise;
  return nextPromise;
}
