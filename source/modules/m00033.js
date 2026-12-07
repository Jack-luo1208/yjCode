module.exports = function f35(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() {

  return closure_0;

} };
  Object.defineProperty(exports, "COMPOSED_PATH_KEY", obj);
  const obj1 = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "CURRENT_TARGET_KEY", obj1);
  const obj12 = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "EVENT_PHASE_KEY", obj12);
  const obj13 = { enumerable: true, get() {

  return closure_3;

} };
  Object.defineProperty(exports, "IN_PASSIVE_LISTENER_FLAG_KEY", obj13);
  const obj14 = { enumerable: true, get() {

  return closure_4;

} };
  Object.defineProperty(exports, "IS_TRUSTED_KEY", obj14);
  const obj15 = { enumerable: true, get() {

  return closure_5;

} };
  Object.defineProperty(exports, "STOP_IMMEDIATE_PROPAGATION_FLAG_KEY", obj15);
  const obj16 = { enumerable: true, get() {

  return closure_6;

} };
  Object.defineProperty(exports, "STOP_PROPAGATION_FLAG_KEY", obj16);
  const obj17 = { enumerable: true, get() {

  return closure_7;

} };
  Object.defineProperty(exports, "TARGET_KEY", obj17);
  const obj18 = { enumerable: true, get() {

  return closure_8;

} };
  Object.defineProperty(exports, "EVENT_INIT_TIMESTAMP_KEY", obj18);
  const obj19 = { enumerable: true, get() {

  return closure_9;

} };
  Object.defineProperty(exports, "BUBBLED_PROP_NAME_KEY", obj19);
  const obj20 = { enumerable: true, get() {

  return closure_10;

} };
  Object.defineProperty(exports, "CAPTURED_PROP_NAME_KEY", obj20);
  exports.getBubbledPropName = function getBubbledPropName() {
  var arg0;

  return arg0[closure_9];

};
  exports.setBubbledPropName = function setBubbledPropName() {
  var arg0, arg1;

  arg0[closure_9] = arg1;

};
  exports.getCapturedPropName = function getCapturedPropName() {
  var arg0;

  return arg0[closure_10];

};
  exports.setCapturedPropName = function setCapturedPropName() {
  var arg0, arg1;

  arg0[closure_10] = arg1;

};
  exports.getCurrentTarget = function getCurrentTarget() {
  var arg0;

  return arg0[closure_1];

};
  exports.setCurrentTarget = function setCurrentTarget() {
  var arg0, arg1;

  arg0[closure_1] = arg1;

};
  exports.getComposedPath = function getComposedPath() {
  var arg0;

  return arg0[closure_0];

};
  exports.setComposedPath = function setComposedPath() {
  var arg0, arg1;

  arg0[closure_0] = arg1;

};
  exports.getEventPhase = function getEventPhase() {
  var arg0;

  return arg0[closure_2];

};
  exports.setEventPhase = function setEventPhase() {
  var arg0, arg1;

  arg0[closure_2] = arg1;

};
  exports.getInPassiveListenerFlag = function getInPassiveListenerFlag() {
  var arg0;

  return arg0[closure_3];

};
  exports.setInPassiveListenerFlag = function setInPassiveListenerFlag() {
  var arg0, arg1;

  arg0[closure_3] = arg1;

};
  exports.getIsTrusted = function getIsTrusted() {
  var arg0;

  return arg0[closure_4];

};
  exports.setIsTrusted = function setIsTrusted() {
  var arg0, arg1;

  arg0[closure_4] = arg1;

};
  exports.getStopImmediatePropagationFlag = function getStopImmediatePropagationFlag() {
  var arg0;

  return arg0[closure_5];

};
  exports.setStopImmediatePropagationFlag = function setStopImmediatePropagationFlag() {
  var arg0, arg1;

  arg0[closure_5] = arg1;

};
  exports.getStopPropagationFlag = function getStopPropagationFlag() {
  var arg0;

  return arg0[closure_6];

};
  exports.setStopPropagationFlag = function setStopPropagationFlag() {
  var arg0, arg1;

  arg0[closure_6] = arg1;

};
  exports.getTarget = function getTarget() {
  var arg0;

  return arg0[closure_7];

};
  exports.setTarget = function setTarget() {
  var arg0, arg1;

  arg0[closure_7] = arg1;

};
  exports.setEventInitTimeStamp = function setEventInitTimeStamp() {
  var arg0, arg1;

  if (typeof arg1 === "number") {
    arg0[closure_8] = arg1;
  }

};
  closure_0 = Symbol("composedPath");
  closure_1 = Symbol("currentTarget");
  closure_2 = Symbol("eventPhase");
  closure_3 = Symbol("inPassiveListenerFlag");
  closure_4 = Symbol("isTrusted");
  closure_5 = Symbol("stopPropagationFlag");
  closure_6 = Symbol("stopPropagationFlag");
  closure_7 = Symbol("target");
  closure_8 = Symbol("eventInitTimestamp");
  closure_9 = Symbol("bubbledPropName");
  closure_10 = Symbol("capturedPropName");
}
