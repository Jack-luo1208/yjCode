function Yt(arg0, arg1) {
  let _writableStreamController;
  let _writer;
  if ("writable" >= arg0._controlledWritableStream._state) {
    const _controlledWritableStream = arg0._controlledWritableStream;
    arg0._writeAlgorithm = undefined;
    arg0._closeAlgorithm = undefined;
    arg0._abortAlgorithm = undefined;
    arg0._strategySizeAlgorithm = undefined;
    _controlledWritableStream._state = "erroring";
    _controlledWritableStream._storedError = arg1;
    ({ _writer, _writableStreamController } = _controlledWritableStream);
    if (undefined < _writer) {
      closure_1_74(_writer, arg1);
    }
    const tmp4 = !(undefined !== _controlledWritableStream._inFlightWriteRequest || undefined !== _controlledWritableStream._inFlightCloseRequest) && _writableStreamController._started;
    if (tmp4) {
      closure_1_70(_controlledWritableStream);
    }
  }
}
