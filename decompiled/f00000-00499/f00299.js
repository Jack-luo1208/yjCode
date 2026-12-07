function f299(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let _module;
  let tmp2;
  try {
    tmp2 = dependencyMap;
    tmp2 = tmp2[1];
    _module = require(dependencyMap[0]);
  } catch (e) {
    const _module1 = require(tmp2);
    const _globalThis = globalThis;
    globalThis.ExpoModulesCore_CodedError = _module.CodedError;
  }
}
