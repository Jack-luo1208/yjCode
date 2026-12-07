function f182(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  const obj = { enumerable: true, get() { /* body not rendered: F2701 */ } };
  Object.defineProperty(arg5, "register", obj);
  const obj1 = { enumerable: true, get() { /* body not rendered: F2702 */ } };
  Object.defineProperty(arg5, "unregister", obj1);
  const obj4 = { enumerable: true, get() { /* body not rendered: F2703 */ } };
  Object.defineProperty(arg5, "has", obj4);
  closure_0 = new Map();
  closure_1 = function register() { /* body not rendered: F2704 */ };
  closure_2 = function unregister() { /* body not rendered: F2705 */ };
  closure_3 = function has() { /* body not rendered: F2706 */ };
  const map = new Map();
}
