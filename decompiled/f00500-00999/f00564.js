function f564(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let _module;
  try {
    _module = require(dependencyMap[0]);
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
