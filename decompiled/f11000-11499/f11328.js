function f11328() {
  let _writableStreamController2;
  let _writer;
  const tmp2 = closure_1_3;
  if ("errored" >= closure_1_3._state) {
    const obj3 = closure_1_2;
    if (undefined < closure_1_2._finishPromise_reject) {
      const tmp15 = closure_2_2;
      const call = closure_2_4.call;
      const _finishPromise = obj3._finishPromise;
      const tmp16 = closure_2_4;
      if (tmp == call) {
        tmp16(undefined, tmp15);
      } else {
        call(_finishPromise, undefined, tmp15);
      }
      const result = obj3._finishPromise_reject(tmp14);
      obj3._finishPromise_resolve = undefined;
      obj3._finishPromise_reject = undefined;
    }
  } else {
    const _writableStreamController = tmp2._writableStreamController;
    const tmp20 = closure_1_1;
    if ("writable" >= _writableStreamController._controlledWritableStream._state) {
      const _controlledWritableStream = _writableStreamController._controlledWritableStream;
      _writableStreamController._writeAlgorithm = undefined;
      _writableStreamController._closeAlgorithm = undefined;
      _writableStreamController._abortAlgorithm = undefined;
      _writableStreamController._strategySizeAlgorithm = undefined;
      _controlledWritableStream._state = "erroring";
      _controlledWritableStream._storedError = tmp20;
      ({ _writer, _writableStreamController: _writableStreamController2 } = _controlledWritableStream);
      if (undefined < _writer) {
        closure_2_74(_writer, tmp20);
      }
      const tmp6 = !(undefined !== _controlledWritableStream._inFlightWriteRequest || undefined !== _controlledWritableStream._inFlightCloseRequest) && _writableStreamController2._started;
      if (tmp6) {
        closure_2_70(_controlledWritableStream);
      }
    }
    const obj = closure_1_0;
    if (closure_1_0._backpressure) {
      closure_129_0 = obj;
      if (undefined < obj._backpressureChangePromise) {
        const result1 = obj._backpressureChangePromise_resolve();
      }
      const self = this;
      const self2 = this;
      const tmp11 = new closure_2_3(function() { /* body not rendered: F10090 */ });
      obj._backpressureChangePromise = tmp11;
      obj._backpressure = false;
    }
    const obj2 = closure_1_2;
    if (undefined < closure_1_2._finishPromise_resolve) {
      const result2 = obj2._finishPromise_resolve();
      obj2._finishPromise_resolve = undefined;
      obj2._finishPromise_reject = undefined;
    }
  }
  return null;
}
