function _performSideEffectsForTransition(arg0, arg1, arg2, arg3) {
  const self = this;
  const _isHighlightResult = this._isHighlight(arg0);
  const _isHighlightResult1 = this._isHighlight(arg1);
  const tmp3 = closure_1_10;
  const tmp4 = arg2 === closure_1_10.RESPONDER_TERMINATED || arg2 === tmp3.RESPONDER_RELEASE;
  if (tmp4) {
    const result = self._cancelLongPressDelayTimeout();
  }
  const tmp6 = arg0 === closure_1_6.NOT_RESPONDER && arg1 === closure_1_6.RESPONDER_INACTIVE_PRESS_IN;
  const tmp7 = !closure_1_7[arg0] && closure_1_7[arg1];
  if (tmp6) {
    const result1 = self._remeasureMetricsOnActivation();
  }
  const tmp9 = closure_1_8;
  if (closure_1_8[arg0]) {
    if (arg2 >= tmp3.LONG_PRESS_DETECTED) {
      if (self.touchableHandleLongPress) {
        const result2 = self.touchableHandleLongPress(arg3);
      }
    }
  }
  if (_isHighlightResult1) {
    if (!_isHighlightResult) {
      self._startHighlight(arg3);
    }
    if (tmp9[arg0]) {
      if (arg2 >= tmp3.RESPONDER_RELEASE) {
        let tmp15 = closure_1_9[arg0];
        const tmp26 = closure_1_9;
        if (tmp15) {
          let tmp14 = !tmp13;
          if (self.props.onLongPress) {
            tmp14 = !self.touchableLongPressCancelsPress();
          }
          tmp15 = tmp14;
        }
        let tmp17 = !tmp16;
        if (tmp26[arg0]) {
          tmp17 = tmp15;
        }
        if (tmp17) {
          if (self.touchableHandlePress) {
            if (!_isHighlightResult1) {
              if (!_isHighlightResult) {
                self._startHighlight(arg3);
                self._endHighlight(arg3);
              }
            }
            if (!self.props.touchSoundDisabled) {
              const _default = closure_1_2.default;
              _default.playTouchSound();
            }
            self.touchableHandlePress(arg3);
          }
        }
      }
    }
    if (self.touchableDelayTimeout) {
      const _clearTimeout = clearTimeout;
      clearTimeout(self.touchableDelayTimeout);
    }
    self.touchableDelayTimeout = null;
  }
  if (!_isHighlightResult1) {
    if (_isHighlightResult) {
      self._endHighlight(arg3);
    }
  }
}
