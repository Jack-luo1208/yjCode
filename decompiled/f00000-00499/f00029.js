function f29(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  const obj = { enumerable: true, get() { /* body not rendered: F1461 */ } };
  Object.defineProperty(arg5, "default", obj);
  closure_0 = function deepFreezeAndThrowOnMutationInDev() { /* body not rendered: F1460 */ };
}
