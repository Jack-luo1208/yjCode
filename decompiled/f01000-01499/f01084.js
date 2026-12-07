function f1084(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _jsxruntime() { /* body not rendered: F7150 */ };
  closure_3 = function _reactnative() { /* body not rendered: F7151 */ };
  function createJSTabsProps() { /* body not rendered: F7152 */ }
  closure_7 = createJSTabsProps;
  const obj = {};
  Object.defineProperty(obj, "createJSTabsProps", { get: function createJSTabsProps() { /* body not rendered: F7153 */ }, set: undefined });
  Object.defineProperty(obj, "default", { get: function default_() { /* body not rendered: F7154 */ }, set: undefined });
  for (const key10020 in obj) {
    let tmp7 = key10020;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10020).get;
    let definePropertyResult1 = defineProperty(exports, key10020, obj1);
    continue;
  }
  closure_4 = require(dependencyMap[2]);
  const _module = require(dependencyMap[3]);
  const _module1 = require(dependencyMap[4]);
  closure_5 = _module1;
  const _module2 = require(dependencyMap[5]);
  const _module3 = require(dependencyMap[6]);
  closure_6 = require(dependencyMap[7]);
  const _module4 = require(dependencyMap[8]);
  closure_129_0 = _module4;
  closure_129_1 = exports;
  const keys = Object.keys(_module4);
  const item = keys.forEach(function() { /* body not rendered: F9759 */ });
  const obj5 = { activityDefaultThreshold: 1, processDescriptors: _module3.appendMissingPlaceholderTabDescriptors, processState: _module3.appendMissingPlaceholderTabRoutes, createProps: createJSTabsProps, processScreens() { /* body not rendered: F7155 */ } };
  closure_8 = _module2.integrateWithRouter(_module.createStandardBottomTabNavigator, _module1.TabRouter, obj5);
}
