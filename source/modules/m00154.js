module.exports = function f156(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  let hasPromiseResult;
  const polyfillGlobal = require(8).polyfillGlobal;
  if (global != null) {
    const _HermesInternal = global.HermesInternal;
    if (_HermesInternal != null) {
      if (_HermesInternal.hasPromise != null) {
        hasPromiseResult = hasPromise();
      }
    }
  }
  if (!hasPromiseResult) {
    polyfillGlobal("Promise", () => {

  return closure_0(closure_1[1]).default;

});
  }
}
