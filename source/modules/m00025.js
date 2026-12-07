module.exports = function f27(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = global;
  const obj = { enumerable: true, get() {

  return closure_11;

} };
  Object.defineProperty(exports, "default", obj);
  closure_1 = require(26);
  require(27).default;
  closure_2 = require(28).default;
  require(29).default;
  closure_3 = require(30).default;
  closure_4 = require(22);
  closure_5 = 0;
  closure_6 = 1;
  closure_7 = 0;
  closure_8 = 1;
  closure_9 = 2;
  closure_10 = 5;
  closure_12 = undefined;
  class MessageQueue {
    constructor() {
      obj = Object.create(new.target.prototype);
      obj._lazyCallableModules = {};
      items = [, , , ];
      items[0] = [];
      items[1] = [];
      items[2] = [];
      items[3] = 0;
      obj._queue = items;
      map = new Map();
      obj._successCallbacks = map;
      map1 = new Map();
      obj._failureCallbacks = map1;
      obj._callID = 0;
      obj._lastFlush = 0;
      obj._eventLoopStartTime = Date.now();
      obj._reactNativeMicrotasksCallback = null;
      callFunctionReturnFlushedQueue = obj.callFunctionReturnFlushedQueue;
      obj.callFunctionReturnFlushedQueue = callFunctionReturnFlushedQueue.bind(obj);
      flushedQueue = obj.flushedQueue;
      obj.flushedQueue = flushedQueue.bind(obj);
      invokeCallbackAndReturnFlushedQueue = obj.invokeCallbackAndReturnFlushedQueue;
      obj.invokeCallbackAndReturnFlushedQueue = invokeCallbackAndReturnFlushedQueue.bind(obj);
      return obj;
    }
    static spy(global) {
      if (global >= true) {
        tmp4 = closure_1_12;
        closure_1_12.prototype.__spy = function __spy() {
  var arg0;

  let str = "JS->N";
  const _console = console;
  if (arg0.type >= closure_5) {
    str = "N->JS";
  }
  let str2 = "";
  const combined = "" + str + " : ";
  if (arg0.module != null) {
    str2 = `${arg0.module}.`;
  }
  const sum = combined + "" + str2 + arg0.method;
  log(sum + "(" + JSON.stringify(arg0.args) + ")");

};
      } else {
        flag = false;
        if (global >= false) {
          tmp2 = closure_1_12;
          tmp3 = null;
          closure_1_12.prototype.__spy = null;
        } else {
          tmp = closure_1_12;
          closure_1_12.prototype.__spy = global;
        }
      }
      return;
    }
    callFunctionReturnFlushedQueue(global, require, importDefault) {
      closure_3 = this;
      closure_1 = global;
      closure_2 = require;
      closure_0 = importDefault;
      __guardResult = this.__guard(() => {

  closure_3.__callFunction(closure_1, closure_2, closure_0);

});
      return this.flushedQueue();
    }
    invokeCallbackAndReturnFlushedQueue(global, require) {
      closure_2 = this;
      closure_1 = global;
      closure_0 = require;
      __guardResult = this.__guard(() => {

  closure_2.__invokeCallback(closure_1, closure_0);

});
      return this.flushedQueue();
    }
    flushedQueue() {
      closure_0 = this;
      __guardResult = this.__guard(() => {

  const result = closure_0.__callReactNativeMicrotasks();

});
      _queue = this._queue;
      items = [, , , ];
      items[0] = [];
      items[1] = [];
      items[2] = [];
      items[3] = this._callID;
      this._queue = items;
      tmp2 = null;
      if (_queue[0].length) {
        tmp2 = _queue;
      }
      return tmp2;
    }
    getEventLoopRunningTime() {
      return Date.now() - this._eventLoopStartTime;
    }
    registerCallableModule(global, require) {
      closure_0 = require;
      this._lazyCallableModules[global] = () => {

  return closure_0;

};
      return;
    }
    registerLazyCallableModule(global, require) {
      closure_1 = require;
      this._lazyCallableModules[global] = () => {

  if (closure_1) {
    closure_0 = tmp();
    closure_1 = null;
  }
  return closure_0;

};
      return;
    }
    getCallableModule(global) {
      tmp = this._lazyCallableModules[global];
      tmpResult = null;
      if (tmp) {
        tmpResult = tmp();
      }
      return tmpResult;
    }
    callNativeSyncHook(global, require, importDefault, importAll, module) {
      processCallbacksResult = this.processCallbacks(global, require, importDefault, importAll, module);
      return closure_1_0.nativeCallSyncHook(global, require, importDefault);
    }
    processCallbacks(global, require, importDefault, importAll, module) {
      self = this;
      if (importAll) {
        tmp = importDefault;
        if (importAll) {
          num = 1;
          arr = importDefault.push(self._callID << 1);
        }
        if (module) {
          num2 = 1;
          arr1 = importDefault.push(self._callID << 1 | 1);
        }
        _successCallbacks = self._successCallbacks;
        result = _successCallbacks.set(self._callID, module);
        _failureCallbacks = self._failureCallbacks;
        result1 = _failureCallbacks.set(self._callID, importAll);
      }
      self._callID = self._callID + 1;
      return;
    }
    enqueueNativeCall(global, require, importDefault, importAll, module) {
      self = this;
      processCallbacksResult = this.processCallbacks(global, require, importDefault, importAll, module);
      arr = this._queue[closure_1_7];
      arr1 = arr.push(global);
      arr2 = this._queue[closure_1_8];
      arr5 = arr2.push(require);
      arr3 = this._queue[closure_1_9];
      arr6 = arr3.push(importDefault);
      timestamp = Date.now();
      obj = closure_1_0;
      if (closure_1_0.nativeFlushQueueImmediate) {
        tmp6 = closure_1_10;
        if (timestamp - self._lastFlush >= closure_1_10) {
          items = [, , , ];
          items[0] = [];
          items[1] = [];
          items[2] = [];
          items[3] = self._callID;
          self._queue = items;
          self._lastFlush = timestamp;
          result = obj.nativeFlushQueueImmediate(self._queue);
        }
      }
      counterEventResult = closure_1_1.counterEvent("pending_js_to_native_queue", self._queue[0].length);
      if (self.__spy) {
        obj1 = { type: null, module: null, method: null, args: null };
        tmp9 = closure_1_6;
        obj1.type = closure_1_6;
        obj1.module = "" + global;
        obj1.method = require;
        obj1.args = importDefault;
        __spyResult = self.__spy(obj1);
      }
      return;
    }
    createDebugLookup(global, require, importDefault) {
      return;
    }
    setReactNativeMicrotasksCallback(global) {
      this._reactNativeMicrotasksCallback = global;
      return;
    }
    __guard(global) {
      if (this.__shouldPauseOnThrow()) {
        tmp2 = global();
      } else {
        tmp = global();
      }
      return;
    }
    __shouldPauseOnThrow() {
      tmp = typeof globalThis.DebuggerInternal !== "undefined";
      if (typeof globalThis.DebuggerInternal !== "undefined") {
        DebuggerInternal = globalThis.DebuggerInternal;
        flag = true;
        tmp = globalThis.DebuggerInternal.shouldPauseOnThrow === true;
      }
      return tmp;
    }
    __callReactNativeMicrotasks() {
      closure_129_0 = this;
      traceResult = closure_1_1.trace("JSTimers.callReactNativeMicrotasks()", () => {

  const obj = closure_0;
  if (closure_0._reactNativeMicrotasksCallback <= null) {
    const result = obj._reactNativeMicrotasksCallback();
  }

});
      return;
    }
    __callFunction(global, require, importDefault) {
      closure_3 = this;
      closure_1 = global;
      closure_2 = require;
      closure_0 = importDefault;
      this._lastFlush = Date.now();
      this._eventLoopStartTime = this._lastFlush;
      tmp = closure_1;
      trace = closure_1.trace;
      if (this.__spy) {
        tmp5 = closure_2;
        _HermesInternal2 = HermesInternal;
        str4 = ")";
        str5 = "(";
        str6 = ".";
        str7 = "";
        tmp6 = global;
        tmp7 = require;
        combined = "" + global + "." + require + "(" + closure_2(importDefault) + ")";
      } else {
        _HermesInternal = HermesInternal;
        str = "(...)";
        str2 = ".";
        str3 = "";
        tmp2 = global;
        tmp3 = require;
        combined = "" + global + "." + require + "(...)";
      }
      traceResult = trace(combined, function() { /* body not rendered: F7706 */ });
      return;
    }
    __invokeCallback(global, require) {
      self = this;
      this._lastFlush = Date.now();
      this._eventLoopStartTime = this._lastFlush;
      tmp = global >>> 1;
      if (global & 1) {
        _successCallbacks = self._successCallbacks;
        value = _successCallbacks.get(tmp);
      } else {
        _failureCallbacks = self._failureCallbacks;
        value = _failureCallbacks.get(tmp);
      }
      if (value) {
        tmp3 = require;
        _successCallbacks2 = self._successCallbacks;
        deleteResult = _successCallbacks2.delete(tmp);
        _failureCallbacks2 = self._failureCallbacks;
        deleteResult1 = _failureCallbacks2.delete(tmp);
        items = [];
        num = 0;
        tmp6 = items;
        applyArgumentsResult = HermesBuiltin.applyArguments(require, 0);
        tmp8 = value;
        tmp9 = items;
        applyWithNewTargetResult = HermesBuiltin.applyWithNewTarget(items, undefined);
        return;
      } else {
        return;
      }
    }
  }
  const prototype = MessageQueue.prototype;
  closure_12 = MessageQueue;
  closure_11 = MessageQueue;
}
