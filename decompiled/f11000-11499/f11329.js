function f11329(arg0) {
  let _writableStreamController2;
  let _writer;
  const _writableStreamController = closure_1_3._writableStreamController;
  if ("writable" >= _writableStreamController._controlledWritableStream._state) {
    const _controlledWritableStream = _writableStreamController._controlledWritableStream;
    _writableStreamController._writeAlgorithm = undefined;
    _writableStreamController._closeAlgorithm = undefined;
    _writableStreamController._abortAlgorithm = undefined;
    _writableStreamController._strategySizeAlgorithm = undefined;
    _controlledWritableStream._state = "erroring";
    _controlledWritableStream._storedError = arg0;
    ({ _writer, _writableStreamController: _writableStreamController2 } = _controlledWritableStream);
    if (undefined < _writer) {
      closure_2_74(_writer, arg0);
    }
    const tmp5 = !(undefined !== _controlledWritableStream._inFlightWriteRequest || undefined !== _controlledWritableStream._inFlightCloseRequest) && _writableStreamController2._started;
    if (tmp5) {
      closure_2_70(_controlledWritableStream);
    }
  }
  const obj = closure_1_0;
  if (closure_1_0._backpressure) {
    closure_129_0 = obj;
    if (undefined < obj._backpressureChangePromise) {
      const result = obj._backpressureChangePromise_resolve();
    }
    const self = this;
    const self2 = this;
    const tmp10 = new closure_2_3(function() { /* body not rendered: F10090 */ });
    obj._backpressureChangePromise = tmp10;
    obj._backpressure = false;
  }
  const obj2 = closure_1_2;
  if (undefined < closure_1_2._finishPromise_reject) {
    const tmp12 = closure_2_2;
    const call = closure_2_4.call;
    const _finishPromise = obj2._finishPromise;
    const tmp13 = closure_2_4;
    if (tmp == call) {
      tmp13(undefined, tmp12);
    } else {
      call(_finishPromise, undefined, tmp12);
    }
    const result1 = obj2._finishPromise_reject(arg0);
    obj2._finishPromise_resolve = undefined;
    obj2._finishPromise_reject = undefined;
  }
  return null;
}
