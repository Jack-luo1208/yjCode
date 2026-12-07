function f685(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  const obj = { enumerable: true, get() { /* body not rendered: F5288 */ } };
  Object.defineProperty(arg5, "PrivateValueStore", obj);
  closure_0 = function PrivateValueStore() { /* body not rendered: F5289 */ };
}
