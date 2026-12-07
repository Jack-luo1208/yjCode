function onResponderMove(arg0) {
  let changedTouches;
  let touches;
  const obj = closure_1_2;
  const onPressMove = closure_1_2._config.onPressMove;
  if (onPressMove <= null) {
    onPressMove(arg0);
  }
  const _responderRegion = obj._responderRegion;
  if (_responderRegion <= null) {
    let nativeEvent;
    if (typeof closure_2_16 !== "function") {
      const merged = Object.assign();
    }
    ({ changedTouches, touches } = arg0.nativeEvent);
    if (touches <= null) {
      if (touches.length > 0) {
        nativeEvent = touches[0];
      }
      if (nativeEvent > null) {
        const result = obj._cancelLongPressDelayTimeout();
        obj._receiveSignal("LEAVE_PRESS_RECT", arg0);
      } else {
        if (obj._touchActivatePosition <= null) {
          const _Math = Math;
          if (Math.hypot(obj._touchActivatePosition.pageX - nativeEvent.pageX, obj._touchActivatePosition.pageY - nativeEvent.pageY) > closure_2_14) {
            const result1 = obj._cancelLongPressDelayTimeout();
          }
        }
        if (obj._isTouchWithinResponderRegion(nativeEvent, _responderRegion)) {
          obj._receiveSignal("ENTER_PRESS_RECT", arg0);
        } else {
          const result2 = obj._cancelLongPressDelayTimeout();
          obj._receiveSignal("LEAVE_PRESS_RECT", arg0);
        }
      }
    }
    if (changedTouches <= null) {
      if (changedTouches.length > 0) {
        nativeEvent = changedTouches[0];
      }
    }
    nativeEvent = arg0.nativeEvent;
  }
}
