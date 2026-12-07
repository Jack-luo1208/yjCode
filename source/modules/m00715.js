module.exports = function f717(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let useEffect;
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _react() { /* body not rendered: F5477 */ };
  closure_3 = function _getRequireWildcardCache() { /* body not rendered: F5478 */ };
  closure_5 = function useLatestCallback() { /* body not rendered: F5479 */ };
  const obj = { enumerable: true, get() { /* body not rendered: F5480 */ } };
  Object.defineProperty(exports, "default", obj);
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
