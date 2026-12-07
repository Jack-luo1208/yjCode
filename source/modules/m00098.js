module.exports = function f100(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp3;
  closure_0 = global;
  closure_4 = function createProxyWithCachedProperties() { /* body not rendered: F1861 */ };
  exports.getFabricUIManager = function getFabricUIManager() {

  if (closure_2 > null) {
    if (closure_0.nativeFabricUIManager <= null) {
      closure_2 = closure_4(tmp.nativeFabricUIManager, closure_3);
    }
  }
  return closure_2;

};
  const _module = require(9);
  if (!_module) {
    const obj = { default: null };
    obj.default = _module;
    tmp3 = obj;
  } else {
    tmp3 = _module;
  }
  closure_1 = tmp3;
  closure_3 = ["createNode", "cloneNode", "cloneNodeWithNewChildren", "cloneNodeWithNewProps", "cloneNodeWithNewChildrenAndProps", "createChildSet", "appendChild", "appendChildToSet", "completeRoot", "measure", "measureInWindow", "measureLayout", "configureNextLayoutAnimation", "sendAccessibilityEvent", "findShadowNodeByTag_DEPRECATED", "setNativeProps", "dispatchCommand", "compareDocumentPosition", "getBoundingClientRect", "setIsJSResponder", "unstable_DefaultEventPriority", "unstable_DiscreteEventPriority", "unstable_ContinuousEventPriority", "unstable_IdleEventPriority", "unstable_getCurrentEventPriority"];
}
