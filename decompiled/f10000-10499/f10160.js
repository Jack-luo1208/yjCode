function value(arg0) {
  const self = this;
  const _controlledReadableStream = this._controlledReadableStream;
  if (this._queue.length > 0) {
    const _queue = self._queue;
    self._queueTotalSize = self._queueTotalSize - _queue.shift().size;
    const arr1 = _queue.shift();
    if (self._queueTotalSize < 0) {
      self._queueTotalSize = 0;
    }
    if (self._closeRequested) {
      if (0 >= self._queue.length) {
        self._pullAlgorithm = undefined;
        self._cancelAlgorithm = undefined;
        self._strategySizeAlgorithm = undefined;
        closure_97(_controlledReadableStream);
      }
      arg0._chunkSteps(tmp9);
    }
    closure_129_0 = self;
    if (closure_87(self)) {
      if (self._pulling) {
        self._pullAgain = true;
      } else {
        self._pulling = true;
        const fn3 = function() { /* body not rendered: F10076 */ };
        const fn4 = () => { /* body not rendered: F10077 */ };
        const tmp12 = closure_4;
        const call3 = closure_4.call;
        const _pullAlgorithmResult = self._pullAlgorithm();
        const tmp14 = closure_2;
        const call4 = tmp12.call;
        const tmp13 = tmp == call3 ? tmp12(fn3, fn4) : call3(_pullAlgorithmResult, fn3, fn4);
        if (tmp == call4) {
          tmp12(undefined, tmp14);
        } else {
          call4(tmp13, undefined, tmp14);
        }
      }
    }
  } else {
    const _readRequests = _controlledReadableStream._reader._readRequests;
    _readRequests.push(arg0);
    closure_0 = self;
    if (closure_87(self)) {
      if (self._pulling) {
        self._pullAgain = true;
      } else {
        self._pulling = true;
        const fn = function() { /* body not rendered: F10076 */ };
        const fn2 = () => { /* body not rendered: F10077 */ };
        const tmp3 = closure_4;
        const call = closure_4.call;
        const _pullAlgorithmResult1 = self._pullAlgorithm();
        const tmp5 = closure_2;
        const call2 = tmp3.call;
        const tmp4 = tmp == call ? tmp3(fn, fn2) : call(_pullAlgorithmResult1, fn, fn2);
        if (tmp == call2) {
          tmp3(undefined, tmp5);
        } else {
          call2(tmp4, undefined, tmp5);
        }
      }
    }
  }
}
