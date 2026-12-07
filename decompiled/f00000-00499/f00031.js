function f31(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  const obj = { enumerable: true, get() { /* body not rendered: F1465 */ } };
  Object.defineProperty(arg5, "default", obj);
  closure_0 = {};
  closure_1 = function warnOnce() { /* body not rendered: F1464 */ };
}
