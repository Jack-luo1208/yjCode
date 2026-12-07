function Rt(arg0) {
  closure_129_0 = arg0;
  const _state = arg0._state;
  if ("closed" < _state) {
    if ("errored" < _state) {
      const self3 = this;
      const self4 = this;
      const tmp13 = new closure_1_3(function() { /* body not rendered: F10065 */ });
      const _writer = arg0._writer;
      let tmp = undefined !== _writer && arg0._backpressure;
      if (tmp) {
        tmp = "writable" === _state;
      }
      if (tmp) {
        if (undefined < _writer._readyPromise_resolve) {
          const result = _writer._readyPromise_resolve(undefined);
          _writer._readyPromise_resolve = undefined;
          _writer._readyPromise_reject = undefined;
          _writer._readyPromiseState = "fulfilled";
        }
      }
      const _writableStreamController = arg0._writableStreamController;
      if (typeof 0 === "number") {
        if (!closure_1_41(0)) {
          const _queue = _writableStreamController._queue;
          const obj = { value: null, size: 0 };
          obj.value = tmp3;
          _queue.push(obj);
          _writableStreamController._queueTotalSize = _writableStreamController._queueTotalSize;
          closure_1_80(_writableStreamController);
          return tmp13;
        }
      }
      const _RangeError = RangeError;
      const self = this;
      const self2 = this;
      const rangeError = new RangeError("Size must be a finite, non-NaN, non-negative number.");
      throw rangeError;
    }
  }
  const typeError = new TypeError("The stream (in " + _state + " state) is not in the writable state and cannot be closed");
  return closure_1_5(typeError);
}
