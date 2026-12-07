module.exports = function f36(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "EVENT_TARGET_GET_THE_PARENT_KEY", obj);
  const obj1 = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "EVENT_TARGET_GET_DECLARATIVE_LISTENER_KEY", obj1);
  const obj4 = { enumerable: true, get() {

  return closure_3;

} };
  Object.defineProperty(exports, "INTERNAL_DISPATCH_METHOD_KEY", obj4);
  exports.getEventTargetParent = function getEventTargetParent() {
  var arg0;

  let tmp2;
  let tmp3;
  try {
    tmp3 = arg0[closure_4];
    tmp2 = closure_4;
  } catch (e) {
    if (tmp3 < undefined) {
      return tmp3;
    } else {
      const tmp5 = arg0[closure_1]();
      arg0[tmp2] = tmp5;
      return tmp5;
    }
  }

};
  exports.dispatchTrustedEvent = function dispatchTrustedEvent() {
  var arg0, arg1, arg2;

  closure_0.setIsTrusted(arg1, true);
  return arg0[closure_3](arg1, arg2);

};
  closure_0 = require(33);
  closure_1 = Symbol("EventTarget[get the parent]");
  closure_2 = Symbol("EventTarget[get listener from props]");
  closure_3 = Symbol("EventTarget[dispatch]");
  closure_4 = Symbol("EventTarget[dispatch parent cache]");
}
