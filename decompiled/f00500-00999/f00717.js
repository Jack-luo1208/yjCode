function f717(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let useEffect;
  closure_0 = arg1;
  closure_1 = arg6;
  closure_2 = function _react() { /* body not rendered: F5477 */ };
  closure_3 = function _getRequireWildcardCache() { /* body not rendered: F5478 */ };
  closure_5 = function useLatestCallback() { /* body not rendered: F5479 */ };
  const obj = { enumerable: true, get() { /* body not rendered: F5480 */ } };
  Object.defineProperty(arg5, "default", obj);
  if (typeof document !== "undefined") {
    useEffect = closure_2().useInsertionEffect;
  } else {
    const _navigator = navigator;
    if (typeof navigator !== "undefined") {
      const _navigator2 = navigator;
    }
    useEffect = closure_2().useEffect;
  }
  closure_4 = useEffect;
}
