function f25(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  closure_0 = global;
  function genModule() { /* body not rendered: F1428 */ }
  closure_3 = genModule;
  const obj = { enumerable: true, get() { /* body not rendered: F1429 */ } };
  Object.defineProperty(exports, "default", obj);
  closure_1 = require(dependencyMap[0]).default;
  const _module = require(dependencyMap[1]);
  closure_2 = _module;
  global.__fbGenNativeModule = genModule;
  let obj1 = {};
  closure_4 = obj1;
  if (global.nativeModuleProxy) {
    const nativeModuleProxy = global.nativeModuleProxy;
    closure_4 = nativeModuleProxy;
    obj1 = nativeModuleProxy;
  } else {
    const __fbBatchedBridgeConfig = global.__fbBatchedBridgeConfig;
    _module(__fbBatchedBridgeConfig, "__fbBatchedBridgeConfig is not set, cannot invoke native modules");
    closure_5 = require(dependencyMap[2]).default;
    const arr = __fbBatchedBridgeConfig.remoteModuleConfig || [];
    const item = arr.forEach(() => { /* body not rendered: F1430 */ });
  }
  closure_6 = obj1;
}
