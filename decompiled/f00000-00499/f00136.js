function f136(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let tmp3;
  let tmp5;
  let tmp7;
  closure_7 = function getHandler() { /* body not rendered: F2042 */ };
  closure_8 = function asEventTarget() { /* body not rendered: F2043 */ };
  closure_14 = function dispatchResponderEvent() { /* body not rendered: F2045 */ };
  exports.rethrowCaughtError = function rethrowCaughtError() { /* body not rendered: F2044 */ };
  exports.processResponderEvent = function processResponderEvent() { /* body not rendered: F2046 */ };
  closure_0 = require(dependencyMap[0]);
  closure_1 = require(dependencyMap[1]);
  closure_2 = require(dependencyMap[2]);
  closure_3 = require(dependencyMap[3]);
  const _module = require(dependencyMap[4]);
  if (!_module) {
    const obj = { default: null };
    obj.default = _module;
    tmp3 = obj;
  } else {
    tmp3 = _module;
  }
  closure_4 = tmp3;
  const _module1 = require(dependencyMap[5]);
  if (!_module1) {
    const obj1 = { default: null };
    obj1.default = _module1;
    tmp5 = obj1;
  } else {
    tmp5 = _module1;
  }
  closure_5 = tmp5;
  const _module2 = require(dependencyMap[6]);
  if (!_module2) {
    const obj5 = { default: null };
    obj5.default = _module2;
    tmp7 = obj5;
  } else {
    tmp7 = _module2;
  }
  closure_6 = tmp7;
  closure_9 = null;
  closure_10 = 0;
  const items = ["topTouchStart"];
  const items1 = ["topTouchMove"];
  const items2 = ["topTouchCancel", "topTouchEnd"];
  closure_11 = { startShouldSetResponder: { phasedRegistrationNames: { bubbled: "onStartShouldSetResponder", captured: "onStartShouldSetResponderCapture" }, dependencies: items }, scrollShouldSetResponder: { phasedRegistrationNames: { bubbled: "onScrollShouldSetResponder", captured: "onScrollShouldSetResponderCapture" }, dependencies: ["topScroll"] }, selectionChangeShouldSetResponder: { phasedRegistrationNames: { bubbled: "onSelectionChangeShouldSetResponder", captured: "onSelectionChangeShouldSetResponderCapture" }, dependencies: ["topSelectionChange"] }, moveShouldSetResponder: { phasedRegistrationNames: { bubbled: "onMoveShouldSetResponder", captured: "onMoveShouldSetResponderCapture" }, dependencies: items1 }, responderStart: { registrationName: "onResponderStart", dependencies: items }, responderMove: { registrationName: "onResponderMove", dependencies: items1 }, responderEnd: { registrationName: "onResponderEnd", dependencies: items2 }, responderRelease: { registrationName: "onResponderRelease", dependencies: items2 }, responderTerminationRequest: { registrationName: "onResponderTerminationRequest", dependencies: [] }, responderGrant: { registrationName: "onResponderGrant", dependencies: [] }, responderReject: { registrationName: "onResponderReject", dependencies: [] }, responderTerminate: { registrationName: "onResponderTerminate", dependencies: [] } };
  closure_12 = null;
  closure_13 = false;
}
