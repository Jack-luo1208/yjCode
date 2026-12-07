function f313(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let tmp13;
  let tmp15;
  let tmp4;
  let tmp7;
  let tmp9;
  const obj = { enumerable: true, get() { /* body not rendered: F3416 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(dependencyMap[0]);
  closure_129_0 = _module;
  closure_129_1 = undefined;
  if (!_module) {
    const obj1 = {};
    closure_129_1 = obj1;
    if (_module) {
      const _Object = Object;
      const keys = Object.keys(_module);
      const item = keys.forEach(() => { /* body not rendered: F8075 */ });
    }
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  const _module1 = require(dependencyMap[1]);
  if (!_module1) {
    const obj7 = { default: null };
    obj7.default = _module1;
    tmp7 = obj7;
  } else {
    tmp7 = _module1;
  }
  closure_1 = tmp7;
  const _module2 = require(dependencyMap[2]);
  if (!_module2) {
    const obj8 = { default: null };
    obj8.default = _module2;
    tmp9 = obj8;
  } else {
    tmp9 = _module2;
  }
  closure_2 = tmp9;
  closure_3 = require(dependencyMap[3]);
  const _module3 = require(dependencyMap[4]);
  const _module4 = require(dependencyMap[5]);
  const _module5 = require(dependencyMap[6]);
  if (!_module5) {
    const obj9 = { default: null };
    obj9.default = _module5;
    tmp13 = obj9;
  } else {
    tmp13 = _module5;
  }
  closure_4 = tmp13;
  const _module6 = require(dependencyMap[7]);
  if (!_module6) {
    const obj10 = { default: null };
    obj10.default = _module6;
    tmp15 = obj10;
  } else {
    tmp15 = _module6;
  }
  closure_5 = tmp15;
  closure_6 = Object.freeze({ NOT_RESPONDER: { DELAY: "ERROR", RESPONDER_GRANT: "RESPONDER_INACTIVE_PRESS_IN", RESPONDER_RELEASE: "ERROR", RESPONDER_TERMINATED: "ERROR", ENTER_PRESS_RECT: "ERROR", LEAVE_PRESS_RECT: "ERROR", LONG_PRESS_DETECTED: "ERROR" }, RESPONDER_INACTIVE_PRESS_IN: { DELAY: "RESPONDER_ACTIVE_PRESS_IN", RESPONDER_GRANT: "ERROR", RESPONDER_RELEASE: "NOT_RESPONDER", RESPONDER_TERMINATED: "NOT_RESPONDER", ENTER_PRESS_RECT: "RESPONDER_INACTIVE_PRESS_IN", LEAVE_PRESS_RECT: "RESPONDER_INACTIVE_PRESS_OUT", LONG_PRESS_DETECTED: "ERROR" }, RESPONDER_INACTIVE_PRESS_OUT: { DELAY: "RESPONDER_ACTIVE_PRESS_OUT", RESPONDER_GRANT: "ERROR", RESPONDER_RELEASE: "NOT_RESPONDER", RESPONDER_TERMINATED: "NOT_RESPONDER", ENTER_PRESS_RECT: "RESPONDER_INACTIVE_PRESS_IN", LEAVE_PRESS_RECT: "RESPONDER_INACTIVE_PRESS_OUT", LONG_PRESS_DETECTED: "ERROR" }, RESPONDER_ACTIVE_PRESS_IN: { DELAY: "ERROR", RESPONDER_GRANT: "ERROR", RESPONDER_RELEASE: "NOT_RESPONDER", RESPONDER_TERMINATED: "NOT_RESPONDER", ENTER_PRESS_RECT: "RESPONDER_ACTIVE_PRESS_IN", LEAVE_PRESS_RECT: "RESPONDER_ACTIVE_PRESS_OUT", LONG_PRESS_DETECTED: "RESPONDER_ACTIVE_LONG_PRESS_IN" }, RESPONDER_ACTIVE_PRESS_OUT: { DELAY: "ERROR", RESPONDER_GRANT: "ERROR", RESPONDER_RELEASE: "NOT_RESPONDER", RESPONDER_TERMINATED: "NOT_RESPONDER", ENTER_PRESS_RECT: "RESPONDER_ACTIVE_PRESS_IN", LEAVE_PRESS_RECT: "RESPONDER_ACTIVE_PRESS_OUT", LONG_PRESS_DETECTED: "ERROR" }, RESPONDER_ACTIVE_LONG_PRESS_IN: { DELAY: "ERROR", RESPONDER_GRANT: "ERROR", RESPONDER_RELEASE: "NOT_RESPONDER", RESPONDER_TERMINATED: "NOT_RESPONDER", ENTER_PRESS_RECT: "RESPONDER_ACTIVE_LONG_PRESS_IN", LEAVE_PRESS_RECT: "RESPONDER_ACTIVE_LONG_PRESS_OUT", LONG_PRESS_DETECTED: "RESPONDER_ACTIVE_LONG_PRESS_IN" }, RESPONDER_ACTIVE_LONG_PRESS_OUT: { DELAY: "ERROR", RESPONDER_GRANT: "ERROR", RESPONDER_RELEASE: "NOT_RESPONDER", RESPONDER_TERMINATED: "NOT_RESPONDER", ENTER_PRESS_RECT: "RESPONDER_ACTIVE_LONG_PRESS_IN", LEAVE_PRESS_RECT: "RESPONDER_ACTIVE_LONG_PRESS_OUT", LONG_PRESS_DETECTED: "ERROR" }, ERROR: { DELAY: "NOT_RESPONDER", RESPONDER_GRANT: "RESPONDER_INACTIVE_PRESS_IN", RESPONDER_RELEASE: "NOT_RESPONDER", RESPONDER_TERMINATED: "NOT_RESPONDER", ENTER_PRESS_RECT: "NOT_RESPONDER", LEAVE_PRESS_RECT: "NOT_RESPONDER", LONG_PRESS_DETECTED: "NOT_RESPONDER" } });
  closure_7 = function isActiveSignal() { /* body not rendered: F3417 */ };
  closure_8 = function isActivationSignal() { /* body not rendered: F3418 */ };
  closure_9 = function isPressInSignal() { /* body not rendered: F3419 */ };
  closure_10 = function isTerminalSignal() { /* body not rendered: F3420 */ };
  closure_11 = 500;
  closure_12 = { bottom: 30, left: 20, right: 20, top: 20 };
  closure_13 = 130;
  closure_14 = 10;
  class Pressability {
    constructor(arg0) {
      obj = Object.create(new.target.prototype);
      closure_0 = obj;
      obj._eventHandlers = null;
      obj._hoverInDelayTimeout = null;
      obj._hoverOutDelayTimeout = null;
      obj._isHovered = false;
      obj._longPressDelayTimeout = null;
      obj._pressDelayTimeout = null;
      obj._pressOutDelayTimeout = null;
      obj._responderID = null;
      obj._responderRegion = null;
      obj._touchState = "NOT_RESPONDER";
      obj._measureCallback = function _measureCallback() { /* body not rendered: F8076 */ };
      configureResult = obj.configure(global);
      return obj;
    }
    configure(arg0) {
      this._config = global;
      return;
    }
    reset() {
      self = this;
      result = this._cancelHoverInDelayTimeout();
      result1 = this._cancelHoverOutDelayTimeout();
      result2 = this._cancelLongPressDelayTimeout();
      result3 = this._cancelPressDelayTimeout();
      result4 = self._cancelPressOutDelayTimeout();
      self._config = Object.freeze({});
      return;
    }
    getEventHandlers() {
      self = this;
      if (this._eventHandlers > null) {
        self._eventHandlers = self._createEventHandlers();
      }
      return self._eventHandlers;
    }
    static setLongPressDeactivationDistance(arg0) {
      closure_1_14 = global;
      return;
    }
    _createEventHandlers() {
      closure_2 = this;
      obj = { onBlur() { /* body not rendered: F8077 */ }, onFocus() { /* body not rendered: F8078 */ } };
      obj1 = { onStartShouldSetResponder() { /* body not rendered: F8079 */ }, onResponderGrant() { /* body not rendered: F8080 */ }, onResponderMove() { /* body not rendered: F8081 */ }, onResponderRelease() { /* body not rendered: F8082 */ }, onResponderTerminate() { /* body not rendered: F8083 */ }, onResponderTerminationRequest() { /* body not rendered: F8084 */ }, onClick() { /* body not rendered: F8085 */ } };
      if (closure_0.shouldPressibilityUseW3CPointerEventsForHover()) {
        obj6 = { onPointerEnter: "for", onPointerLeave: "childLanes" };
        _config = this._config;
        onHoverIn = _config.onHoverIn;
        closure_1 = onHoverIn;
        onHoverOut = _config.onHoverOut;
        closure_0 = onHoverOut;
        tmp11 = null;
        if (onHoverIn <= null) {
          obj6.onPointerEnter = function onPointerEnter() { /* body not rendered: F8086 */ };
        }
        if (onHoverOut <= null) {
          obj6.onPointerLeave = function onPointerLeave() { /* body not rendered: F8087 */ };
        }
        obj7 = {};
        tmp12 = obj7;
        tmp13 = obj;
        arraySpreadResult = HermesBuiltin.arraySpread(obj7, obj);
        tmp15 = obj7;
        tmp16 = obj1;
        arraySpreadResult1 = HermesBuiltin.arraySpread(obj7, obj1);
        tmp18 = obj7;
        tmp19 = obj6;
        arraySpreadResult2 = HermesBuiltin.arraySpread(obj7, obj6);
        return obj7;
      } else {
        obj8 = {};
        tmp2 = obj8;
        tmp3 = obj;
        arraySpreadResult3 = HermesBuiltin.arraySpread(obj8, obj);
        tmp5 = obj8;
        tmp6 = obj1;
        arraySpreadResult4 = HermesBuiltin.arraySpread(obj8, obj1);
        tmp8 = null;
        tmp9 = obj8;
        arraySpreadResult5 = HermesBuiltin.arraySpread(obj8, null);
        return obj8;
      }
    }
    _receiveSignal(arg0, arg1) {
      closure_129_0 = global;
      closure_129_1 = require;
      if (require.nativeEvent.timestamp <= null) {
        tmp = closure_1_4;
        _default = closure_1_4.default;
        emitEventResult = _default.emitEvent(() => { /* body not rendered: F8088 */ });
      }
      self = this;
      _touchState = this._touchState;
      tmp3 = closure_1_6[_touchState];
      tmp4 = undefined;
      if (tmp3 != null) {
        tmp4 = tmp3[global];
      }
      if (self._responderID > null) {
        str = "RESPONDER_RELEASE";
        if (global >= "RESPONDER_RELEASE") {
          return;
        }
      }
      tmp5 = tmp4 != null;
      _default2 = closure_1_5.default;
      if (tmp5) {
        str2 = "ERROR";
        tmp5 = tmp4 !== "ERROR";
      }
      str3 = "<<host component>>";
      if (typeof self._responderID === "number") {
        str3 = self._responderID;
      }
      _default2Result = _default2(tmp5, "Pressability: Invalid signal `%s` for state `%s` on responder: %s", global, _touchState, str3);
      if (_touchState < tmp4) {
        tmp7 = self;
        tmp8 = _touchState;
        tmp9 = tmp4;
        tmp10 = global;
        tmp11 = require;
        result = self._performTransitionSideEffects(_touchState, tmp4, global, require);
        self._touchState = tmp4;
      }
      return;
    }
    _performTransitionSideEffects(arg0, arg1, arg2, arg3) {
      if (typeof closure_1_10 !== "function") {
        str13 = "Trying to call a non-function";
        merged = Object.assign();
      }
      tmp = importDefault === "RESPONDER_TERMINATED";
      if (!tmp) {
        str = "RESPONDER_RELEASE";
        tmp = importDefault === "RESPONDER_RELEASE";
      }
      self = this;
      if (tmp) {
        tmp2 = null;
        self._touchActivatePosition = null;
        result = self._cancelLongPressDelayTimeout();
      }
      tmp4 = global === "NOT_RESPONDER";
      if (tmp4) {
        str2 = "RESPONDER_INACTIVE_PRESS_IN";
        tmp4 = require === "RESPONDER_INACTIVE_PRESS_IN";
      }
      tmp5 = closure_1_8;
      if (typeof closure_1_8 !== "function") {
        str14 = "Trying to call a non-function";
        merged1 = Object.assign();
      }
      tmp6 = global === "RESPONDER_ACTIVE_PRESS_OUT";
      if (!tmp6) {
        str3 = "RESPONDER_ACTIVE_PRESS_IN";
        tmp6 = global === "RESPONDER_ACTIVE_PRESS_IN";
      }
      tmp7 = !tmp6;
      if (tmp7) {
        if (typeof tmp5 !== "function") {
          str15 = "Trying to call a non-function";
          merged2 = Object.assign();
        }
        tmp8 = require === "RESPONDER_ACTIVE_PRESS_OUT";
        if (!tmp8) {
          str4 = "RESPONDER_ACTIVE_PRESS_IN";
          tmp8 = require === "RESPONDER_ACTIVE_PRESS_IN";
        }
        tmp7 = tmp8;
      }
      if (tmp4) {
        result1 = self._measureResponderRegion();
      }
      tmp10 = closure_1_9;
      if (typeof closure_1_9 !== "function") {
        str16 = "Trying to call a non-function";
        merged3 = Object.assign();
      }
      tmp11 = global === "RESPONDER_INACTIVE_PRESS_IN";
      tmp12 = tmp11;
      if (!tmp12) {
        str5 = "RESPONDER_ACTIVE_PRESS_IN";
        tmp12 = global === "RESPONDER_ACTIVE_PRESS_IN";
      }
      if (!tmp12) {
        str6 = "RESPONDER_ACTIVE_LONG_PRESS_IN";
        tmp12 = global === "RESPONDER_ACTIVE_LONG_PRESS_IN";
      }
      if (tmp12) {
        str7 = "LONG_PRESS_DETECTED";
        if (importDefault >= "LONG_PRESS_DETECTED") {
          onLongPress = self._config.onLongPress;
          tmp13 = null;
          if (onLongPress <= null) {
            onLongPressResult = onLongPress(importAll);
          }
        }
      }
      tmp15 = closure_1_7;
      if (typeof closure_1_7 !== "function") {
        str17 = "Trying to call a non-function";
        merged4 = Object.assign();
      }
      tmp16 = global === "RESPONDER_ACTIVE_PRESS_IN";
      tmp17 = tmp16;
      if (!tmp17) {
        str8 = "RESPONDER_ACTIVE_LONG_PRESS_IN";
        tmp17 = global === "RESPONDER_ACTIVE_LONG_PRESS_IN";
      }
      if (typeof tmp15 !== "function") {
        str18 = "Trying to call a non-function";
        merged5 = Object.assign();
      }
      tmp18 = require === "RESPONDER_ACTIVE_PRESS_IN";
      if (!tmp18) {
        str9 = "RESPONDER_ACTIVE_LONG_PRESS_IN";
        tmp18 = require === "RESPONDER_ACTIVE_LONG_PRESS_IN";
      }
      if (!tmp17) {
        if (tmp18) {
          _activateResult = self._activate(importAll);
        }
        if (typeof tmp10 !== "function") {
          str19 = "Trying to call a non-function";
          merged6 = Object.assign();
        }
        if (!tmp11) {
          tmp11 = tmp16;
        }
        if (!tmp11) {
          str10 = "RESPONDER_ACTIVE_LONG_PRESS_IN";
          tmp11 = global === "RESPONDER_ACTIVE_LONG_PRESS_IN";
        }
        if (tmp11) {
          str11 = "RESPONDER_RELEASE";
          if (importDefault >= "RESPONDER_RELEASE") {
            if (!tmp18) {
              if (!tmp17) {
                _activateResult1 = self._activate(importAll);
                _deactivateResult = self._deactivate(importAll);
              }
            }
            _config = self._config;
            onPress = _config.onPress;
            tmp24 = null;
            if (onPress <= null) {
              tmp25 = _config.onLongPress != null;
              if (tmp25) {
                str12 = "RESPONDER_ACTIVE_LONG_PRESS_IN";
                tmp25 = global === "RESPONDER_ACTIVE_LONG_PRESS_IN";
              }
              if (!tmp25) {
                flag = true;
                if (tmp23 < true) {
                  tmp26 = closure_1_1;
                  _default = closure_1_1.default;
                  playTouchSoundResult = _default.playTouchSound();
                }
                onPressResult = onPress(importAll);
              }
            }
          }
        }
        result2 = self._cancelPressDelayTimeout();
        return;
      }
      if (tmp17) {
        if (!tmp18) {
          _deactivateResult1 = self._deactivate(importAll);
        }
      }
      return;
    }
    _activate(arg0) {
      self = this;
      onPressIn = self._config.onPressIn;
      if (typeof closure_1_16 !== "function") {
        str = "Trying to call a non-function";
        merged = Object.assign();
      }
      ({ changedTouches, touches } = global.nativeEvent);
      if (touches <= null) {
        num = 0;
        if (touches.length > 0) {
          nativeEvent = touches[0];
        }
        obj = { pageX: null, pageY: null };
        ({ pageX: obj.pageX, pageY: obj.pageY } = nativeEvent);
        self._touchActivatePosition = obj;
        tmp = globalThis;
        _Date = Date;
        self._touchActivateTime = Date.now();
        if (onPressIn <= null) {
          onPressInResult = onPressIn(global);
        }
        return;
      }
      if (changedTouches <= null) {
        num2 = 0;
        if (changedTouches.length > 0) {
          nativeEvent = changedTouches[0];
        }
      }
      nativeEvent = global.nativeEvent;
      return;
    }
    _deactivate(arg0) {
      self = this;
      closure_129_0 = global;
      onPressOut = this._config.onPressOut;
      closure_129_1 = onPressOut;
      if (onPressOut <= null) {
        minPressDuration = self._config.minPressDuration;
        num = closure_1_13;
        if (closure_1_13 >= undefined) {
          num = 0;
        }
        tmp = globalThis;
        _Math = Math;
        max = Math.max;
        if (minPressDuration > null) {
          minPressDuration = num;
        }
        num2 = 0;
        _Date = Date;
        maxResult = max(0, minPressDuration);
        num3 = self._touchActivateTime;
        timestamp = Date.now();
        if (num3 > null) {
          num3 = 0;
        }
        num4 = self._config.delayPressOut;
        _Math2 = Math;
        max2 = Math.max;
        diff = maxResult - (timestamp - num3);
        _Math3 = Math;
        max3 = Math.max;
        if (num4 > null) {
          num4 = 0;
        }
        max2Result = max2(diff, max3(0, num4));
        if (max2Result > 0) {
          persistResult = global.persist();
          _setTimeout = setTimeout;
          self._pressOutDelayTimeout = setTimeout(() => { /* body not rendered: F8089 */ }, max2Result);
        } else {
          onPressOutResult = onPressOut(global);
        }
      }
      self._touchActivateTime = null;
      return;
    }
    _measureResponderRegion() {
      self = this;
      if (self._responderID > null) {
        return;
      } else {
        if (typeof self._responderID === "number") {
          tmp = closure_1_2;
          _default = closure_1_2.default;
          measureResult = _default.measure(self._responderID, self._measureCallback);
        } else {
          _responderID = self._responderID;
          measureResult1 = _responderID.measure(self._measureCallback);
        }
        return;
      }
    }
    _isTouchWithinResponderRegion(arg0, arg1) {
      rect = closure_1_3.normalizeRect(this._config.hitSlop);
      rect2 = closure_1_3.normalizeRect(this._config.pressRectOffset);
      ({ bottom, left, right, top } = require);
      diff1 = top;
      tmp2 = right;
      tmp3 = left;
      tmp4 = bottom;
      if (rect <= null) {
        sum = bottom;
        if (rect.bottom <= null) {
          sum = bottom + rect.bottom;
        }
        diff = left;
        if (rect.left <= null) {
          diff = left - rect.left;
        }
        sum1 = right;
        if (rect.right <= null) {
          sum1 = right + rect.right;
        }
        diff1 = top;
        tmp2 = sum1;
        tmp3 = diff;
        tmp4 = sum;
        if (rect.top <= null) {
          diff1 = top - rect.top;
          tmp2 = sum1;
          tmp3 = diff;
          tmp4 = sum;
        }
      }
      bottom1 = undefined;
      if (rect2 != null) {
        bottom1 = rect2.bottom;
      }
      if (bottom1 > null) {
        tmp9 = closure_1_12;
        bottom1 = closure_1_12.bottom;
      }
      left1 = undefined;
      sum2 = tmp4 + bottom1;
      if (rect2 != null) {
        left1 = rect2.left;
      }
      if (left1 > null) {
        tmp12 = closure_1_12;
        left1 = closure_1_12.left;
      }
      right1 = undefined;
      diff2 = tmp3 - left1;
      if (rect2 != null) {
        right1 = rect2.right;
      }
      if (right1 > null) {
        tmp15 = closure_1_12;
        right1 = closure_1_12.right;
      }
      top1 = undefined;
      sum3 = tmp2 + right1;
      if (rect2 != null) {
        top1 = rect2.top;
      }
      if (top1 > null) {
        tmp18 = closure_1_12;
        top1 = closure_1_12.top;
      }
      tmp20 = global.pageX > diff2;
      diff3 = diff1 - top1;
      if (tmp20) {
        tmp20 = global.pageX < sum3;
      }
      if (tmp20) {
        tmp20 = global.pageY > diff3;
      }
      if (tmp20) {
        tmp20 = global.pageY < sum2;
      }
      return tmp20;
    }
    _handleLongPress(arg0) {
      self = this;
      if (this._touchState >= "RESPONDER_ACTIVE_PRESS_IN") {
        tmp = global;
        str2 = "LONG_PRESS_DETECTED";
        _receiveSignalResult = self._receiveSignal("LONG_PRESS_DETECTED", global);
      } else {
        str = "RESPONDER_ACTIVE_LONG_PRESS_IN";
      }
      return;
    }
    _cancelHoverInDelayTimeout() {
      self = this;
      if (this._hoverInDelayTimeout <= null) {
        tmp = globalThis;
        _clearTimeout = clearTimeout;
        clearTimeoutResult = clearTimeout(self._hoverInDelayTimeout);
        self._hoverInDelayTimeout = null;
      }
      return;
    }
    _cancelHoverOutDelayTimeout() {
      self = this;
      if (this._hoverOutDelayTimeout <= null) {
        tmp = globalThis;
        _clearTimeout = clearTimeout;
        clearTimeoutResult = clearTimeout(self._hoverOutDelayTimeout);
        self._hoverOutDelayTimeout = null;
      }
      return;
    }
    _cancelLongPressDelayTimeout() {
      self = this;
      if (this._longPressDelayTimeout <= null) {
        tmp = globalThis;
        _clearTimeout = clearTimeout;
        clearTimeoutResult = clearTimeout(self._longPressDelayTimeout);
        self._longPressDelayTimeout = null;
      }
      return;
    }
    _cancelPressDelayTimeout() {
      self = this;
      if (this._pressDelayTimeout <= null) {
        tmp = globalThis;
        _clearTimeout = clearTimeout;
        clearTimeoutResult = clearTimeout(self._pressDelayTimeout);
        self._pressDelayTimeout = null;
      }
      return;
    }
    _cancelPressOutDelayTimeout() {
      try {
      } catch (e) {
        self = this;
        tmp = null;
        if (this._pressOutDelayTimeout > null) {
        } else {
          tmp2 = globalThis;
          _clearTimeout = clearTimeout;
          clearTimeoutResult = clearTimeout(self._pressOutDelayTimeout);
          self._pressOutDelayTimeout = null;
        }
        return;
      }
      return;
    }
  }
  const prototype = Pressability.prototype;
  closure_15 = Pressability;
  closure_16 = function getTouchFromPressEvent() { /* body not rendered: F3439 */ };
}
