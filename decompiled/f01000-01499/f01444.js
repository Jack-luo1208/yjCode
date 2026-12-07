function enqueueNativeCall(arg0, arg1, arg2, arg3, arg4) {
  const self = this;
  this.processCallbacks(arg0, arg1, arg2, arg3, arg4);
  const arr = this._queue[closure_1_7];
  arr.push(arg0);
  const arr2 = this._queue[closure_1_8];
  arr2.push(arg1);
  const arr3 = this._queue[closure_1_9];
  arr3.push(arg2);
  const timestamp = Date.now();
  const obj = closure_1_0;
  if (closure_1_0.nativeFlushQueueImmediate) {
    if (timestamp - self._lastFlush >= closure_1_10) {
      const items = [, , , ];
      items[0] = [];
      items[1] = [];
      items[2] = [];
      items[3] = self._callID;
      self._queue = items;
      self._lastFlush = timestamp;
      const result = obj.nativeFlushQueueImmediate(self._queue);
    }
  }
  closure_1_1.counterEvent("pending_js_to_native_queue", self._queue[0].length);
  if (self.__spy) {
    const obj1 = { type: null, module: null, method: null, args: null };
    obj1.type = closure_1_6;
    obj1.module = "" + arg0;
    obj1.method = arg1;
    obj1.args = arg2;
    self.__spy(obj1);
  }
}
