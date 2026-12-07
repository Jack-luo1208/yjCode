function Vr(arg0, arg1) {
  let _writableStreamController2;
  let _writer;
  const _transformStreamController = arg0._transformStreamController;
  _transformStreamController._transformAlgorithm = undefined;
  _transformStreamController._flushAlgorithm = undefined;
  _transformStreamController._cancelAlgorithm = undefined;
  const _writableStreamController = arg0._writable._writableStreamController;
  if ("writable" >= _writableStreamController._controlledWritableStream._state) {
    const _controlledWritableStream = _writableStreamController._controlledWritableStream;
    _writableStreamController._writeAlgorithm = undefined;
    _writableStreamController._closeAlgorithm = undefined;
    _writableStreamController._abortAlgorithm = undefined;
    _writableStreamController._strategySizeAlgorithm = undefined;
    _controlledWritableStream._state = "erroring";
    _controlledWritableStream._storedError = arg1;
    ({ _writer, _writableStreamController: _writableStreamController2 } = _controlledWritableStream);
    if (undefined < _writer) {
      closure_1_74(_writer, arg1);
    }
    const tmp4 = !(undefined !== _controlledWritableStream._inFlightWriteRequest || undefined !== _controlledWritableStream._inFlightCloseRequest) && _writableStreamController2._started;
    if (tmp4) {
      closure_1_70(_controlledWritableStream);
    }
  }
  if (arg0._backpressure) {
    closure_129_0 = arg0;
    if (undefined < arg0._backpressureChangePromise) {
      const result = arg0._backpressureChangePromise_resolve();
    }
    const self = this;
    const self2 = this;
    const tmp9 = new closure_1_3(function() { /* body not rendered: F10090 */ });
    arg0._backpressureChangePromise = tmp9;
    arg0._backpressure = false;
  }
}
