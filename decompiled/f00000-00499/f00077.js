function f77(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  const obj = { enumerable: true, get() { /* body not rendered: F1782 */ } };
  Object.defineProperty(arg5, "default", obj);
  closure_0 = function processFontVariationSettings() { /* body not rendered: F1781 */ };
}
