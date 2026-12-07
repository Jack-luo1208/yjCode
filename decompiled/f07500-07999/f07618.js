function Je(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  closure_0 = arg1;
  arg1._controlledReadableByteStream = arg0;
  arg1._pullAgain = false;
  arg1._pulling = false;
  arg1._byobRequest = null;
  arg1._queueTotalSize = undefined;
  arg1._queue = undefined;
  const self = this;
  const tmp2 = closure_15;
  if (typeof closure_15 !== "function") {
    const merged = Object.assign();
  }
  if (self instanceof closure_0) {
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
    arg1._closeRequested = false;
    arg1._started = false;
    arg1._strategyHWM = arg5;
    arg1._pullAlgorithm = arg3;
    arg1._cancelAlgorithm = arg4;
    arg1._autoAllocateChunkSize = arg6;
    const self4 = this;
    if (typeof tmp2 !== "function") {
      const merged1 = Object.assign();
    }
    if (self4 instanceof tmp3) {
      self4._cursor = 0;
      self4._size = 0;
      const obj1 = { _elements: null, _next: "childLanes" };
      obj1._elements = [];
      self4._front = obj1;
      self4._back = self4._front;
      self4._cursor = 0;
      self4._size = 0;
      arg1._pendingPullIntos = self4;
      arg0._readableStreamController = arg1;
      closure_129_0 = arg2();
      const self7 = this;
      const self8 = this;
      const tmp16 = new closure_3(function() { /* body not rendered: F10048 */ });
      const fn = function() { /* body not rendered: F10054 */ };
      const fn2 = function() { /* body not rendered: F10055 */ };
      const tmp18 = closure_4;
      const call = closure_4.call;
      const tmp20 = closure_2;
      const call2 = tmp18.call;
      const tmp19 = tmp == call ? tmp18(fn, fn2) : call(tmp16, fn, fn2);
      if (tmp == call2) {
        tmp18(undefined, tmp20);
      } else {
        call2(tmp19, undefined, tmp20);
      }
    } else {
      const _TypeError2 = TypeError;
      const self5 = this;
      const self6 = this;
      const typeError = new TypeError("Cannot call a class as a function");
      throw typeError;
    }
  } else {
    const _TypeError = TypeError;
    const self2 = this;
    const self3 = this;
    const typeError1 = new TypeError("Cannot call a class as a function");
    throw typeError1;
  }
}
