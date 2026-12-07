module.exports = function f528(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp10;
  let tmp12;
  let tmp14;
  let tmp6;
  let tmp8;
  let touchableHandleBlur;
  let touchableHandleFocus;
  const obj = { enumerable: true, get() {

  return closure_16;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(282);
  const _module1 = require(97);
  if (!_module1) {
    const obj1 = { default: null };
    obj1.default = _module1;
    tmp6 = obj1;
  } else {
    tmp6 = _module1;
  }
  closure_0 = tmp6;
  const _module2 = require(47);
  if (!_module2) {
    const obj14 = { default: null };
    obj14.default = _module2;
    tmp8 = obj14;
  } else {
    tmp8 = _module2;
  }
  closure_1 = tmp8;
  const _module3 = require(312);
  if (!_module3) {
    const obj15 = { default: null };
    obj15.default = _module3;
    tmp10 = obj15;
  } else {
    tmp10 = _module3;
  }
  closure_2 = tmp10;
  const _module4 = require(527);
  if (!_module4) {
    const obj16 = { default: null };
    obj16.default = _module4;
    tmp12 = obj16;
  } else {
    tmp12 = _module4;
  }
  closure_3 = tmp12;
  const _module5 = require(529);
  if (!_module5) {
    const obj17 = { default: null };
    obj17.default = _module5;
    tmp14 = obj17;
  } else {
    tmp14 = _module5;
  }
  closure_4 = tmp14;
  const _module6 = require(50);
  const _module7 = require(227);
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
  const obj24 = { componentDidMount() {


}, componentWillUnmount() { /* body not rendered: F4510 */ }, touchableGetInitialState() { /* body not rendered: F4511 */ }, touchableHandleResponderTerminationRequest() { /* body not rendered: F4512 */ }, touchableHandleStartShouldSetResponder() { /* body not rendered: F4513 */ }, touchableLongPressCancelsPress() { /* body not rendered: F4514 */ }, touchableHandleResponderGrant() {
  var arg0;

  let bound;
  let bound1;
  const self = this;
  const currentTarget = arg0.currentTarget;
  arg0.persist();
  if (this.pressOutDelayTimeout) {
    const _clearTimeout = clearTimeout;
    clearTimeout(self.pressOutDelayTimeout);
  }
  self.pressOutDelayTimeout = null;
  self.state.touchable.touchState = closure_6.NOT_RESPONDER;
  self.state.touchable.responderID = currentTarget;
  self._receiveSignal(closure_10.RESPONDER_GRANT, arg0);
  if (self.touchableGetHighlightDelayMS < undefined) {
    const _Math = Math;
    bound = Math.max(self.touchableGetHighlightDelayMS(), 0);
  } else {
    bound = closure_12;
  }
  if (isNaN(bound)) {
    bound = closure_12;
  }
  if (bound < 0) {
    const _setTimeout = setTimeout;
    const _handleDelay = self._handleDelay;
    self.touchableDelayTimeout = setTimeout(_handleDelay.bind(self, arg0), bound);
  } else {
    self._handleDelay(arg0);
  }
  if (self.touchableGetLongPressDelayMS < undefined) {
    const _Math2 = Math;
    bound1 = Math.max(self.touchableGetLongPressDelayMS(), 10);
  } else {
    bound1 = closure_14;
  }
  if (isNaN(bound1)) {
    bound1 = closure_14;
  }
  const _handleLongDelay = self._handleLongDelay;
  self.longPressDelayTimeout = setTimeout(_handleLongDelay.bind(self, arg0), bound1 + bound);

}, touchableHandleResponderRelease() {
  var arg0;

  this.pressInLocation = null;
  this._receiveSignal(closure_10.RESPONDER_RELEASE, arg0);

}, touchableHandleResponderTerminate() {
  var arg0;

  this.pressInLocation = null;
  this._receiveSignal(closure_10.RESPONDER_TERMINATED, arg0);

}, touchableHandleResponderMove() {
  var arg0;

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
      result.left = closure_13;
      result.right = closure_13;
      result.top = closure_13;
      result.bottom = closure_13;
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
    if (typeof closure_5 !== "function") {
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
        if (self._getDistanceBetweenPoints(first && first.pageX, first && first.pageY, self.pressInLocation.pageX, self.pressInLocation.pageY) > closure_15) {
          const result1 = self._cancelLongPressDelayTimeout();
        }
      }
      const tmp23 = (first && first.pageX) > positionOnActivate.left - tmp6 && (first && first.pageY) > positionOnActivate.top - tmp5 && (first && first.pageX) < positionOnActivate.left + dimensionsOnActivate.width + tmp4 && (first && first.pageY) < positionOnActivate.top + dimensionsOnActivate.height + sum3;
      if (tmp23) {
        const touchState = self.state.touchable.touchState;
        self._receiveSignal(closure_10.ENTER_PRESS_RECT, arg0);
        if (self.state.touchable.touchState >= closure_6.RESPONDER_INACTIVE_PRESS_IN) {
          if (touchState < closure_6.RESPONDER_INACTIVE_PRESS_IN) {
            const result2 = self._cancelLongPressDelayTimeout();
          }
        }
      } else {
        const result3 = self._cancelLongPressDelayTimeout();
        self._receiveSignal(closure_10.LEAVE_PRESS_RECT, arg0);
      }
    }
    if (tmp13) {
      nativeEvent = touches[0];
    }
    first = nativeEvent;
  }

}, touchableHandleFocus() { /* body not rendered: F4519 */ }, touchableHandleBlur() { /* body not rendered: F4520 */ }, _remeasureMetricsOnActivation() {

  let responderID;
  let self;
  try {
    self = this;
    responderID = this.state.touchable.responderID;
  } catch (e) {
    if (responderID <= null) {
      if (typeof responderID === "number") {
        const _default = closure_0.default;
        _default.measure(responderID, self._handleQueryLayout);
      } else {
        responderID.measure(self._handleQueryLayout);
      }
    }
  }

}, _handleQueryLayout() {
  var arg0, arg1, arg2, arg3, arg4, arg5;

  try {
  } catch (e) {
    if (!arg0) {
      const tmp6 = arg1;
    }
    const self = this;
    if (self.state.touchable.positionOnActivate) {
      const _default = closure_4.default;
      _default.release(self.state.touchable.positionOnActivate);
    }
    if (self.state.touchable.dimensionsOnActivate) {
      const _default2 = closure_3.default;
      _default2.release(self.state.touchable.dimensionsOnActivate);
    }
    const _default3 = closure_4.default;
    self.state.touchable.positionOnActivate = _default3.getPooled(arg4, arg5);
    const _default4 = closure_3.default;
    self.state.touchable.dimensionsOnActivate = _default4.getPooled(arg2, arg3);
  }

}, _handleDelay() {
  var arg0;

  this.touchableDelayTimeout = null;
  this._receiveSignal(closure_10.DELAY, arg0);

}, _handleLongDelay() {
  var arg0;

  const self = this;
  this.longPressDelayTimeout = null;
  const touchState = this.state.touchable.touchState;
  if (touchState >= closure_6.RESPONDER_ACTIVE_PRESS_IN) {
    self._receiveSignal(closure_10.LONG_PRESS_DETECTED, arg0);
  }

}, _receiveSignal() {
  var arg0, arg1;

  const self = this;
  const touchState = this.state.touchable.touchState;
  let tmp = closure_11[touchState];
  const responderID = this.state.touchable.responderID;
  if (tmp) {
    tmp = closure_11[touchState][arg0];
  }
  if (tmp) {
    if (tmp >= closure_6.ERROR) {
      const _HermesInternal2 = HermesInternal;
      const _Error2 = Error;
      let str9 = "<<host component>>`";
      if ("Touchable cannot transition from `" + touchState + "` to `" + arg0 + "` for responder `" + typeof self.state.touchable.responderID >= "number") {
        str9 = self.state.touchable.responderID;
      }
      const self4 = this;
      const self5 = this;
      const _Error21 = new _Error2(str9);
      throw _Error21;
    } else if (touchState < tmp) {
      const result = self._performSideEffectsForTransition(touchState, tmp, arg0, arg1);
      self.state.touchable.touchState = tmp;
    }
  } else {
    const _HermesInternal = HermesInternal;
    const _Error = Error;
    let str4 = "host component`";
    if ("Unrecognized signal `" + arg0 + "` or state `" + touchState + "` for Touchable responder `" + typeof self.state.touchable.responderID >= "number") {
      str4 = self.state.touchable.responderID;
    }
    const self2 = this;
    const self3 = this;
    const _Error1 = new _Error(str4);
    throw _Error1;
  }

}, _cancelLongPressDelayTimeout() { /* body not rendered: F4526 */ }, _isHighlight() {
  var arg0;

  return arg0 === closure_6.RESPONDER_ACTIVE_PRESS_IN || arg0 === closure_6.RESPONDER_ACTIVE_LONG_PRESS_IN;

}, _savePressInLocation() {
  var arg0;

  let changedTouches;
  let touches;
  let nativeEvent = arg0.nativeEvent;
  if (typeof closure_5 !== "function") {
    const merged = Object.assign();
  }
  ({ touches, changedTouches } = nativeEvent);
  let tmp = touches;
  if (tmp) {
    tmp = touches.length > 0;
  }
  let tmp2 = changedTouches;
  if (tmp2) {
    tmp2 = changedTouches.length > 0;
  }
  if (!tmp) {
    let first;
    if (tmp2) {
      first = changedTouches[0];
    }
    const self = this;
    const obj = { pageX: null, pageY: null, locationX: null, locationY: null };
    const tmp4 = first && first.pageX;
    const tmp5 = first && first.pageY;
    const tmp6 = first && first.locationX;
    const tmp7 = first && first.locationY;
    obj.pageX = tmp4;
    obj.pageY = tmp5;
    obj.locationX = tmp6;
    obj.locationY = tmp7;
    this.pressInLocation = obj;
  }
  if (tmp) {
    nativeEvent = touches[0];
  }
  first = nativeEvent;

}, _getDistanceBetweenPoints() { /* body not rendered: F4529 */ }, _performSideEffectsForTransition() {
  var arg0, arg1, arg2, arg3;

  const self = this;
  const _isHighlightResult = this._isHighlight(arg0);
  const _isHighlightResult1 = this._isHighlight(arg1);
  const tmp3 = closure_10;
  const tmp4 = arg2 === closure_10.RESPONDER_TERMINATED || arg2 === tmp3.RESPONDER_RELEASE;
  if (tmp4) {
    const result = self._cancelLongPressDelayTimeout();
  }
  const tmp6 = arg0 === closure_6.NOT_RESPONDER && arg1 === closure_6.RESPONDER_INACTIVE_PRESS_IN;
  const tmp7 = !closure_7[arg0] && closure_7[arg1];
  if (tmp6) {
    const result1 = self._remeasureMetricsOnActivation();
  }
  const tmp9 = closure_8;
  if (closure_8[arg0]) {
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
        let tmp15 = closure_9[arg0];
        const tmp26 = closure_9;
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
              const _default = closure_2.default;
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

}, _startHighlight() { /* body not rendered: F4531 */ }, _endHighlight() { /* body not rendered: F4532 */ }, withoutDefaultFocusAndBlur: {} };
  const obj23 = { NOT_RESPONDER: { DELAY: obj18.ERROR, RESPONDER_GRANT: obj18.RESPONDER_INACTIVE_PRESS_IN, RESPONDER_RELEASE: obj18.ERROR, RESPONDER_TERMINATED: obj18.ERROR, ENTER_PRESS_RECT: obj18.ERROR, LEAVE_PRESS_RECT: obj18.ERROR, LONG_PRESS_DETECTED: obj18.ERROR }, RESPONDER_INACTIVE_PRESS_IN: { DELAY: obj18.RESPONDER_ACTIVE_PRESS_IN, RESPONDER_GRANT: obj18.ERROR, RESPONDER_RELEASE: obj18.NOT_RESPONDER, RESPONDER_TERMINATED: obj18.NOT_RESPONDER, ENTER_PRESS_RECT: obj18.RESPONDER_INACTIVE_PRESS_IN, LEAVE_PRESS_RECT: obj18.RESPONDER_INACTIVE_PRESS_OUT, LONG_PRESS_DETECTED: obj18.ERROR }, RESPONDER_INACTIVE_PRESS_OUT: { DELAY: obj18.RESPONDER_ACTIVE_PRESS_OUT, RESPONDER_GRANT: obj18.ERROR, RESPONDER_RELEASE: obj18.NOT_RESPONDER, RESPONDER_TERMINATED: obj18.NOT_RESPONDER, ENTER_PRESS_RECT: obj18.RESPONDER_INACTIVE_PRESS_IN, LEAVE_PRESS_RECT: obj18.RESPONDER_INACTIVE_PRESS_OUT, LONG_PRESS_DETECTED: obj18.ERROR }, RESPONDER_ACTIVE_PRESS_IN: { DELAY: obj18.ERROR, RESPONDER_GRANT: obj18.ERROR, RESPONDER_RELEASE: obj18.NOT_RESPONDER, RESPONDER_TERMINATED: obj18.NOT_RESPONDER, ENTER_PRESS_RECT: obj18.RESPONDER_ACTIVE_PRESS_IN, LEAVE_PRESS_RECT: obj18.RESPONDER_ACTIVE_PRESS_OUT, LONG_PRESS_DETECTED: obj18.RESPONDER_ACTIVE_LONG_PRESS_IN }, RESPONDER_ACTIVE_PRESS_OUT: { DELAY: obj18.ERROR, RESPONDER_GRANT: obj18.ERROR, RESPONDER_RELEASE: obj18.NOT_RESPONDER, RESPONDER_TERMINATED: obj18.NOT_RESPONDER, ENTER_PRESS_RECT: obj18.RESPONDER_ACTIVE_PRESS_IN, LEAVE_PRESS_RECT: obj18.RESPONDER_ACTIVE_PRESS_OUT, LONG_PRESS_DETECTED: obj18.ERROR }, RESPONDER_ACTIVE_LONG_PRESS_IN: { DELAY: obj18.ERROR, RESPONDER_GRANT: obj18.ERROR, RESPONDER_RELEASE: obj18.NOT_RESPONDER, RESPONDER_TERMINATED: obj18.NOT_RESPONDER, ENTER_PRESS_RECT: obj18.RESPONDER_ACTIVE_LONG_PRESS_IN, LEAVE_PRESS_RECT: obj18.RESPONDER_ACTIVE_LONG_PRESS_OUT, LONG_PRESS_DETECTED: obj18.RESPONDER_ACTIVE_LONG_PRESS_IN }, RESPONDER_ACTIVE_LONG_PRESS_OUT: { DELAY: obj18.ERROR, RESPONDER_GRANT: obj18.ERROR, RESPONDER_RELEASE: obj18.NOT_RESPONDER, RESPONDER_TERMINATED: obj18.NOT_RESPONDER, ENTER_PRESS_RECT: obj18.RESPONDER_ACTIVE_LONG_PRESS_IN, LEAVE_PRESS_RECT: obj18.RESPONDER_ACTIVE_LONG_PRESS_OUT, LONG_PRESS_DETECTED: obj18.ERROR }, error: { DELAY: obj18.NOT_RESPONDER, RESPONDER_GRANT: obj18.RESPONDER_INACTIVE_PRESS_IN, RESPONDER_RELEASE: obj18.NOT_RESPONDER, RESPONDER_TERMINATED: obj18.NOT_RESPONDER, ENTER_PRESS_RECT: obj18.NOT_RESPONDER, LEAVE_PRESS_RECT: obj18.NOT_RESPONDER, LONG_PRESS_DETECTED: obj18.NOT_RESPONDER } };
  ({ touchableHandleFocus, touchableHandleBlur } = obj24);
  obj24.withoutDefaultFocusAndBlur = HermesBuiltin.arraySpread({}, obj24, Object.assign({ touchableHandleFocus: 0, touchableHandleBlur: 0 }));
  closure_16 = { Mixin: obj24, renderDebugView() { /* body not rendered: F4533 */ } };
}
