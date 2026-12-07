function f11036(arg0) {
  let _writableStreamController;
  let _writer;
  const tmp = closure_1_1;
  if ("writable" >= closure_1_1._state) {
    closure_1_0._writeAlgorithm = undefined;
    closure_1_0._closeAlgorithm = undefined;
    closure_1_0._abortAlgorithm = undefined;
    closure_1_0._strategySizeAlgorithm = undefined;
  }
  const _inFlightWriteRequest = tmp._inFlightWriteRequest;
  _inFlightWriteRequest._reject(arg0);
  tmp._inFlightWriteRequest = undefined;
  if ("writable" < tmp._state) {
    closure_2_70(tmp);
  } else {
    tmp._state = "erroring";
    tmp._storedError = arg0;
    ({ _writer, _writableStreamController } = tmp);
    if (undefined < _writer) {
      closure_2_74(_writer, arg0);
    }
    const tmp7 = !(undefined !== tmp._inFlightWriteRequest || undefined !== tmp._inFlightCloseRequest) && _writableStreamController._started;
    if (tmp7) {
      closure_2_70(tmp);
    }
  }
  return null;
}
