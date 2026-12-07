module.exports = function f41(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp11;
  exports.renderElement = function renderElement() {
  var arg0;

  const _default = closure_1.default;
  const obj = { onCaughtError: closure_0.onCaughtError, onUncaughtError: closure_0.onUncaughtError, onRecoverableError: closure_0.onRecoverableError };
  _default.render(arg0.element, Number(arg0.rootTag), null, true, obj);

};
  const obj = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "dispatchCommand", obj);
  const obj1 = { enumerable: true, get() {

  return closure_3;

} };
  Object.defineProperty(exports, "findHostInstance_DEPRECATED", obj1);
  const obj10 = { enumerable: true, get() {

  return closure_4;

} };
  Object.defineProperty(exports, "findNodeHandle", obj10);
  const obj11 = { enumerable: true, get() {

  return closure_5;

} };
  Object.defineProperty(exports, "sendAccessibilityEvent", obj11);
  const obj12 = { enumerable: true, get() {

  return closure_6;

} };
  Object.defineProperty(exports, "isChildPublicInstance", obj12);
  const obj13 = { enumerable: true, get() {

  return closure_7;

} };
  Object.defineProperty(exports, "getNodeFromInternalInstanceHandle", obj13);
  const obj14 = { enumerable: true, get() {

  return closure_8;

} };
  Object.defineProperty(exports, "getPublicInstanceFromInternalInstanceHandle", obj14);
  const obj15 = { enumerable: true, get() {

  return closure_9;

} };
  Object.defineProperty(exports, "getPublicInstanceFromRootTag", obj15);
  exports.isProfilingRenderer = function isProfilingRenderer() { /* body not rendered: F1560 */ };
  closure_0 = require(40);
  const _module = require(52);
  if (!_module) {
    const obj16 = { default: null };
    obj16.default = _module;
    tmp11 = obj16;
  } else {
    tmp11 = _module;
  }
  closure_1 = tmp11;
  const _module1 = require(50);
  closure_2 = tmp11.default.dispatchCommand;
  closure_3 = tmp11.default.findHostInstance_DEPRECATED;
  closure_4 = tmp11.default.findNodeHandle;
  closure_5 = tmp11.default.sendAccessibilityEvent;
  closure_6 = tmp11.default.isChildPublicInstance;
  closure_7 = tmp11.default.getNodeFromInternalInstanceHandle;
  closure_8 = tmp11.default.getPublicInstanceFromInternalInstanceHandle;
  closure_9 = tmp11.default.getPublicInstanceFromRootTag;
}
