function f102(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let obj3;
  let tmp5;
  const obj = { enumerable: true, get() { /* body not rendered: F1863 */ } };
  Object.defineProperty(exports, "default", obj);
  closure_0 = require(dependencyMap[0]);
  const _module = require(dependencyMap[1]);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp5 = obj1;
  } else {
    tmp5 = _module;
  }
  closure_1 = tmp5;
  const _module1 = require(dependencyMap[2]);
  closure_2 = require(dependencyMap[3]);
  const _module2 = require(dependencyMap[4]);
  if (!_module2) {
    const obj9 = { default: null };
    obj9.default = _module2;
    obj3 = obj9;
  } else {
    obj3 = _module2;
  }
  closure_3 = obj3;
  const RN$LegacyInterop_UIManager_getConstants = global.RN$LegacyInterop_UIManager_getConstants;
  closure_4 = RN$LegacyInterop_UIManager_getConstants;
  closure_129_0 = false;
  closure_129_1 = {};
  closure_5 = function() { /* body not rendered: F7760 */ };
  ({ RN$LegacyInterop_UIManager_getConstantsForViewManager: closure_6, RN$LegacyInterop_UIManager_getDefaultEventTypes: closure_7 } = global);
  closure_130_0 = false;
  closure_130_1 = null;
  closure_8 = function() { /* body not rendered: F7761 */ };
  const obj13 = {};
  const obj10 = { measure() { /* body not rendered: F1864 */ }, measureInWindow() { /* body not rendered: F1865 */ }, measureLayout() { /* body not rendered: F1866 */ }, measureLayoutRelativeToParent() { /* body not rendered: F1867 */ }, dispatchViewManagerCommand() { /* body not rendered: F1868 */ } };
  const obj11 = { createView() { /* body not rendered: F1869 */ }, updateView() { /* body not rendered: F1870 */ }, setChildren() { /* body not rendered: F1871 */ }, manageChildren() { /* body not rendered: F1872 */ }, setJSResponder() { /* body not rendered: F1873 */ }, clearJSResponder() { /* body not rendered: F1874 */ } };
  const obj12 = { getConstantsForViewManager() { /* body not rendered: F1875 */ }, getDefaultEventTypes() { /* body not rendered: F1876 */ }, setLayoutAnimationEnabledExperimental() { /* body not rendered: F1877 */ }, sendAccessibilityEvent() { /* body not rendered: F1878 */ } };
  HermesBuiltin.arraySpread(obj13, obj10);
  HermesBuiltin.arraySpread(obj13, {});
  HermesBuiltin.arraySpread(obj13, obj12);
  HermesBuiltin.arraySpread(obj13, obj11);
  obj13.getViewManagerConfig = function getViewManagerConfig() { /* body not rendered: F1879 */ };
  obj13.hasViewManagerConfig = function hasViewManagerConfig() { /* body not rendered: F1880 */ };
  obj13.getConstants = function getConstants() { /* body not rendered: F1881 */ };
  obj13.findSubviewIn = function findSubviewIn() { /* body not rendered: F1882 */ };
  obj13.viewIsDescendantOf = function viewIsDescendantOf() { /* body not rendered: F1883 */ };
  obj13.configureNextLayoutAnimation = function configureNextLayoutAnimation() { /* body not rendered: F1884 */ };
  closure_9 = obj13;
  if (RN$LegacyInterop_UIManager_getConstants) {
    const _Object = Object;
    if (!closure_129_0) {
      closure_129_1 = obj3.default(RN$LegacyInterop_UIManager_getConstants)();
      closure_129_0 = true;
    }
    const keys1 = keys(closure_129_1);
    const item = keys1.forEach(function() { /* body not rendered: F1885 */ });
    if (obj13.getConstants().ViewManagerNames) {
      const ViewManagerNames = obj13.getConstants().ViewManagerNames;
      const item1 = ViewManagerNames.forEach(function() { /* body not rendered: F1886 */ });
    }
  }
  closure_10 = obj13;
}
