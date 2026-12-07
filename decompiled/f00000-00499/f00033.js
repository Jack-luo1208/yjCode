function f33(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let tmp4;
  let tmp7;
  closure_0 = global;
  closure_6 = function dispatch() { /* body not rendered: F1467 */ };
  closure_7 = function getEventPath() { /* body not rendered: F1468 */ };
  closure_8 = function invoke() { /* body not rendered: F1469 */ };
  closure_9 = function invokeListeners() { /* body not rendered: F1470 */ };
  closure_12 = function getListenersForPhase() { /* body not rendered: F1471 */ };
  closure_14 = function setEventDispatchFlag() { /* body not rendered: F1472 */ };
  closure_15 = function handleListenerError() { /* body not rendered: F1473 */ };
  const obj = { enumerable: true, get() { /* body not rendered: F1474 */ } };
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
      const item = keys.forEach(function() { /* body not rendered: F7709 */ });
    }
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_1 = tmp4;
  const _module1 = require(dependencyMap[1]);
  const _module2 = require(dependencyMap[2]);
  if (!_module2) {
    const obj5 = { default: null };
    obj5.default = _module2;
    tmp7 = obj5;
  } else {
    tmp7 = _module2;
  }
  closure_2 = tmp7;
  closure_3 = require(dependencyMap[3]);
  const _module3 = require(dependencyMap[4]);
  closure_4 = _module3;
  class EventTarget {
    addEventListener(arg0, arg1) {
      closure_129_0 = require;
      obj = importDefault;
      if (obj >= undefined) {
        obj = {};
      }
      closure_129_1 = undefined;
      closure_129_2 = undefined;
      if (arguments.length < 2) {
        tmp26 = globalThis;
        _TypeError3 = TypeError;
        _HermesInternal2 = HermesInternal;
        str6 = " present.";
        str7 = "Failed to execute 'addEventListener' on 'EventTarget': 2 arguments required, but only ";
        self10 = this;
        self11 = this;
        typeError = new TypeError("Failed to execute 'addEventListener' on 'EventTarget': 2 arguments required, but only " + arguments.length + " present.");
        tmp28 = typeError;
        throw typeError;
      } else {
        tmp29 = null;
        if (require > null) {
          return;
        } else {
          if (typeof require !== "function") {
            if (typeof require !== "object") {
              tmp23 = globalThis;
              _TypeError2 = TypeError;
              _HermesInternal = HermesInternal;
              str3 = "' on 'EventTarget': parameter 2 is not of type 'Object'.";
              str4 = "addEventListener";
              str5 = "Failed to execute '";
              self8 = this;
              self9 = this;
              typeError1 = new TypeError("Failed to execute '" + "addEventListener" + "' on 'EventTarget': parameter 2 is not of type 'Object'.");
              tmp25 = typeError1;
              throw typeError1;
            }
          }
          tmp = global;
          tmp2 = globalThis;
          _String = String;
          StringResult = String(global);
          if (obj <= null) {
            if (typeof obj !== "object") {
              aborted = undefined;
              if (tmp5 != null) {
                aborted = tmp5.aborted;
              }
              if (aborted) {
                return;
              } else {
                self3 = this;
                if (BooleanResult2) {
                  tmp12 = closure_1_10;
                  obj2 = self3[closure_1_10];
                } else {
                  tmp11 = closure_1_11;
                  obj2 = self3[closure_1_11];
                }
                value = undefined;
                if (obj2 != null) {
                  value = obj2.get(StringResult);
                }
                if (value > null) {
                  obj3 = obj2;
                  if (obj2 > null) {
                    _Map = Map;
                    self4 = this;
                    self5 = this;
                    map = new Map();
                    tmp15 = map;
                    if (BooleanResult2) {
                      tmp17 = closure_1_10;
                      self3[closure_1_10] = map;
                      obj3 = map;
                    } else {
                      tmp16 = closure_1_11;
                      self3[closure_1_11] = map;
                      obj3 = map;
                    }
                  }
                  _Map2 = Map;
                  self6 = this;
                  self7 = this;
                  map1 = new Map();
                  tmp19 = map1;
                  result = obj3.set(StringResult, map1);
                  value = map1;
                } else if (value.has(require)) {
                  return;
                }
                obj1 = { callback: null, passive: null, once: null, removed: false };
                obj1.callback = require;
                obj1.passive = flag2;
                obj1.once = flag;
                closure_129_1 = obj1;
                result1 = value.set(require, obj1);
                closure_129_2 = value;
                if (tmp5 <= null) {
                  str2 = "abort";
                  listener = tmp5.addEventListener("abort", function() { /* body not rendered: F7711 */ }, { once: true });
                }
                return;
              }
            }
            _Boolean2 = Boolean;
            BooleanResult = Boolean(obj.capture);
            flag3 = false;
            if (obj.passive != null) {
              _Boolean3 = Boolean;
              flag3 = Boolean(obj.passive);
            }
            _Boolean4 = Boolean;
            BooleanResult1 = Boolean(obj.once);
            signal = obj.signal;
            tmp5 = signal;
            flag = BooleanResult1;
            flag2 = flag3;
            BooleanResult2 = BooleanResult;
            if (signal < undefined) {
              _AbortSignal = AbortSignal;
              tmp5 = signal;
              flag = BooleanResult1;
              flag2 = flag3;
              BooleanResult2 = BooleanResult;
              if (!(signal instanceof AbortSignal)) {
                _TypeError = TypeError;
                self = this;
                str = "Failed to execute 'addEventListener' on 'EventTarget': Failed to read the 'signal' property from 'AddEventListenerOptions': Failed to convert value to 'AbortSignal'.";
                self2 = this;
                typeError2 = new TypeError("Failed to execute 'addEventListener' on 'EventTarget': Failed to read the 'signal' property from 'AddEventListenerOptions': Failed to convert value to 'AbortSignal'.");
                tmp9 = typeError2;
                throw typeError2;
              }
            }
          }
          _Boolean = Boolean;
          BooleanResult2 = Boolean(obj);
          flag = false;
          tmp5 = null;
          flag2 = false;
        }
      }
      return;
    }
    removeEventListener(arg0, arg1) {
      obj = importDefault;
      if (importDefault >= undefined) {
        obj = {};
      }
      if (arguments.length < 2) {
        tmp13 = globalThis;
        _TypeError2 = TypeError;
        _HermesInternal2 = HermesInternal;
        str4 = " present.";
        str5 = "Failed to execute 'removeEventListener' on 'EventTarget': 2 arguments required, but only ";
        self4 = this;
        self5 = this;
        typeError = new TypeError("Failed to execute 'removeEventListener' on 'EventTarget': 2 arguments required, but only " + arguments.length + " present.");
        tmp15 = typeError;
        throw typeError;
      } else {
        tmp16 = require;
        tmp17 = null;
        if (require > null) {
          return;
        } else {
          if (typeof require !== "function") {
            if (typeof require !== "object") {
              tmp10 = globalThis;
              _TypeError = TypeError;
              _HermesInternal = HermesInternal;
              str = "' on 'EventTarget': parameter 2 is not of type 'Object'.";
              str2 = "removeEventListener";
              str3 = "Failed to execute '";
              self2 = this;
              self3 = this;
              typeError1 = new TypeError("Failed to execute '" + "removeEventListener" + "' on 'EventTarget': parameter 2 is not of type 'Object'.");
              tmp12 = typeError1;
              throw typeError1;
            }
          }
          tmp = global;
          tmp2 = globalThis;
          _String = String;
          BooleanResult = obj;
          StringResult = String(global);
          if (typeof obj !== "boolean") {
            _Boolean = Boolean;
            BooleanResult = Boolean(obj.capture);
          }
          self = this;
          if (BooleanResult) {
            tmp6 = closure_1_10;
            obj2 = self[closure_1_10];
          } else {
            tmp5 = closure_1_11;
            obj2 = self[closure_1_11];
          }
          value = undefined;
          if (obj2 != null) {
            value = obj2.get(StringResult);
          }
          if (value > null) {
            return;
          } else {
            value1 = value.get(require);
            if (value1 <= null) {
              flag = true;
              value1.removed = true;
              deleteResult = value.delete(require);
            }
            return;
          }
        }
      }
    }
    dispatchEvent(arg0) {
      if (global instanceof closure_1_2.default) {
        tmp4 = closure_1_13;
        if (global[closure_1_13]) {
          tmp9 = globalThis;
          _Error = Error;
          self4 = this;
          str2 = "Failed to execute 'dispatchEvent' on 'EventTarget': The event is already being dispatched.";
          self5 = this;
          error = new Error("Failed to execute 'dispatchEvent' on 'EventTarget': The event is already being dispatched.");
          tmp11 = error;
          throw error;
        } else {
          self3 = this;
          tmp5 = closure_1_3;
          flag = false;
          setIsTrustedResult = closure_1_3.setIsTrusted(global, false);
          tmp7 = closure_1_6;
          num = 0;
          tmp8 = closure_1_6(this, global, false);
          return !global.defaultPrevented;
        }
      } else {
        tmp = globalThis;
        _TypeError = TypeError;
        self = this;
        str = "Failed to execute 'dispatchEvent' on 'EventTarget': parameter 1 is not of type 'Event'.";
        self2 = this;
        typeError = new TypeError("Failed to execute 'dispatchEvent' on 'EventTarget': parameter 1 is not of type 'Event'.");
        tmp3 = typeError;
        throw typeError;
      }
    }
  }
  const prototype = EventTarget.prototype;
  const EVENT_TARGET_GET_DECLARATIVE_LISTENER_KEY = _module3.EVENT_TARGET_GET_DECLARATIVE_LISTENER_KEY;
  const fn = function() { /* body not rendered: F1479 */ };
  HermesBuiltin.spawnAsync(EVENT_TARGET_GET_DECLARATIVE_LISTENER_KEY, 0);
  prototype[EVENT_TARGET_GET_DECLARATIVE_LISTENER_KEY] = fn;
  const EVENT_TARGET_GET_THE_PARENT_KEY = _module3.EVENT_TARGET_GET_THE_PARENT_KEY;
  const fn2 = () => { /* body not rendered: F1480 */ };
  HermesBuiltin.spawnAsync(EVENT_TARGET_GET_THE_PARENT_KEY, 0);
  prototype[EVENT_TARGET_GET_THE_PARENT_KEY] = fn2;
  const INTERNAL_DISPATCH_METHOD_KEY = _module3.INTERNAL_DISPATCH_METHOD_KEY;
  const fn3 = function() { /* body not rendered: F1481 */ };
  HermesBuiltin.spawnAsync(INTERNAL_DISPATCH_METHOD_KEY, 0);
  prototype[INTERNAL_DISPATCH_METHOD_KEY] = fn3;
  closure_5 = EventTarget;
  Object.defineProperties(EventTarget.prototype, { addEventListener: { enumerable: true }, removeEventListener: { enumerable: true }, dispatchEvent: { enumerable: true } });
  _module1.setPlatformObject(EventTarget);
  closure_10 = Symbol("capturingListeners");
  closure_11 = Symbol("bubblingListeners");
  closure_13 = Symbol("Event.dispatch");
}
