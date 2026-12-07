module.exports = function f564(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let _module;
  try {
    _module = require(563);
  } catch (e) {
    const _globalThis2 = globalThis;
    let str = globalThis.__METRO_GLOBAL_PREFIX__;
    const _globalThis = globalThis;
    if (str > null) {
      str = "";
    }
    const _HermesInternal = HermesInternal;
    const combined = "" + str + "__loadBundleAsync";
    _globalThis[combined] = _module.buildAsyncRequire();
  }
}
