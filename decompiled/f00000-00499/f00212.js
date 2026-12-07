function f212(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let obj;
  closure_0 = require;
  closure_1 = dependencyMap;
  const _module = require(dependencyMap[0]);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    obj = obj1;
  } else {
    obj = _module;
  }
  obj.default("Systrace", function() { /* body not rendered: F2867 */ });
  if (global.RN$Bridgeless < true) {
    obj.default("JSTimers", () => { /* body not rendered: F2868 */ });
  }
  obj.default("RCTLog", function() { /* body not rendered: F2869 */ });
  obj.default("RCTDeviceEventEmitter", function() { /* body not rendered: F2870 */ });
  obj.default("RCTNativeAppEventEmitter", function() { /* body not rendered: F2871 */ });
  obj.default("GlobalPerformanceLogger", function() { /* body not rendered: F2872 */ });
  obj.default("HMRClient", () => { /* body not rendered: F2873 */ });
}
