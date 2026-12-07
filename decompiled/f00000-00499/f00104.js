function f104(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let tmp4;
  let tmp6;
  closure_0 = global;
  closure_10 = function getConstants() { /* body not rendered: F1888 */ };
  closure_11 = function getViewManagerConfig() { /* body not rendered: F1889 */ };
  closure_13 = function lazifyViewManagerConfig() { /* body not rendered: F1890 */ };
  const obj = { enumerable: true, get() { /* body not rendered: F1891 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(dependencyMap[0]);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_1 = tmp4;
  const _module1 = require(dependencyMap[1]);
  if (!_module1) {
    const obj5 = { default: null };
    obj5.default = _module1;
    tmp6 = obj5;
  } else {
    tmp6 = _module1;
  }
  closure_2 = tmp6;
  closure_3 = require(dependencyMap[2]).default;
  closure_4 = require(dependencyMap[3]).default;
  require(dependencyMap[4]).default;
  closure_5 = require(dependencyMap[5]).default;
  closure_6 = {};
  closure_7 = new Set();
  closure_8 = {};
  closure_9 = false;
  const obj6 = {};
  const set = new Set();
  HermesBuiltin.arraySpread(obj6, tmp4.default);
  obj6.createView = function createView() { /* body not rendered: F1892 */ };
  obj6.getConstants = function getConstants() { /* body not rendered: F1893 */ };
  obj6.getViewManagerConfig = function getViewManagerConfig() { /* body not rendered: F1894 */ };
  obj6.hasViewManagerConfig = function hasViewManagerConfig() { /* body not rendered: F1895 */ };
  closure_12 = obj6;
  tmp4.default.getViewManagerConfig = obj6.getViewManagerConfig;
  const tmp9 = closure_9;
  if (!tmp9) {
    const _default2 = tmp4.default;
    closure_8 = _default2.getConstants();
    closure_9 = true;
  }
  if (closure_8.ViewManagerNames) {
    const _default3 = tmp4.default;
    const ViewManagerNames = _default3.getConstants().ViewManagerNames;
    const item = ViewManagerNames.forEach(() => { /* body not rendered: F1896 */ });
  }
  if (!global.nativeCallSyncHook) {
    const _Object = Object;
    if (!closure_9) {
      const _default4 = tmp4.default;
      closure_8 = _default4.getConstants();
      closure_9 = true;
    }
    const keys1 = keys(closure_8);
    const item1 = keys1.forEach(() => { /* body not rendered: F1897 */ });
  }
  closure_14 = obj6;
}
