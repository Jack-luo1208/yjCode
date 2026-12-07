function touchableHandleResponderMove(arg0) {
  let bottom;
  let changedTouches;
  let left;
  let right;
  let top;
  let touches;
  const self = this;
  if (this.state.touchable.positionOnActivate) {
    let result;
    const positionOnActivate = self.state.touchable.positionOnActivate;
    const dimensionsOnActivate = self.state.touchable.dimensionsOnActivate;
    if (self.touchableGetPressRectOffset) {
      result = self.touchableGetPressRectOffset();
    } else {
      result = { left: null, right: null, top: null, bottom: null };
      result.left = closure_1_13;
      result.right = closure_1_13;
      result.top = closure_1_13;
      result.bottom = closure_1_13;
    }
    ({ left, top, right, bottom } = result);
    let touchableGetHitSlopResult = null;
    if (self.touchableGetHitSlop) {
      touchableGetHitSlopResult = self.touchableGetHitSlop();
    }
    let sum3 = bottom;
    let tmp4 = right;
    let tmp5 = top;
    let tmp6 = left;
    if (touchableGetHitSlopResult) {
      let num = touchableGetHitSlopResult.top;
      const sum = left + (touchableGetHitSlopResult.left || 0);
      const tmp7 = touchableGetHitSlopResult.left || 0;
      if (!num) {
        num = 0;
      }
      let num2 = touchableGetHitSlopResult.right;
      const sum1 = top + num;
      if (!num2) {
        num2 = 0;
      }
      let num3 = touchableGetHitSlopResult.bottom;
      const sum2 = right + num2;
      if (!num3) {
        num3 = 0;
      }
      sum3 = bottom + num3;
      tmp4 = sum2;
      tmp5 = sum1;
      tmp6 = sum;
    }
    let nativeEvent = arg0.nativeEvent;
    if (typeof closure_1_5 !== "function") {
      const merged = Object.assign();
    }
    ({ touches, changedTouches } = nativeEvent);
    let tmp13 = touches;
    if (tmp13) {
      tmp13 = touches.length > 0;
    }
    let tmp14 = changedTouches;
    if (tmp14) {
      tmp14 = changedTouches.length > 0;
    }
    if (!tmp13) {
      let first;
      if (tmp14) {
        first = changedTouches[0];
      }
      if (self.pressInLocation) {
        if (self._getDistanceBetweenPoints(first && first.pageX, first && first.pageY, self.pressInLocation.pageX, self.pressInLocation.pageY) > closure_1_15) {
          const result1 = self._cancelLongPressDelayTimeout();
        }
      }
      const tmp23 = (first && first.pageX) > positionOnActivate.left - tmp6 && (first && first.pageY) > positionOnActivate.top - tmp5 && (first && first.pageX) < positionOnActivate.left + dimensionsOnActivate.width + tmp4 && (first && first.pageY) < positionOnActivate.top + dimensionsOnActivate.height + sum3;
      if (tmp23) {
        const touchState = self.state.touchable.touchState;
        self._receiveSignal(closure_1_10.ENTER_PRESS_RECT, arg0);
        if (self.state.touchable.touchState >= closure_1_6.RESPONDER_INACTIVE_PRESS_IN) {
          if (touchState < closure_1_6.RESPONDER_INACTIVE_PRESS_IN) {
            const result2 = self._cancelLongPressDelayTimeout();
          }
        }
      } else {
        const result3 = self._cancelLongPressDelayTimeout();
        self._receiveSignal(closure_1_10.LEAVE_PRESS_RECT, arg0);
      }
    }
    if (tmp13) {
      nativeEvent = touches[0];
    }
    first = nativeEvent;
  }
}
