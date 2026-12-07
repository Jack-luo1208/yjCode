function _r(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  closure_0 = arg1;
  arg1._controlledReadableStream = arg0;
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
    arg1._started = false;
    arg1._closeRequested = false;
    arg1._pullAgain = false;
    arg1._pulling = false;
    arg1._strategySizeAlgorithm = arg6;
    arg1._strategyHWM = arg5;
    arg1._pullAlgorithm = arg3;
    arg1._cancelAlgorithm = arg4;
    arg0._readableStreamController = arg1;
    closure_129_0 = arg2();
    const self4 = this;
    const self5 = this;
    const tmp11 = new closure_3(function() { /* body not rendered: F10048 */ });
    const fn = function() { /* body not rendered: F10078 */ };
    const fn2 = function() { /* body not rendered: F10079 */ };
    const tmp13 = closure_4;
    const call = closure_4.call;
    const tmp15 = closure_2;
    const call2 = tmp13.call;
    const tmp14 = tmp == call ? tmp13(fn, fn2) : call(tmp11, fn, fn2);
    if (tmp == call2) {
      tmp13(undefined, tmp15);
    } else {
      call2(tmp14, undefined, tmp15);
    }
  } else {
    const _TypeError = TypeError;
    const self2 = this;
    const self3 = this;
    const typeError = new TypeError("Cannot call a class as a function");
    throw typeError;
  }
}
