function f80(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  const obj = { enumerable: true, get() { /* body not rendered: F1789 */ } };
  Object.defineProperty(arg5, "default", obj);
  closure_0 = { width: "for", height: "childLanes" };
  closure_1 = function sizesDiffer() { /* body not rendered: F1788 */ };
}
