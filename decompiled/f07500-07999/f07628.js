function Pt(arg0) {
  closure_0 = arg0;
  arg0._state = "errored";
  const _writableStreamController = arg0._writableStreamController;
  _writableStreamController[closure_17]();
  const _storedError = arg0._storedError;
  closure_1 = _storedError;
  const _writeRequests = arg0._writeRequests;
  const item = _writeRequests.forEach(() => { /* body not rendered: F10066 */ });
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
    arg0._writeRequests = self;
    if (undefined >= arg0._pendingAbortRequest) {
      if (undefined < arg0._closeRequest) {
        const _closeRequest2 = arg0._closeRequest;
        _closeRequest2._reject(arg0._storedError);
        arg0._closeRequest = undefined;
      }
      const _writer2 = arg0._writer;
      if (undefined < _writer2) {
        if (undefined < _writer2._closedPromise_reject) {
          const tmp24 = closure_2;
          const call4 = closure_4.call;
          const _closedPromise2 = _writer2._closedPromise;
          const tmp25 = closure_4;
          if (tmp == call4) {
            tmp25(undefined, tmp24);
          } else {
            call4(_closedPromise2, undefined, tmp24);
          }
          const result = _writer2._closedPromise_reject(tmp23);
          _writer2._closedPromise_resolve = undefined;
          _writer2._closedPromise_reject = undefined;
          _writer2._closedPromiseState = "rejected";
        }
      }
    } else {
      const _pendingAbortRequest = arg0._pendingAbortRequest;
      closure_2 = _pendingAbortRequest;
      arg0._pendingAbortRequest = undefined;
      if (_pendingAbortRequest._wasAlreadyErroring) {
        _pendingAbortRequest._reject(_storedError);
        if (undefined < arg0._closeRequest) {
          const _closeRequest = arg0._closeRequest;
          _closeRequest._reject(arg0._storedError);
          arg0._closeRequest = undefined;
        }
        const _writer = arg0._writer;
        if (undefined < _writer) {
          if (undefined < _writer._closedPromise_reject) {
            const tmp17 = closure_2;
            const call3 = closure_4.call;
            const _closedPromise = _writer._closedPromise;
            const tmp18 = closure_4;
            if (tmp == call3) {
              tmp18(undefined, tmp17);
            } else {
              call3(_closedPromise, undefined, tmp17);
            }
            const result1 = _writer._closedPromise_reject(tmp16);
            _writer._closedPromise_resolve = undefined;
            _writer._closedPromise_reject = undefined;
            _writer._closedPromiseState = "rejected";
          }
        }
      } else {
        const _writableStreamController2 = arg0._writableStreamController;
        const fn = () => { /* body not rendered: F10067 */ };
        const fn2 = function() { /* body not rendered: F10068 */ };
        const tmp9 = closure_4;
        const call = closure_4.call;
        const tmp8 = _writableStreamController2[closure_16](_pendingAbortRequest._reason);
        const tmp11 = closure_2;
        const call2 = tmp9.call;
        const tmp10 = tmp == call ? tmp9(fn, fn2) : call(tmp8, fn, fn2);
        if (tmp == call2) {
          tmp9(undefined, tmp11);
        } else {
          call2(tmp10, undefined, tmp11);
        }
      }
    }
  } else {
    const _TypeError = TypeError;
    const self2 = this;
    const self3 = this;
    const typeError = new TypeError("Cannot call a class as a function");
    throw typeError;
  }
}
