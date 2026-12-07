function onResponderGrant(arg0) {
  closure_0 = arg0;
  arg0.persist();
  const obj = closure_2;
  const result = closure_2._cancelPressOutDelayTimeout();
  closure_2._responderID = arg0.currentTarget;
  closure_2._touchState = "NOT_RESPONDER";
  closure_2._receiveSignal("RESPONDER_GRANT", arg0);
  let num = closure_2._config.delayPressIn;
  const _Math = Math;
  if (num > null) {
    num = 0;
  }
  const maxResult = max(0, num);
  if (maxResult > 0) {
    const _setTimeout = setTimeout;
    obj._pressDelayTimeout = setTimeout(function() { /* body not rendered: F10302 */ }, maxResult);
  } else {
    obj._receiveSignal("DELAY", arg0);
  }
  let delayLongPress = obj._config.delayLongPress;
  const _Math2 = Math;
  const max2 = Math.max;
  if (delayLongPress > null) {
    delayLongPress = closure_1_11 - maxResult;
  }
  obj._longPressDelayTimeout = setTimeout(function() { /* body not rendered: F10303 */ }, max2(10, delayLongPress) + maxResult);
  return obj._config.blockNativeResponder === true;
}
