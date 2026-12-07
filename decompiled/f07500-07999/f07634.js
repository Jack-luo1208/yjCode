function Ft(arg0, arg1, arg2, arg3, arg4, arg5, arg6, arg7) {
  closure_0 = arg0;
  closure_1 = arg1;
  arg1._controlledWritableStream = arg0;
  arg0._writableStreamController = arg1;
  arg1._queue = undefined;
  arg1._queueTotalSize = undefined;
  const self = this;
  if (typeof closure_15 !== "function") {
    const merged = Object.assign();
  }
  if (self instanceof closure_143_0) {
    self._cursor = 0;
    self._size = 0;
    const obj = { _elements: null, _next: "childLanes" };
    obj._elements = [];
    self._front = obj;
    self._back = self._front;
    self._cursor = 0;
    self._size = 0;
    arg1._queue = self;
    arg1._queueTotalSize = 0;
    arg1._abortReason = undefined;
    const _AbortController = AbortController;
    let abortController;
    if (typeof AbortController === "function") {
      const _AbortController2 = AbortController;
      const self8 = this;
      const self9 = this;
      abortController = new AbortController();
    }
    arg1._abortController = abortController;
    arg1._started = false;
    arg1._strategySizeAlgorithm = arg7;
    arg1._strategyHWM = arg6;
    arg1._writeAlgorithm = arg3;
    arg1._closeAlgorithm = arg4;
    arg1._abortAlgorithm = arg5;
    const _writer = arg0._writer;
    const tmp13 = undefined !== _writer && arg1._strategyHWM - arg1._queueTotalSize <= 0 !== arg0._backpressure;
    if (tmp13) {
      if (arg1._strategyHWM - arg1._queueTotalSize <= 0) {
        closure_129_0 = _writer;
        const self4 = this;
        const self5 = this;
        const tmp16 = new closure_3(function() { /* body not rendered: F10074 */ });
        _writer._readyPromise = tmp16;
        _writer._readyPromiseState = "pending";
      } else if (undefined < _writer._readyPromise_resolve) {
        const result = _writer._readyPromise_resolve(undefined);
        _writer._readyPromise_resolve = undefined;
        _writer._readyPromise_reject = undefined;
        _writer._readyPromiseState = "fulfilled";
      }
    }
    arg0._backpressure = arg1._strategyHWM - arg1._queueTotalSize <= 0;
    closure_130_0 = arg2();
    const self6 = this;
    const self7 = this;
    const tmp20 = new closure_3(function() { /* body not rendered: F10048 */ });
    const fn = function() { /* body not rendered: F10071 */ };
    const fn2 = function() { /* body not rendered: F10072 */ };
    const tmp22 = closure_4;
    const call = closure_4.call;
    const tmp24 = closure_2;
    const call2 = tmp22.call;
    const tmp23 = tmp == call ? tmp22(fn, fn2) : call(tmp20, fn, fn2);
    if (tmp == call2) {
      tmp22(undefined, tmp24);
    } else {
      call2(tmp23, undefined, tmp24);
    }
  } else {
    const _TypeError = TypeError;
    const self2 = this;
    const self3 = this;
    const typeError = new TypeError("Cannot call a class as a function");
    throw typeError;
  }
}
