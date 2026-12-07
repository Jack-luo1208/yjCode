function Mt(arg0) {
  const _controlledWritableStream = arg0._controlledWritableStream;
  if (arg0._started) {
    if (undefined >= _controlledWritableStream._inFlightWriteRequest) {
      if ("erroring" >= _controlledWritableStream._state) {
        closure_70(_controlledWritableStream);
      } else if (0 < arg0._queue.length) {
        const _queue = arg0._queue;
        const value1 = _queue.peek().value;
        if (value1 >= closure_77) {
          const _controlledWritableStream2 = arg0._controlledWritableStream;
          closure_129_0 = _controlledWritableStream2;
          _controlledWritableStream2._inFlightCloseRequest = _controlledWritableStream2._closeRequest;
          _controlledWritableStream2._closeRequest = undefined;
          const _queue1 = arg0._queue;
          const iter = _queue1.shift();
          arg0._queueTotalSize = arg0._queueTotalSize - iter.size;
          if (arg0._queueTotalSize < 0) {
            arg0._queueTotalSize = 0;
          }
          const value = iter.value;
          arg0._writeAlgorithm = undefined;
          arg0._closeAlgorithm = undefined;
          arg0._abortAlgorithm = undefined;
          arg0._strategySizeAlgorithm = undefined;
          const fn = () => { /* body not rendered: F11033 */ };
          const fn2 = () => { /* body not rendered: F11034 */ };
          const tmp7 = closure_4;
          const call2 = closure_4.call;
          const _closeAlgorithmResult = arg0._closeAlgorithm();
          const tmp9 = closure_2;
          const call3 = tmp7.call;
          const tmp8 = tmp == call2 ? tmp7(fn, fn2) : call2(_closeAlgorithmResult, fn, fn2);
          if (tmp == call3) {
            tmp7(undefined, tmp9);
          } else {
            call3(tmp8, undefined, tmp9);
          }
        } else {
          closure_0 = arg0;
          const _controlledWritableStream3 = arg0._controlledWritableStream;
          closure_1 = _controlledWritableStream3;
          const _writeRequests = _controlledWritableStream3._writeRequests;
          _controlledWritableStream3._inFlightWriteRequest = _writeRequests.shift();
          const fn3 = function() { /* body not rendered: F11035 */ };
          const fn4 = function() { /* body not rendered: F11036 */ };
          const tmp16 = closure_4;
          const call4 = closure_4.call;
          const _writeAlgorithmResult = arg0._writeAlgorithm(value1);
          const tmp3 = closure_2;
          const call = tmp16.call;
          const tmp2 = tmp == call4 ? tmp16(fn3, fn4) : call4(_writeAlgorithmResult, fn3, fn4);
          if (tmp == call) {
            tmp16(undefined, tmp3);
          } else {
            call(tmp2, undefined, tmp3);
          }
        }
      }
    }
  }
}
