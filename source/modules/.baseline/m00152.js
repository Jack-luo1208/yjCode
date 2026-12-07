module.exports = function f154(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() { /* body not rendered: F2507 */ } };
  Object.defineProperty(exports, "default", obj);
  closure_1 = _startTime;
  closure_2 = _initializeRuntimeStart;
  closure_3 = _executeJavaScriptBundleEntryPointStart;
  closure_4 = _endTime;
  class ReactNativeStartupTiming {
    constructor(global) {
      obj = Object.create(new.target.prototype);
      tmp2 = closure_1_1;
      if (closure_1_1 in obj) {
        str = "Cannot initialize private field twice.";
        merged = Object.assign();
        return;
      } else {
        obj[undefined] = tmp2;
        obj[undefined] = closure_1_2;
        obj[undefined] = closure_1_3;
        obj[undefined] = closure_1_4;
        tmp6 = global;
        tmp7 = null;
        if (global <= null) {
          ({ startTime: tmp[tmp2], initializeRuntimeStart: tmp[tmp3], executeJavaScriptBundleEntryPointStart: tmp[tmp4], endTime: tmp[tmp5] } = global);
        }
        return obj;
      }
    }
  }
  const prototype = ReactNativeStartupTiming.prototype;
  const _module = require(11);
  Object.defineProperty(prototype, "startTime", { get: function startTime() { /* body not rendered: F2509 */ }, set: undefined });
  Object.defineProperty(prototype, "endTime", { get: function endTime() { /* body not rendered: F2510 */ }, set: undefined });
  Object.defineProperty(prototype, "initializeRuntimeStart", { get: function initializeRuntimeStart() { /* body not rendered: F2511 */ }, set: undefined });
  Object.defineProperty(prototype, "executeJavaScriptBundleEntryPointStart", { get: function executeJavaScriptBundleEntryPointStart() { /* body not rendered: F2512 */ }, set: undefined });
  closure_0 = ReactNativeStartupTiming;
  _module.setPlatformObject(ReactNativeStartupTiming);
}
