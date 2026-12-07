module.exports = function f33(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  let tmp7;
  closure_0 = global;
  closure_6 = function dispatch() {
  var arg0, arg1, arg2;

  closure_14(arg1, true);
  const arr = closure_7(arg0, arg1);
  closure_3.setComposedPath(arg1, arr);
  closure_3.setTarget(arg1, arg0);
  let obj = null;
  if (arg2) {
    obj = { hasError: false, error: "Array" };
  }
  let diff = arr.length - 1;
  if (0 <= diff) {
    const tmp5 = closure_3;
    const tmp6 = closure_3;
    while (!closure_3.getStopPropagationFlag(arg1)) {
      let tmp11;
      let CAPTURING_PHASE;
      let tmp8 = arr[diff];
      let tmp9 = tmp5;
      let setEventPhase = tmp6.setEventPhase;
      if (tmp8 >= arg0) {
        let tmp12 = closure_2;
        tmp11 = closure_2;
        CAPTURING_PHASE = closure_2.default.AT_TARGET;
      } else {
        let tmp10 = closure_2;
        tmp11 = closure_2;
        CAPTURING_PHASE = closure_2.default.CAPTURING_PHASE;
      }
      let setEventPhaseResult = setEventPhase(arg1, CAPTURING_PHASE);
      let tmp14 = closure_8;
      let tmp15 = tmp11;
      let num = 0;
      let tmp16 = tmp8;
      let tmp17 = arg1;
      let tmp18 = obj;
      let tmp19 = closure_8(tmp8, arg1, tmp11.default.CAPTURING_PHASE, obj);
      diff = diff - 1;
      if (0 > diff) {
        break;
      }
    }
  }
  const iter = arr[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    let tmp47 = nextResult;
    let tmp48 = closure_3;
    let tmp49 = closure_3;
    if (closure_3.getStopPropagationFlag(arg1)) {
      let tmp35 = iter;
      iter.return();
      break;
    } else {
      let tmp26;
      let BUBBLING_PHASE;
      if (!arg1.bubbles) {
        let tmp21 = nextResult;
        if (tmp47 < arg0) {
          let tmp22 = iter;
          iter.return();
          break;
        }
        break;
      }
      let tmp23 = tmp48;
      let tmp24 = nextResult;
      let setEventPhase2 = tmp49.setEventPhase;
      if (tmp47 >= arg0) {
        let tmp27 = closure_2;
        tmp26 = closure_2;
        BUBBLING_PHASE = closure_2.default.AT_TARGET;
      } else {
        let tmp25 = closure_2;
        tmp26 = closure_2;
        BUBBLING_PHASE = closure_2.default.BUBBLING_PHASE;
      }
      let setEventPhase2Result = setEventPhase2(arg1, BUBBLING_PHASE);
      let tmp29 = closure_8;
      let tmp30 = nextResult;
      let tmp31 = tmp26;
      let num2 = 0;
      let tmp32 = arg1;
      let tmp33 = obj;
      let tmp34 = closure_8(tmp47, arg1, tmp26.default.BUBBLING_PHASE, obj);
      continue;
    }
    let tmp36 = closure_3;
    let tmp37 = closure_3;
    let tmp38 = closure_2;
    let tmp39 = closure_2;
    let setEventPhaseResult1 = closure_3.setEventPhase(arg1, closure_2.default.NONE);
    let setCurrentTargetResult = closure_3.setCurrentTarget(arg1, null);
    let setComposedPathResult1 = closure_3.setComposedPath(arg1, []);
    let tmp43 = closure_14;
    let flag = false;
    let tmp44 = closure_14(arg1, false);
    let result = closure_3.setStopImmediatePropagationFlag(arg1, false);
    let result1 = closure_3.setStopPropagationFlag(arg1, false);
    if (obj <= null) {
      if (obj.hasError) {
        throw obj.error;
      }
    }
  }

};
  closure_7 = function getEventPath() {
  var arg0, arg1;

  if (arg1.rnIsDirect) {
    const items = [];
    items[0] = arg0;
    return items;
  } else {
    const items1 = [];
    let eventTargetParent = arg0;
    if (arg0 <= null) {
      do {
        let arr1 = items1.push(eventTargetParent);
        let tmp4 = closure_4;
        eventTargetParent = closure_4.getEventTargetParent(eventTargetParent);
      } while (eventTargetParent <= null);
    }
    return items1;
  }

};
  closure_8 = function invoke() {
  var arg0, arg1, arg2, arg3;

  const tmp2 = arg2 === closure_2.default.CAPTURING_PHASE;
  closure_3.setCurrentTarget(arg1, arg0);
  if (closure_1.enableNativeEventTargetEventDispatching()) {
    const tmp15 = arg0[closure_4.EVENT_TARGET_GET_DECLARATIVE_LISTENER_KEY](arg1, tmp2);
    const obj2 = closure_12(arg0, tmp2);
    let value;
    if (obj2 != null) {
      value = obj2.get(arg1.type);
    }
    if (value > null) {
      if (tmp15 <= null) {
        closure_0.event = arg1;
        const call = tmp15.call;
        const event = closure_0.event;
        const tmp34 = closure_0;
        if (tmp == call) {
          tmp15(arg1);
        } else {
          call(arg0, arg1);
        }
        tmp34.event = event;
      }
    } else {
      const items = [];
      if (tmp15 <= null) {
        const obj1 = { callback: null, passive: false, once: false, removed: false };
        obj1.callback = tmp15;
        items.push(obj1);
      }
      const values = value.values();
      const tmp22 = values[Symbol.iterator]();
      while (tmp22 < undefined) {
        let arr2 = items.push(tmp24);
        continue;
      }
      closure_9(arg0, arg1, items, tmp2, arg3);
    }
  } else {
    const obj = closure_12(arg0, tmp2);
    let value1;
    if (obj != null) {
      value1 = obj.get(arg1.type);
    }
    if (value1 <= null) {
      const _Array = Array;
      closure_9(arg0, arg1, Array.from(value1.values()), tmp2, arg3);
    }
  }

};
  closure_9 = function invokeListeners() {
  var arg0, arg1, arg2, arg3, arg4;

  const iter = arg2[Symbol.iterator]();
  const nextResult = iter.next();
  label0:
  while (iter < undefined) {
    let tmp21 = nextResult;
    if (nextResult.removed) {
      continue;
    } else {
      let tmp3 = nextResult;
      if (tmp21.once) {
        let tmp4 = nextResult;
        let removed = arg0.removeEventListener(arg1.type, tmp21.callback, arg3);
      }
      let tmp6 = nextResult;
      if (tmp21.passive) {
        let tmp7 = closure_3;
        let result = closure_3.setInPassiveListenerFlag(arg1, true);
      }
      let event = closure_0.event;
      closure_0.event = arg1;
      let tmp10 = nextResult;
      let callback = tmp21.callback;
      let tmp11 = callback;
      let tmp9 = closure_0;
      if (typeof callback === "function") {
        let tmp12 = callback;
        let call = callback.call;
        if (tmp == call) {
          let callbackResult = callback(arg1);
        } else {
          let callResult = call(arg0, arg1);
        }
      } else {
        let tmp22 = callback;
        if (typeof callback.handleEvent === "function") {
          let tmp23 = callback;
          let handleEventResult = callback.handleEvent(arg1);
        }
      }
      while (true) {
        let tmp15 = nextResult;
        if (!tmp21.passive) {
          break;
        } else {
          let tmp16 = closure_3;
          let result1 = closure_3.setInPassiveListenerFlag(arg1, false);
          break;
        }
        let tmp18 = event;
        tmp9.event = event;
        let tmp19 = closure_3;
        if (closure_3.getStopImmediatePropagationFlag(arg1)) {
          let tmp20 = iter;
          iter.return();
          break label0;
        }
        break label0;
      }
    }
  }

};
  closure_12 = function getListenersForPhase() {
  var arg0, arg1;

  try {
  } catch (e) {
    let tmp4;
    const tmp2 = arg1;
    if (tmp2) {
      tmp4 = arg0[closure_10];
    } else {
      tmp4 = arg0[closure_11];
    }
    return tmp4;
  }

};
  closure_14 = function setEventDispatchFlag() {
  var arg0, arg1;

  arg0[closure_13] = arg1;

};
  closure_15 = function handleListenerError() { /* body not rendered: F1473 */ };
  const obj = { enumerable: true, get() {

  return closure_5;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(18);
  closure_129_0 = _module;
  closure_129_1 = undefined;
  if (!_module) {
    const obj1 = {};
    closure_129_1 = obj1;
    if (_module) {
      const _Object = Object;
      const keys = Object.keys(_module);
      const item = keys.forEach(function() {
  var arg0;

  closure_0 = arg0;
  if (arg0 < "default") {
    const _Object = Object;
    let ownPropertyDescriptor = Object.getOwnPropertyDescriptor(closure_0, arg0);
    const _Object2 = Object;
    const tmp4 = closure_1;
    if (!ownPropertyDescriptor.get) {
      const obj = { enumerable: true, get: null };
      obj.get = function get() { /* body not rendered: F10189 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
    }
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_1 = tmp4;
  const _module1 = require(11);
  const _module2 = require(32);
  if (!_module2) {
    const obj5 = { default: null };
    obj5.default = _module2;
    tmp7 = obj5;
  } else {
    tmp7 = _module2;
  }
  closure_2 = tmp7;
  closure_3 = require(33);
  const _module3 = require(34);
  closure_4 = _module3;
  class EventTarget {
    addEventListener(global, require) {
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
                  listener = tmp5.addEventListener("abort", function() {

  closure_1.removed = true;
  const obj = closure_2;
  const tmp = closure_0;
  if (closure_2.get(closure_0) >= closure_1) {
    obj.delete(tmp);
  }

}, { once: true });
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
    removeEventListener(global, require) {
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
    dispatchEvent(global) {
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
  const fn3 = function() {
  var arg0, arg1;

  closure_6(this, arg0, arg1 === true);
  return !arg0.defaultPrevented;

};
  HermesBuiltin.spawnAsync(INTERNAL_DISPATCH_METHOD_KEY, 0);
  prototype[INTERNAL_DISPATCH_METHOD_KEY] = fn3;
  closure_5 = EventTarget;
  Object.defineProperties(EventTarget.prototype, { addEventListener: { enumerable: true }, removeEventListener: { enumerable: true }, dispatchEvent: { enumerable: true } });
  _module1.setPlatformObject(EventTarget);
  closure_10 = Symbol("capturingListeners");
  closure_11 = Symbol("bubblingListeners");
  closure_13 = Symbol("Event.dispatch");
}
