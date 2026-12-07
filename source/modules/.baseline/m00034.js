module.exports = function f36(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() { /* body not rendered: F1535 */ } };
  Object.defineProperty(exports, "EVENT_TARGET_GET_THE_PARENT_KEY", obj);
  const obj1 = { enumerable: true, get() { /* body not rendered: F1536 */ } };
  Object.defineProperty(exports, "EVENT_TARGET_GET_DECLARATIVE_LISTENER_KEY", obj1);
  const obj4 = { enumerable: true, get() { /* body not rendered: F1537 */ } };
  Object.defineProperty(exports, "INTERNAL_DISPATCH_METHOD_KEY", obj4);
  exports.getEventTargetParent = function getEventTargetParent() { /* body not rendered: F1533 */ };
  exports.dispatchTrustedEvent = function dispatchTrustedEvent() { /* body not rendered: F1534 */ };
  closure_0 = require(33);
  closure_1 = Symbol("EventTarget[get the parent]");
  closure_2 = Symbol("EventTarget[get listener from props]");
  closure_3 = Symbol("EventTarget[dispatch]");
  closure_4 = Symbol("EventTarget[dispatch parent cache]");
}
