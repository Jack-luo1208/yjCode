function f98(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  const obj = { enumerable: true, get() { /* body not rendered: F1853 */ } };
  Object.defineProperty(arg5, "default", obj);
  closure_0 = { x: "for", y: "childLanes" };
  closure_1 = function pointsDiffer() { /* body not rendered: F1852 */ };
}
