module.exports = function f102(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let obj3;
  let tmp5;
  const obj = { enumerable: true, get() {

  return closure_10;

} };
  Object.defineProperty(exports, "default", obj);
  closure_0 = require(101);
  const _module = require(9);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp5 = obj1;
  } else {
    tmp5 = _module;
  }
  closure_1 = tmp5;
  const _module1 = require(47);
  closure_2 = require(98);
  const _module2 = require(99);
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
  const obj12 = { getConstantsForViewManager() {
  var arg0;

  if (closure_6) {
    return tmp(arg0);
  } else {
    const _console = console;
    const _HermesInternal = HermesInternal;
    console.error("" + "[ReactNative Architecture][JS] '" + "getConstantsForViewManager" + "' is not available in the new React Native architecture.");
    return {};
  }

}, getDefaultEventTypes() { /* body not rendered: F1876 */ }, setLayoutAnimationEnabledExperimental() { /* body not rendered: F1877 */ }, sendAccessibilityEvent() {
  var arg0, arg1;

  let str = "focus";
  if (arg1 < 8) {
    str = "windowStateChange";
    if (arg1 < 32) {
      str = "click";
      if (arg1 < 1) {
        str = "viewHoverEnter";
        if (arg1 < 128) {
          const _console = console;
          const _HermesInternal = HermesInternal;
          console.error("sendAccessibilityEvent() dropping event: Called with unsupported eventType: " + arg1);
        }
      }
    }
  }
  const defaultResult = closure_3.default(closure_2.getFabricUIManager());
  const result = defaultResult.findShadowNodeByTag_DEPRECATED(arg0);
  if (result) {
    const result1 = defaultResult.sendAccessibilityEvent(result, str);
  } else {
    const _console2 = console;
    const _HermesInternal2 = HermesInternal;
    console.error("sendAccessibilityEvent() dropping event: Cannot find view with tag #" + arg0);
  }

} };
  HermesBuiltin.arraySpread(obj13, obj10);
  HermesBuiltin.arraySpread(obj13, {});
  HermesBuiltin.arraySpread(obj13, obj12);
  HermesBuiltin.arraySpread(obj13, obj11);
  obj13.getViewManagerConfig = function getViewManagerConfig() { /* body not rendered: F1879 */ };
  obj13.hasViewManagerConfig = function hasViewManagerConfig() {
  var arg0;

  return closure_0.unstable_hasComponent(arg0);

};
  obj13.getConstants = function getConstants() { /* body not rendered: F1881 */ };
  obj13.findSubviewIn = function findSubviewIn() {
  var arg0, arg1, arg2;

  closure_129_0 = arg2;
  const defaultResult = closure_3.default(closure_2.getFabricUIManager());
  closure_129_1 = defaultResult;
  const result = defaultResult.findShadowNodeByTag_DEPRECATED(arg0);
  if (result) {
    defaultResult.findNodeAtPoint(result, arg1[0], arg1[1], function() {
  var arg0;

  if (arg0 > null) {
    const _console2 = console;
    console.error("findSubviewIn(): Cannot find node at point");
  } else {
    const node = arg0.stateNode.node;
    if (node) {
      closure_0 = arg0.stateNode.canonical.nativeTag;
      closure_1.measure(node, function() { /* body not rendered: F10200 */ });
    } else {
      const _console = console;
      console.error("findSubviewIn(): Cannot find node at point");
    }
  }

});
  } else {
    const _console = console;
    const _HermesInternal = HermesInternal;
    console.error("findSubviewIn() noop: Cannot find view with reactTag " + arg0);
  }

};
  obj13.viewIsDescendantOf = function viewIsDescendantOf() {
  var arg0, arg1, arg2;

  const defaultResult = closure_3.default(closure_2.getFabricUIManager());
  const result = defaultResult.findShadowNodeByTag_DEPRECATED(arg0);
  if (result) {
    const result1 = defaultResult.findShadowNodeByTag_DEPRECATED(arg1);
    if (result1) {
      const items = [];
      items[0] = (defaultResult.compareDocumentPosition(result1, result) & 16) !== 0;
      arg2(items);
    } else {
      const _console2 = console;
      const _HermesInternal2 = HermesInternal;
      console.error("viewIsDescendantOf() noop: Cannot find view with ancestorReactTag " + arg1);
    }
  } else {
    const _console = console;
    const _HermesInternal = HermesInternal;
    console.error("viewIsDescendantOf() noop: Cannot find view with reactTag " + arg0);
  }

};
  obj13.configureNextLayoutAnimation = function configureNextLayoutAnimation() {
  var arg0, arg1, arg2;

  const defaultResult = closure_3.default(closure_2.getFabricUIManager());
  const result = defaultResult.configureNextLayoutAnimation(arg0, arg1, arg2);

};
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
      const item1 = ViewManagerNames.forEach(function() {
  var arg0;

  closure_0 = arg0;
  const obj = { get() { /* body not rendered: F7763 */ } };
  closure_1.default(closure_9, arg0, obj);

});
    }
  }
  closure_10 = obj13;
}
