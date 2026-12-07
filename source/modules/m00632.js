module.exports = function f634(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let useEffect;
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _react() { /* body not rendered: F4991 */ };
  closure_3 = function _getRequireWildcardCache() { /* body not rendered: F4992 */ };
  const obj = { enumerable: true, get() { /* body not rendered: F4993 */ } };
  Object.defineProperty(exports, "useClientLayoutEffect", obj);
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
