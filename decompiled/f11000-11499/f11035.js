function f11035() {
  const tmp = closure_1_1;
  const _inFlightWriteRequest = closure_1_1._inFlightWriteRequest;
  _inFlightWriteRequest._resolve(undefined);
  closure_1_1._inFlightWriteRequest = undefined;
  const tmp3 = closure_1_0;
  const _queue = closure_1_0._queue;
  const _state = closure_1_1._state;
  closure_1_0._queueTotalSize = closure_1_0._queueTotalSize - _queue.shift().size;
  const arr1 = _queue.shift();
  if (closure_1_0._queueTotalSize < 0) {
    tmp3._queueTotalSize = 0;
  }
  const tmp5 = undefined !== tmp._closeRequest || undefined !== tmp._inFlightCloseRequest;
  if (!tmp5) {
    if ("writable" >= _state) {
      const _writer = tmp._writer;
      const tmp6 = undefined !== _writer && tmp3._strategyHWM - tmp3._queueTotalSize <= 0 !== tmp._backpressure;
      if (tmp6) {
        if (tmp3._strategyHWM - tmp3._queueTotalSize <= 0) {
          closure_129_0 = _writer;
          const self = this;
          const self2 = this;
          const tmp9 = new closure_2_3(function() { /* body not rendered: F10074 */ });
          _writer._readyPromise = tmp9;
          _writer._readyPromiseState = "pending";
        } else if (undefined < _writer._readyPromise_resolve) {
          const result = _writer._readyPromise_resolve(undefined);
          _writer._readyPromise_resolve = undefined;
          _writer._readyPromise_reject = undefined;
          _writer._readyPromiseState = "fulfilled";
        }
      }
      tmp._backpressure = tmp3._strategyHWM - tmp3._queueTotalSize <= 0;
    }
  }
  closure_2_80(tmp3);
  return null;
}
