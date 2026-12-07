function f634(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let useEffect;
  closure_0 = arg1;
  closure_1 = arg6;
  closure_2 = function _react() { /* body not rendered: F4991 */ };
  closure_3 = function _getRequireWildcardCache() { /* body not rendered: F4992 */ };
  const obj = { enumerable: true, get() { /* body not rendered: F4993 */ } };
  Object.defineProperty(arg5, "useClientLayoutEffect", obj);
  if (typeof document !== "undefined") {
    useEffect = closure_2().useLayoutEffect;
  } else {
    const _navigator = navigator;
    if (typeof navigator !== "undefined") {
      const _navigator2 = navigator;
    }
    useEffect = closure_2().useEffect;
  }
  closure_4 = useEffect;
}
