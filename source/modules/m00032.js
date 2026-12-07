module.exports = function f34(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(11);
  const _module1 = require(33);
  closure_0 = _module1;
  closure_2 = undefined;
  class Event {
    constructor(global, require) {
      merged = Object.assign({ _defaultPrevented: false });
      merged[closure_1_3] = [];
      merged[closure_1_4] = null;
      merged[closure_1_5] = closure_1_2.NONE;
      merged[closure_1_6] = false;
      merged[closure_1_7] = false;
      merged[closure_1_8] = false;
      merged[closure_1_9] = false;
      merged[closure_1_10] = null;
      if (arguments.length < 1) {
        tmp15 = globalThis;
        _TypeError3 = TypeError;
        self5 = this;
        str3 = "Failed to construct 'Event': 1 argument required, but only 0 present.";
        self6 = this;
        typeError = new TypeError("Failed to construct 'Event': 1 argument required, but only 0 present.");
        tmp17 = typeError;
        throw typeError;
      } else {
        tmp18 = require;
        if (require <= null) {
          if (typeof require !== "object") {
            if (typeof require !== "function") {
              tmp12 = globalThis;
              _TypeError2 = TypeError;
              self3 = this;
              str2 = "Failed to construct 'Event': The provided value is not of type 'EventInit'.";
              self4 = this;
              typeError1 = new TypeError("Failed to construct 'Event': The provided value is not of type 'EventInit'.");
              tmp14 = typeError1;
              throw typeError1;
            }
          }
        }
        tmp2 = global;
        tmp3 = globalThis;
        _String = String;
        merged._type = String(global);
        bubbles = undefined;
        _Boolean = Boolean;
        if (require != null) {
          bubbles = require.bubbles;
        }
        merged._bubbles = _Boolean(bubbles);
        cancelable = undefined;
        _Boolean2 = Boolean;
        if (require != null) {
          cancelable = require.cancelable;
        }
        merged._cancelable = _Boolean2(cancelable);
        composed = undefined;
        _Boolean3 = Boolean;
        if (require != null) {
          composed = require.composed;
        }
        merged._composed = _Boolean3(composed);
        rnIsDirect = undefined;
        _Boolean4 = Boolean;
        if (require != null) {
          rnIsDirect = require.rnIsDirect;
        }
        merged._rnIsDirect = _Boolean4(rnIsDirect);
        if (merged._rnIsDirect) {
          if (merged._bubbles) {
            _TypeError = TypeError;
            self = this;
            str = "Failed to construct 'Event': 'rnIsDirect' cannot be true when 'bubbles' is also true.";
            self2 = this;
            typeError2 = new TypeError("Failed to construct 'Event': 'rnIsDirect' cannot be true when 'bubbles' is also true.");
            tmp11 = typeError2;
            throw typeError2;
          }
        }
        nowResult = undefined;
        if (require != null) {
          tmp9 = closure_1_0;
          nowResult = require[closure_1_0.EVENT_INIT_TIMESTAMP_KEY];
        }
        if (nowResult >= undefined) {
          _performance = performance;
          nowResult = performance.now();
        }
        merged._timeStamp = nowResult;
        return merged;
      }
    }
    composedPath() {
      composedPath = closure_1_0.getComposedPath(this);
      return composedPath.slice();
    }
    preventDefault() {
      self = this;
      if (this._cancelable) {
        tmp = closure_1_0;
        if (closure_1_0.getInPassiveListenerFlag(self)) {
          tmp2 = globalThis;
          _console = console;
          _Error = Error;
          self2 = this;
          str = "Unable to preventDefault inside passive event listener invocation.";
          self3 = this;
          error = console.error;
          error1 = new Error("Unable to preventDefault inside passive event listener invocation.");
          tmp4 = error1;
          errorResult = error(error1);
          return;
        } else {
          flag = true;
          self._defaultPrevented = true;
          return;
        }
      } else {
        return;
      }
    }
    stopImmediatePropagation() {
      result = closure_1_0.setStopPropagationFlag(this, true);
      result1 = closure_1_0.setStopImmediatePropagationFlag(this, true);
      return;
    }
    stopPropagation() {
      result = closure_1_0.setStopPropagationFlag(this, true);
      return;
    }
  }
  const prototype = Event.prototype;
  closure_3 = _module1.COMPOSED_PATH_KEY;
  closure_4 = _module1.CURRENT_TARGET_KEY;
  closure_5 = _module1.EVENT_PHASE_KEY;
  closure_6 = _module1.IN_PASSIVE_LISTENER_FLAG_KEY;
  closure_7 = _module1.IS_TRUSTED_KEY;
  closure_8 = _module1.STOP_IMMEDIATE_PROPAGATION_FLAG_KEY;
  closure_9 = _module1.STOP_PROPAGATION_FLAG_KEY;
  closure_10 = _module1.TARGET_KEY;
  Object.defineProperty(prototype, "bubbles", { get: function bubbles() { /* body not rendered: F1484 */ }, set: undefined });
  Object.defineProperty(prototype, "cancelable", { get: function cancelable() { /* body not rendered: F1485 */ }, set: undefined });
  Object.defineProperty(prototype, "cancelBubble", { get: function cancelBubble() {

  return closure_0.getStopPropagationFlag(this);

}, set: undefined });
  Object.defineProperty(prototype, "cancelBubble", { get: undefined, set: function cancelBubble() {
  var arg0;

  const tmp = arg0;
  if (tmp) {
    const self = this;
    const result = closure_0.setStopPropagationFlag(this, true);
  }

} });
  Object.defineProperty(prototype, "composed", { get: function composed() { /* body not rendered: F1488 */ }, set: undefined });
  Object.defineProperty(prototype, "rnIsDirect", { get: function rnIsDirect() { /* body not rendered: F1489 */ }, set: undefined });
  Object.defineProperty(prototype, "currentTarget", { get: function currentTarget() {

  return closure_0.getCurrentTarget(this);

}, set: undefined });
  Object.defineProperty(prototype, "defaultPrevented", { get: function defaultPrevented() { /* body not rendered: F1491 */ }, set: undefined });
  Object.defineProperty(prototype, "eventPhase", { get: function eventPhase() {

  return closure_0.getEventPhase(this);

}, set: undefined });
  Object.defineProperty(prototype, "isTrusted", { get: function isTrusted() {

  return closure_0.getIsTrusted(this);

}, set: undefined });
  Object.defineProperty(prototype, "target", { get: function target() {

  return closure_0.getTarget(this);

}, set: undefined });
  Object.defineProperty(prototype, "timeStamp", { get: function timeStamp() { /* body not rendered: F1495 */ }, set: undefined });
  Object.defineProperty(prototype, "type", { get: function type() { /* body not rendered: F1496 */ }, set: undefined });
  closure_2 = Event;
  closure_1 = Event;
  Object.defineProperty(Event, "NONE", { enumerable: true, value: 0 });
  Object.defineProperty(Event.prototype, "NONE", { enumerable: true, value: 0 });
  Object.defineProperty(Event, "CAPTURING_PHASE", { enumerable: true, value: 1 });
  Object.defineProperty(Event.prototype, "CAPTURING_PHASE", { enumerable: true, value: 1 });
  Object.defineProperty(Event, "AT_TARGET", { enumerable: true, value: 2 });
  Object.defineProperty(Event.prototype, "AT_TARGET", { enumerable: true, value: 2 });
  Object.defineProperty(Event, "BUBBLING_PHASE", { enumerable: true, value: 3 });
  Object.defineProperty(Event.prototype, "BUBBLING_PHASE", { enumerable: true, value: 3 });
  _module.setPlatformObject(Event);
}
