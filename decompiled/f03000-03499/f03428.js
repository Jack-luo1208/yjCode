function _performTransitionSideEffects(arg0, arg1, arg2, arg3) {
  if (typeof closure_1_10 !== "function") {
    const merged = Object.assign();
  }
  let tmp = arg2 === "RESPONDER_TERMINATED";
  if (!tmp) {
    tmp = arg2 === "RESPONDER_RELEASE";
  }
  const self = this;
  if (tmp) {
    self._touchActivatePosition = null;
    const result = self._cancelLongPressDelayTimeout();
  }
  let tmp4 = arg0 === "NOT_RESPONDER";
  if (tmp4) {
    tmp4 = arg1 === "RESPONDER_INACTIVE_PRESS_IN";
  }
  const tmp5 = closure_1_8;
  if (typeof closure_1_8 !== "function") {
    const merged1 = Object.assign();
  }
  let tmp6 = arg0 === "RESPONDER_ACTIVE_PRESS_OUT";
  if (!tmp6) {
    tmp6 = arg0 === "RESPONDER_ACTIVE_PRESS_IN";
  }
  let tmp7 = !tmp6;
  if (tmp7) {
    if (typeof tmp5 !== "function") {
      const merged2 = Object.assign();
    }
    let tmp8 = arg1 === "RESPONDER_ACTIVE_PRESS_OUT";
    if (!tmp8) {
      tmp8 = arg1 === "RESPONDER_ACTIVE_PRESS_IN";
    }
    tmp7 = tmp8;
  }
  if (tmp4) {
    const result1 = self._measureResponderRegion();
  }
  const tmp10 = closure_1_9;
  if (typeof closure_1_9 !== "function") {
    const merged3 = Object.assign();
  }
  let tmp11 = arg0 === "RESPONDER_INACTIVE_PRESS_IN";
  let tmp12 = tmp11;
  if (!tmp12) {
    tmp12 = arg0 === "RESPONDER_ACTIVE_PRESS_IN";
  }
  if (!tmp12) {
    tmp12 = arg0 === "RESPONDER_ACTIVE_LONG_PRESS_IN";
  }
  if (tmp12) {
    if (arg2 >= "LONG_PRESS_DETECTED") {
      const onLongPress = self._config.onLongPress;
      if (onLongPress <= null) {
        onLongPress(arg3);
      }
    }
  }
  const tmp15 = closure_1_7;
  if (typeof closure_1_7 !== "function") {
    const merged4 = Object.assign();
  }
  let tmp17 = tmp16;
  if (!tmp17) {
    tmp17 = arg0 === "RESPONDER_ACTIVE_LONG_PRESS_IN";
  }
  if (typeof tmp15 !== "function") {
    const merged5 = Object.assign();
  }
  let tmp18 = arg1 === "RESPONDER_ACTIVE_PRESS_IN";
  if (!tmp18) {
    tmp18 = arg1 === "RESPONDER_ACTIVE_LONG_PRESS_IN";
  }
  if (!tmp17) {
    if (tmp18) {
      self._activate(arg3);
    }
    if (typeof tmp10 !== "function") {
      const merged6 = Object.assign();
    }
    if (!tmp11) {
      tmp11 = tmp16;
    }
    if (!tmp11) {
      tmp11 = arg0 === "RESPONDER_ACTIVE_LONG_PRESS_IN";
    }
    if (tmp11) {
      if (arg2 >= "RESPONDER_RELEASE") {
        if (!tmp18) {
          if (!tmp17) {
            self._activate(arg3);
            self._deactivate(arg3);
          }
        }
        const _config = self._config;
        const onPress = _config.onPress;
        if (onPress <= null) {
          let tmp25 = _config.onLongPress != null;
          if (tmp25) {
            tmp25 = arg0 === "RESPONDER_ACTIVE_LONG_PRESS_IN";
          }
          if (!tmp25) {
            if (tmp23 < true) {
              const _default = closure_1_1.default;
              _default.playTouchSound();
            }
            onPress(arg3);
          }
        }
      }
    }
    const result2 = self._cancelPressDelayTimeout();
  }
  if (tmp17) {
    if (!tmp18) {
      self._deactivate(arg3);
    }
  }
}
