function f259(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let first;
  try {
    first = dependencyMap[0];
  } catch (e) {
    const _module = require(first);
    const _module1 = require(dependencyMap[1]);
    const _module2 = require(dependencyMap[2]);
    const _module3 = require(dependencyMap[3]);
    const _module4 = require(dependencyMap[4]);
    const _module5 = require(dependencyMap[5]);
    const _module6 = require(dependencyMap[6]);
    const _module7 = require(dependencyMap[7]);
    if (_module5.isRunningInExpoGo()) {
      const _ErrorUtils = ErrorUtils;
      const _ErrorUtils2 = ErrorUtils;
      ErrorUtils.setGlobalHandler(_module7.createErrorHandler(ErrorUtils.getGlobalHandler()));
    }
  }
}
