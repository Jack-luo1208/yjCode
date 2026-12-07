function MessageQueue() {
  const obj = Object.create(new.target.prototype);
  obj._lazyCallableModules = {};
  const items = [, , , ];
  items[0] = [];
  items[1] = [];
  items[2] = [];
  items[3] = 0;
  obj._queue = items;
  obj._successCallbacks = new Map();
  const map = new Map();
  obj._failureCallbacks = new Map();
  obj._callID = 0;
  obj._lastFlush = 0;
  const map1 = new Map();
  obj._eventLoopStartTime = Date.now();
  obj._reactNativeMicrotasksCallback = null;
  const callFunctionReturnFlushedQueue = obj.callFunctionReturnFlushedQueue;
  obj.callFunctionReturnFlushedQueue = callFunctionReturnFlushedQueue.bind(obj);
  const flushedQueue = obj.flushedQueue;
  obj.flushedQueue = flushedQueue.bind(obj);
  const invokeCallbackAndReturnFlushedQueue = obj.invokeCallbackAndReturnFlushedQueue;
  obj.invokeCallbackAndReturnFlushedQueue = invokeCallbackAndReturnFlushedQueue.bind(obj);
  return obj;
}
