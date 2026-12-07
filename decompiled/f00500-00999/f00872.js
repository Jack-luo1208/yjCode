function f872(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let fn;
  closure_0 = arg1;
  closure_1 = arg6;
  closure_2 = function _react() { /* body not rendered: F6087 */ };
  const obj = { enumerable: true, get() { /* body not rendered: F6088 */ } };
  Object.defineProperty(arg5, "useSafeLayoutEffect", obj);
  if (typeof window !== "undefined") {
    fn = closure_2().useLayoutEffect;
  } else {
    fn = function() { /* body not rendered: F6089 */ };
  }
  closure_3 = fn;
}
