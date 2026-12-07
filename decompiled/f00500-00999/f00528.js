function f528(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let tmp10;
  let tmp12;
  let tmp14;
  let tmp6;
  let tmp8;
  let touchableHandleBlur;
  let touchableHandleFocus;
  const obj = { enumerable: true, get() { /* body not rendered: F4507 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(dependencyMap[0]);
  const _module1 = require(dependencyMap[1]);
  if (!_module1) {
    const obj1 = { default: null };
    obj1.default = _module1;
    tmp6 = obj1;
  } else {
    tmp6 = _module1;
  }
  closure_0 = tmp6;
  const _module2 = require(dependencyMap[2]);
  if (!_module2) {
    const obj14 = { default: null };
    obj14.default = _module2;
    tmp8 = obj14;
  } else {
    tmp8 = _module2;
  }
  closure_1 = tmp8;
  const _module3 = require(dependencyMap[3]);
  if (!_module3) {
    const obj15 = { default: null };
    obj15.default = _module3;
    tmp10 = obj15;
  } else {
    tmp10 = _module3;
  }
  closure_2 = tmp10;
  const _module4 = require(dependencyMap[4]);
  if (!_module4) {
    const obj16 = { default: null };
    obj16.default = _module4;
    tmp12 = obj16;
  } else {
    tmp12 = _module4;
  }
  closure_3 = tmp12;
  const _module5 = require(dependencyMap[5]);
  if (!_module5) {
    const obj17 = { default: null };
    obj17.default = _module5;
    tmp14 = obj17;
  } else {
    tmp14 = _module5;
  }
  closure_4 = tmp14;
  const _module6 = require(dependencyMap[6]);
  const _module7 = require(dependencyMap[7]);
  closure_5 = function extractSingleTouch() { /* body not rendered: F4508 */ };
  const obj18 = { NOT_RESPONDER: "NOT_RESPONDER", RESPONDER_INACTIVE_PRESS_IN: "RESPONDER_INACTIVE_PRESS_IN", RESPONDER_INACTIVE_PRESS_OUT: "RESPONDER_INACTIVE_PRESS_OUT", RESPONDER_ACTIVE_PRESS_IN: "RESPONDER_ACTIVE_PRESS_IN", RESPONDER_ACTIVE_PRESS_OUT: "RESPONDER_ACTIVE_PRESS_OUT", RESPONDER_ACTIVE_LONG_PRESS_IN: "RESPONDER_ACTIVE_LONG_PRESS_IN", RESPONDER_ACTIVE_LONG_PRESS_OUT: "RESPONDER_ACTIVE_LONG_PRESS_OUT", ERROR: "ERROR" };
  closure_6 = obj18;
  const obj19 = { NOT_RESPONDER: false, RESPONDER_INACTIVE_PRESS_IN: false, RESPONDER_INACTIVE_PRESS_OUT: false, RESPONDER_ACTIVE_PRESS_IN: false, RESPONDER_ACTIVE_PRESS_OUT: false, RESPONDER_ACTIVE_LONG_PRESS_IN: false, RESPONDER_ACTIVE_LONG_PRESS_OUT: false, ERROR: false };
  const obj20 = {};
  HermesBuiltin.arraySpread(obj20, obj19);
  obj20.RESPONDER_ACTIVE_PRESS_OUT = true;
  obj20.RESPONDER_ACTIVE_PRESS_IN = true;
  closure_7 = obj20;
  const obj21 = {};
  HermesBuiltin.arraySpread(obj21, obj19);
  obj21.RESPONDER_INACTIVE_PRESS_IN = true;
  obj21.RESPONDER_ACTIVE_PRESS_IN = true;
  obj21.RESPONDER_ACTIVE_LONG_PRESS_IN = true;
  closure_8 = obj21;
  const obj22 = {};
  HermesBuiltin.arraySpread(obj22, obj19);
  obj22.RESPONDER_ACTIVE_LONG_PRESS_IN = true;
  closure_9 = obj22;
  closure_10 = { DELAY: "DELAY", RESPONDER_GRANT: "RESPONDER_GRANT", RESPONDER_RELEASE: "RESPONDER_RELEASE", RESPONDER_TERMINATED: "RESPONDER_TERMINATED", ENTER_PRESS_RECT: "ENTER_PRESS_RECT", LEAVE_PRESS_RECT: "LEAVE_PRESS_RECT", LONG_PRESS_DETECTED: "LONG_PRESS_DETECTED" };
  closure_11 = { NOT_RESPONDER: { DELAY: obj18.ERROR, RESPONDER_GRANT: obj18.RESPONDER_INACTIVE_PRESS_IN, RESPONDER_RELEASE: obj18.ERROR, RESPONDER_TERMINATED: obj18.ERROR, ENTER_PRESS_RECT: obj18.ERROR, LEAVE_PRESS_RECT: obj18.ERROR, LONG_PRESS_DETECTED: obj18.ERROR }, RESPONDER_INACTIVE_PRESS_IN: { DELAY: obj18.RESPONDER_ACTIVE_PRESS_IN, RESPONDER_GRANT: obj18.ERROR, RESPONDER_RELEASE: obj18.NOT_RESPONDER, RESPONDER_TERMINATED: obj18.NOT_RESPONDER, ENTER_PRESS_RECT: obj18.RESPONDER_INACTIVE_PRESS_IN, LEAVE_PRESS_RECT: obj18.RESPONDER_INACTIVE_PRESS_OUT, LONG_PRESS_DETECTED: obj18.ERROR }, RESPONDER_INACTIVE_PRESS_OUT: { DELAY: obj18.RESPONDER_ACTIVE_PRESS_OUT, RESPONDER_GRANT: obj18.ERROR, RESPONDER_RELEASE: obj18.NOT_RESPONDER, RESPONDER_TERMINATED: obj18.NOT_RESPONDER, ENTER_PRESS_RECT: obj18.RESPONDER_INACTIVE_PRESS_IN, LEAVE_PRESS_RECT: obj18.RESPONDER_INACTIVE_PRESS_OUT, LONG_PRESS_DETECTED: obj18.ERROR }, RESPONDER_ACTIVE_PRESS_IN: { DELAY: obj18.ERROR, RESPONDER_GRANT: obj18.ERROR, RESPONDER_RELEASE: obj18.NOT_RESPONDER, RESPONDER_TERMINATED: obj18.NOT_RESPONDER, ENTER_PRESS_RECT: obj18.RESPONDER_ACTIVE_PRESS_IN, LEAVE_PRESS_RECT: obj18.RESPONDER_ACTIVE_PRESS_OUT, LONG_PRESS_DETECTED: obj18.RESPONDER_ACTIVE_LONG_PRESS_IN }, RESPONDER_ACTIVE_PRESS_OUT: { DELAY: obj18.ERROR, RESPONDER_GRANT: obj18.ERROR, RESPONDER_RELEASE: obj18.NOT_RESPONDER, RESPONDER_TERMINATED: obj18.NOT_RESPONDER, ENTER_PRESS_RECT: obj18.RESPONDER_ACTIVE_PRESS_IN, LEAVE_PRESS_RECT: obj18.RESPONDER_ACTIVE_PRESS_OUT, LONG_PRESS_DETECTED: obj18.ERROR }, RESPONDER_ACTIVE_LONG_PRESS_IN: { DELAY: obj18.ERROR, RESPONDER_GRANT: obj18.ERROR, RESPONDER_RELEASE: obj18.NOT_RESPONDER, RESPONDER_TERMINATED: obj18.NOT_RESPONDER, ENTER_PRESS_RECT: obj18.RESPONDER_ACTIVE_LONG_PRESS_IN, LEAVE_PRESS_RECT: obj18.RESPONDER_ACTIVE_LONG_PRESS_OUT, LONG_PRESS_DETECTED: obj18.RESPONDER_ACTIVE_LONG_PRESS_IN }, RESPONDER_ACTIVE_LONG_PRESS_OUT: { DELAY: obj18.ERROR, RESPONDER_GRANT: obj18.ERROR, RESPONDER_RELEASE: obj18.NOT_RESPONDER, RESPONDER_TERMINATED: obj18.NOT_RESPONDER, ENTER_PRESS_RECT: obj18.RESPONDER_ACTIVE_LONG_PRESS_IN, LEAVE_PRESS_RECT: obj18.RESPONDER_ACTIVE_LONG_PRESS_OUT, LONG_PRESS_DETECTED: obj18.ERROR }, error: { DELAY: obj18.NOT_RESPONDER, RESPONDER_GRANT: obj18.RESPONDER_INACTIVE_PRESS_IN, RESPONDER_RELEASE: obj18.NOT_RESPONDER, RESPONDER_TERMINATED: obj18.NOT_RESPONDER, ENTER_PRESS_RECT: obj18.NOT_RESPONDER, LEAVE_PRESS_RECT: obj18.NOT_RESPONDER, LONG_PRESS_DETECTED: obj18.NOT_RESPONDER } };
  closure_12 = 130;
  closure_13 = 20;
  closure_14 = 370;
  closure_15 = 10;
  const obj24 = { componentDidMount() { /* body not rendered: F4509 */ }, componentWillUnmount() { /* body not rendered: F4510 */ }, touchableGetInitialState() { /* body not rendered: F4511 */ }, touchableHandleResponderTerminationRequest() { /* body not rendered: F4512 */ }, touchableHandleStartShouldSetResponder() { /* body not rendered: F4513 */ }, touchableLongPressCancelsPress() { /* body not rendered: F4514 */ }, touchableHandleResponderGrant() { /* body not rendered: F4515 */ }, touchableHandleResponderRelease() { /* body not rendered: F4516 */ }, touchableHandleResponderTerminate() { /* body not rendered: F4517 */ }, touchableHandleResponderMove() { /* body not rendered: F4518 */ }, touchableHandleFocus() { /* body not rendered: F4519 */ }, touchableHandleBlur() { /* body not rendered: F4520 */ }, _remeasureMetricsOnActivation() { /* body not rendered: F4521 */ }, _handleQueryLayout() { /* body not rendered: F4522 */ }, _handleDelay() { /* body not rendered: F4523 */ }, _handleLongDelay() { /* body not rendered: F4524 */ }, _receiveSignal() { /* body not rendered: F4525 */ }, _cancelLongPressDelayTimeout() { /* body not rendered: F4526 */ }, _isHighlight() { /* body not rendered: F4527 */ }, _savePressInLocation() { /* body not rendered: F4528 */ }, _getDistanceBetweenPoints() { /* body not rendered: F4529 */ }, _performSideEffectsForTransition() { /* body not rendered: F4530 */ }, _startHighlight() { /* body not rendered: F4531 */ }, _endHighlight() { /* body not rendered: F4532 */ }, withoutDefaultFocusAndBlur: {} };
  const obj23 = { NOT_RESPONDER: { DELAY: obj18.ERROR, RESPONDER_GRANT: obj18.RESPONDER_INACTIVE_PRESS_IN, RESPONDER_RELEASE: obj18.ERROR, RESPONDER_TERMINATED: obj18.ERROR, ENTER_PRESS_RECT: obj18.ERROR, LEAVE_PRESS_RECT: obj18.ERROR, LONG_PRESS_DETECTED: obj18.ERROR }, RESPONDER_INACTIVE_PRESS_IN: { DELAY: obj18.RESPONDER_ACTIVE_PRESS_IN, RESPONDER_GRANT: obj18.ERROR, RESPONDER_RELEASE: obj18.NOT_RESPONDER, RESPONDER_TERMINATED: obj18.NOT_RESPONDER, ENTER_PRESS_RECT: obj18.RESPONDER_INACTIVE_PRESS_IN, LEAVE_PRESS_RECT: obj18.RESPONDER_INACTIVE_PRESS_OUT, LONG_PRESS_DETECTED: obj18.ERROR }, RESPONDER_INACTIVE_PRESS_OUT: { DELAY: obj18.RESPONDER_ACTIVE_PRESS_OUT, RESPONDER_GRANT: obj18.ERROR, RESPONDER_RELEASE: obj18.NOT_RESPONDER, RESPONDER_TERMINATED: obj18.NOT_RESPONDER, ENTER_PRESS_RECT: obj18.RESPONDER_INACTIVE_PRESS_IN, LEAVE_PRESS_RECT: obj18.RESPONDER_INACTIVE_PRESS_OUT, LONG_PRESS_DETECTED: obj18.ERROR }, RESPONDER_ACTIVE_PRESS_IN: { DELAY: obj18.ERROR, RESPONDER_GRANT: obj18.ERROR, RESPONDER_RELEASE: obj18.NOT_RESPONDER, RESPONDER_TERMINATED: obj18.NOT_RESPONDER, ENTER_PRESS_RECT: obj18.RESPONDER_ACTIVE_PRESS_IN, LEAVE_PRESS_RECT: obj18.RESPONDER_ACTIVE_PRESS_OUT, LONG_PRESS_DETECTED: obj18.RESPONDER_ACTIVE_LONG_PRESS_IN }, RESPONDER_ACTIVE_PRESS_OUT: { DELAY: obj18.ERROR, RESPONDER_GRANT: obj18.ERROR, RESPONDER_RELEASE: obj18.NOT_RESPONDER, RESPONDER_TERMINATED: obj18.NOT_RESPONDER, ENTER_PRESS_RECT: obj18.RESPONDER_ACTIVE_PRESS_IN, LEAVE_PRESS_RECT: obj18.RESPONDER_ACTIVE_PRESS_OUT, LONG_PRESS_DETECTED: obj18.ERROR }, RESPONDER_ACTIVE_LONG_PRESS_IN: { DELAY: obj18.ERROR, RESPONDER_GRANT: obj18.ERROR, RESPONDER_RELEASE: obj18.NOT_RESPONDER, RESPONDER_TERMINATED: obj18.NOT_RESPONDER, ENTER_PRESS_RECT: obj18.RESPONDER_ACTIVE_LONG_PRESS_IN, LEAVE_PRESS_RECT: obj18.RESPONDER_ACTIVE_LONG_PRESS_OUT, LONG_PRESS_DETECTED: obj18.RESPONDER_ACTIVE_LONG_PRESS_IN }, RESPONDER_ACTIVE_LONG_PRESS_OUT: { DELAY: obj18.ERROR, RESPONDER_GRANT: obj18.ERROR, RESPONDER_RELEASE: obj18.NOT_RESPONDER, RESPONDER_TERMINATED: obj18.NOT_RESPONDER, ENTER_PRESS_RECT: obj18.RESPONDER_ACTIVE_LONG_PRESS_IN, LEAVE_PRESS_RECT: obj18.RESPONDER_ACTIVE_LONG_PRESS_OUT, LONG_PRESS_DETECTED: obj18.ERROR }, error: { DELAY: obj18.NOT_RESPONDER, RESPONDER_GRANT: obj18.RESPONDER_INACTIVE_PRESS_IN, RESPONDER_RELEASE: obj18.NOT_RESPONDER, RESPONDER_TERMINATED: obj18.NOT_RESPONDER, ENTER_PRESS_RECT: obj18.NOT_RESPONDER, LEAVE_PRESS_RECT: obj18.NOT_RESPONDER, LONG_PRESS_DETECTED: obj18.NOT_RESPONDER } };
  ({ touchableHandleFocus, touchableHandleBlur } = obj24);
  obj24.withoutDefaultFocusAndBlur = HermesBuiltin.arraySpread({}, obj24, Object.assign({ touchableHandleFocus: 0, touchableHandleBlur: 0 }));
  closure_16 = { Mixin: obj24, renderDebugView() { /* body not rendered: F4533 */ } };
}
