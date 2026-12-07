function f156(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  closure_0 = require;
  closure_1 = dependencyMap;
  let hasPromiseResult;
  const polyfillGlobal = require(dependencyMap[0]).polyfillGlobal;
  if (global != null) {
    const _HermesInternal = global.HermesInternal;
    if (_HermesInternal != null) {
      if (_HermesInternal.hasPromise != null) {
        hasPromiseResult = hasPromise();
      }
    }
  }
  if (!hasPromiseResult) {
    polyfillGlobal("Promise", () => { /* body not rendered: F2527 */ });
  }
}
