function f301(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let tmp3;
  function requireOptionalNativeModule() { /* body not rendered: F3293 */ }
  closure_4 = requireOptionalNativeModule;
  exports.requireNativeModule = function requireNativeModule() { /* body not rendered: F3292 */ };
  exports.requireOptionalNativeModule = requireOptionalNativeModule;
  closure_0 = require(dependencyMap[0]);
  const _module = require(dependencyMap[1]);
  if (!_module) {
    const obj = { default: null };
    obj.default = _module;
    tmp3 = obj;
  } else {
    tmp3 = _module;
  }
  closure_1 = tmp3;
  closure_2 = require(dependencyMap[2]);
  closure_3 = require(dependencyMap[3]);
}
