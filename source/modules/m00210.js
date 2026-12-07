module.exports = function f212(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let obj;
  closure_0 = require;
  closure_1 = dependencyMap;
  const _module = require(55);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    obj = obj1;
  } else {
    obj = _module;
  }
  obj.default("Systrace", function() {

  return closure_0(closure_1[1]);

});
  if (global.RN$Bridgeless < true) {
    obj.default("JSTimers", () => {

  return closure_0(closure_1[2]).default;

});
  }
  obj.default("RCTLog", function() {

  return closure_0(closure_1[3]).default;

});
  obj.default("RCTDeviceEventEmitter", function() {

  return closure_0(closure_1[4]).default;

});
  obj.default("RCTNativeAppEventEmitter", function() {

  return closure_0(closure_1[5]).default;

});
  obj.default("GlobalPerformanceLogger", function() {

  return closure_0(closure_1[6]).default;

});
  obj.default("HMRClient", () => {

  return closure_0(closure_1[7]).default;

});
}
